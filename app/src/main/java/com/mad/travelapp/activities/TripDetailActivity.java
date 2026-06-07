package com.mad.travelapp.activities;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.mad.travelapp.R;
import com.mad.travelapp.adapter.HotelAdapter;
import com.mad.travelapp.database.entities.*;
import com.mad.travelapp.databinding.ActivityTripDetailBinding;
import com.mad.travelapp.viewmodel.TripViewModel;
import java.io.File;
import java.util.List;
import java.util.Locale;

public class TripDetailActivity extends AppCompatActivity {
    private ActivityTripDetailBinding binding;
    private TripViewModel vm;
    private int tripId;
    private HotelAdapter hotelAdapter;
    private Trip currentTrip = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTripDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Setup Toolbar
        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        vm     = new ViewModelProvider(this).get(TripViewModel.class);
        tripId = getIntent().getIntExtra("tripId", -1);
        if (tripId == -1) { finish(); return; }

        hotelAdapter = new HotelAdapter();
        hotelAdapter.setOnHotelClickListener(new HotelAdapter.OnHotelClickListener() {
            @Override
            public void onHotelClick(Hotel hotel) {
                startActivity(new Intent(TripDetailActivity.this, AddHotelActivity.class)
                        .putExtra("tripId", tripId)
                        .putExtra("hotelId", hotel.getHotelId()));
            }

            @Override
            public void onHotelLongClick(Hotel hotel) {
                new AlertDialog.Builder(TripDetailActivity.this)
                        .setTitle("Remove Stay")
                        .setMessage("Are you sure you want to remove this accommodation?")
                        .setPositiveButton("Remove", (d, w) -> vm.deleteHotel(hotel))
                        .setNegativeButton("Keep", null)
                        .show();
            }
        });
        binding.layoutHotels.recyclerHotels.setAdapter(hotelAdapter);

        // Swipe to Refresh
        binding.swipeRefresh.setOnRefreshListener(() -> {
            observeAllSections();
            binding.swipeRefresh.setRefreshing(false);
        });

        // FAB expansion logic (simplified)
        binding.fabAdd.setOnClickListener(v -> showAddOptions());

        setupSectionAddButtons();
        observeAllSections();
    }

    private void setupSectionAddButtons() {
        binding.layoutHotels.btnAddHotel.setOnClickListener(v ->
                startActivity(new Intent(this, AddHotelActivity.class).putExtra("tripId", tripId)));
        binding.layoutTransport.btnAddTransport.setOnClickListener(v ->
                startActivity(new Intent(this, AddTransportActivity.class).putExtra("tripId", tripId)));
        binding.layoutExpenses.btnAddExpense.setOnClickListener(v ->
                startActivity(new Intent(this, AddExpenseActivity.class).putExtra("tripId", tripId)));
        binding.layoutPlan.btnAddItinerary.setOnClickListener(v ->
                startActivity(new Intent(this, AddItineraryActivity.class).putExtra("tripId", tripId)));
    }

    private void showAddOptions() {
        // Animate FAB on click
        binding.fabAdd.animate().rotation(45f).setDuration(200).start();

        com.mad.travelapp.fragments.AddOptionsBottomSheet bottomSheet = new com.mad.travelapp.fragments.AddOptionsBottomSheet();
        bottomSheet.setOnOptionClickListener(type -> {
            switch (type) {
                case 0: binding.layoutHotels.btnAddHotel.performClick(); break;
                case 1: binding.layoutTransport.btnAddTransport.performClick(); break;
                case 2: binding.layoutExpenses.btnAddExpense.performClick(); break;
                case 3: binding.layoutPlan.btnAddItinerary.performClick(); break;
            }
        });
        bottomSheet.show(getSupportFragmentManager(), "AddOptions");

        getSupportFragmentManager().registerFragmentLifecycleCallbacks(new androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks() {
            @Override
            public void onFragmentViewDestroyed(@NonNull androidx.fragment.app.FragmentManager fm, @NonNull androidx.fragment.app.Fragment f) {
                if (f instanceof com.mad.travelapp.fragments.AddOptionsBottomSheet) {
                    binding.fabAdd.animate().rotation(0f).setDuration(200).start();
                    fm.unregisterFragmentLifecycleCallbacks(this);
                }
            }
        }, false);
    }

    private void observeAllSections() {
        vm.getTripById(tripId).observe(this, trip -> {
            if (trip == null) return;
            currentTrip = trip;
            binding.tvTripName.setText(trip.getTripName());
            binding.tvDestination.setText(trip.getDestination());
            binding.tvDates.setText(trip.getStartDate() + " – " + trip.getEndDate());
            
            String status = trip.getStatus() != null ? trip.getStatus().toLowerCase() : "planned";
            binding.tvStatus.setText(status.toUpperCase());

            int bgRes = com.mad.travelapp.R.drawable.bg_status_upcoming;
            if ("ongoing".equals(status)) bgRes = com.mad.travelapp.R.drawable.bg_status_ongoing;
            else if ("completed".equals(status)) bgRes = com.mad.travelapp.R.drawable.bg_status_completed;

            binding.tvStatus.setBackgroundResource(bgRes);
            binding.tvStatus.setTextColor(android.graphics.Color.WHITE);

            String desc = trip.getDescription();
            if (desc != null && !desc.isEmpty()) {
                binding.tvDescription.setText(desc);
                binding.tvDescription.setVisibility(View.VISIBLE);
            } else {
                binding.tvDescription.setVisibility(View.GONE);
            }

            String img = trip.getImagePath();
            if (img != null && !img.isEmpty() && new File(img).exists()) {
                binding.imgTripCover.setImageBitmap(BitmapFactory.decodeFile(img));
                binding.imgTripCover.setVisibility(View.VISIBLE);
                binding.viewGradientFallback.setVisibility(View.GONE);
            } else {
                binding.imgTripCover.setVisibility(View.GONE);
                binding.viewGradientFallback.setVisibility(View.VISIBLE);
            }
        });

        vm.getHotelsByTrip(tripId).observe(this, hotels -> {
            if (hotels == null || hotels.isEmpty()) {
                binding.layoutHotels.tvHotelsEmpty.setVisibility(View.VISIBLE);
                binding.layoutHotels.recyclerHotels.setVisibility(View.GONE);
            } else {
                binding.layoutHotels.tvHotelsEmpty.setVisibility(View.GONE);
                if (binding.layoutHotels.recyclerHotels.getVisibility() == View.GONE) {
                    binding.layoutHotels.recyclerHotels.setAlpha(0f);
                    binding.layoutHotels.recyclerHotels.setVisibility(View.VISIBLE);
                    binding.layoutHotels.recyclerHotels.animate().alpha(1f).setDuration(500).start();
                }
                hotelAdapter.setHotels(hotels);
            }
        });

        vm.getTransportsByTrip(tripId).observe(this, list -> {
            if (list == null || list.isEmpty()) {
                binding.layoutTransport.tvTransportsList.setText("No transport linked yet.");
                binding.layoutTransport.tvTransportsList.setAlpha(0.5f);
            } else {
                if (binding.layoutTransport.tvTransportsList.getAlpha() < 1.0f) {
                    binding.layoutTransport.tvTransportsList.setAlpha(0f);
                    binding.layoutTransport.tvTransportsList.animate().alpha(1f).setDuration(500).start();
                }
                StringBuilder sb = new StringBuilder();
                for (Transport t : list)
                    sb.append("• ").append(t.getType()).append(": ").append(t.getFromLocation())
                      .append(" → ").append(t.getToLocation()).append("\n");
                binding.layoutTransport.tvTransportsList.setText(sb.toString().trim());
            }
        });

        vm.getExpensesByTrip(tripId).observe(this, list -> {
            if (list == null || list.isEmpty()) {
                binding.layoutExpenses.tvExpensesList.setText("No expenses logged.");
                binding.layoutExpenses.tvExpensesList.setAlpha(0.5f);
            } else {
                if (binding.layoutExpenses.tvExpensesList.getAlpha() < 1.0f) {
                    binding.layoutExpenses.tvExpensesList.setAlpha(0f);
                    binding.layoutExpenses.tvExpensesList.animate().alpha(1f).setDuration(500).start();
                }
                StringBuilder sb = new StringBuilder();
                for (Expense e : list)
                    sb.append("• ").append(e.getCategory()).append(" — $").append(String.format("%.2f", e.getAmount())).append("\n");
                binding.layoutExpenses.tvExpensesList.setText(sb.toString().trim());
            }
        });

        vm.getTotalExpense(tripId).observe(this, total ->
                binding.tvTotalExpense.setText("$" + (total != null ? String.format("%.2f", total) : "0.00")));

        vm.getItineraryByTrip(tripId).observe(this, list -> {
            binding.tvActivitiesCount.setText(list != null ? String.valueOf(list.size()) : "0");
            if (list == null || list.isEmpty()) {
                binding.layoutPlan.tvItineraryList.setText("Plan empty.");
                binding.layoutPlan.tvItineraryList.setAlpha(0.5f);
            } else {
                if (binding.layoutPlan.tvItineraryList.getAlpha() < 1.0f) {
                    binding.layoutPlan.tvItineraryList.setAlpha(0f);
                    binding.layoutPlan.tvItineraryList.animate().alpha(1f).setDuration(500).start();
                }
                StringBuilder sb = new StringBuilder();
                for (Itinerary it : list)
                    sb.append("Day ").append(it.getDayNumber()).append(": ").append(it.getActivityTitle()).append("\n");
                binding.layoutPlan.tvItineraryList.setText(sb.toString().trim());
            }
        });

        // Days left calculation
        vm.getTripById(tripId).observe(this, trip -> {
            if (trip == null) return;
            try {
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                java.util.Date end = sdf.parse(trip.getEndDate());
                if (end != null) {
                    long diff = end.getTime() - System.currentTimeMillis();
                    long days = diff / (1000 * 60 * 60 * 24);
                    binding.tvDaysLeft.setText(days > 0 ? days + "d" : "Done");
                }
            } catch (Exception ignored) {}
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_trip_detail, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) { finish(); return true; }
        if (item.getItemId() == R.id.action_edit_trip) {
            startActivity(new Intent(this, AddTripActivity.class).putExtra("tripId", tripId));
            return true;
        }
        if (item.getItemId() == R.id.action_delete_trip) {
            new AlertDialog.Builder(this)
                    .setTitle("Delete Trip")
                    .setMessage("Wipe all data for this trip?")
                    .setPositiveButton("Delete", (d, w) -> {
                        if (currentTrip != null) {
                            vm.deleteTrip(currentTrip);
                            finish();
                        }
                    })
                    .setNegativeButton("Cancel", null).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
