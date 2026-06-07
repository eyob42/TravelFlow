package com.mad.travelapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.mad.travelapp.R;
import com.mad.travelapp.SessionManager;
import com.mad.travelapp.activities.*;
import com.mad.travelapp.databinding.FragmentHomeBinding;
import com.mad.travelapp.viewmodel.TripViewModel;

import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;

public class HomeFragment extends Fragment {
    private FragmentHomeBinding binding;
    private TripViewModel vm;
    private SessionManager session;
    private int activeTripId = -1;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        vm      = new ViewModelProvider(this).get(TripViewModel.class);
        session = new SessionManager(requireContext());

        // Greeting
        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        String greeting = hour < 12 ? "Good morning"
                        : hour < 17 ? "Good afternoon" : "Good evening";
        binding.tvGreeting.setText(greeting);

        String name = session.getUserName();
        String initial = (name != null && !name.isEmpty())
                ? String.valueOf(name.charAt(0)).toUpperCase() : "U";
        binding.tvAvatarInitials.setText(initial);
        binding.tvWelcome.setText("Welcome, " + (name != null ? name : "User") + "!");

        // --- Observer 1: trip count ---
        vm.getTripCount(session.getUserId())
          .observe(getViewLifecycleOwner(), count ->
                  binding.tvTripCount.setText(count != null ? String.valueOf(count) : "0"));

        // --- Observer 2: all trips → upcoming count, countries, active trip ---
        vm.getAllTripsByUser(session.getUserId())
          .observe(getViewLifecycleOwner(), trips -> {
              if (trips == null) return;

              // Upcoming (planned)
              long upcoming = trips.stream()
                      .filter(t -> "planned".equalsIgnoreCase(t.getStatus()))
                      .count();
              binding.tvUpcomingCount.setText(String.valueOf(upcoming));

              // Unique destinations as country count
              Set<String> destinations = new HashSet<>();
              for (com.mad.travelapp.database.entities.Trip t : trips) {
                  if (t.getDestination() != null && !t.getDestination().isEmpty())
                      destinations.add(t.getDestination().trim().toLowerCase());
              }
              binding.tvCountriesCount.setText(String.valueOf(destinations.size()));

              // Active trip (ongoing)
              boolean found = false;
              for (com.mad.travelapp.database.entities.Trip t : trips) {
                  if ("ongoing".equalsIgnoreCase(t.getStatus())) {
                      activeTripId = t.getTripId();
                      binding.tvActiveTripName.setText(t.getTripName());
                      binding.tvActiveTripDest.setText(t.getDestination());
                      binding.tvActiveTripDates.setText(t.getStartDate() + " – " + t.getEndDate());
                      binding.tvProgressLabel.setText("Tap to view details");
                      binding.progressTrip.setProgress(50);
                      found = true;
                      break;
                  }
              }
              if (!found) {
                  activeTripId = -1;
                  binding.tvActiveTripName.setText("No active trip");
                  binding.tvActiveTripDest.setText("—");
                  binding.tvActiveTripDates.setText("—");
                  binding.tvProgressLabel.setText("Add a trip to get started");
                  binding.progressTrip.setProgress(0);
              }
          });

        // --- Observer 3: total expenses across all user's trips (single JOIN query) ---
        vm.getTotalExpenseByUser(session.getUserId())
          .observe(getViewLifecycleOwner(), total ->
                  binding.tvTotalExpenses.setText(
                          "$" + (total != null ? String.format("%.2f", total) : "0.00")));

        // --- Click handlers ---
        binding.cardActiveTrip.setOnClickListener(v -> {
            if (activeTripId != -1) {
                Intent i = new Intent(requireContext(), TripDetailActivity.class);
                i.putExtra("tripId", activeTripId);
                startActivity(i);
            } else {
                startActivity(new Intent(requireContext(), AddTripActivity.class));
            }
        });

        binding.tvViewAll.setOnClickListener(v -> goToTrips());
        binding.tvSeeAll.setOnClickListener(v  -> goToTrips());

        binding.quickTrip.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), AddTripActivity.class)));
        binding.quickHotel.setOnClickListener(v    -> goToTrips());
        binding.quickTransport.setOnClickListener(v -> goToTrips());
        binding.quickExpense.setOnClickListener(v   -> goToTrips());

        binding.btnAddTrip.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), AddTripActivity.class)));
    }

    private void goToTrips() {
        if (getActivity() instanceof MainActivity)
            ((MainActivity) getActivity())
                    .binding.bottomNavigation.setSelectedItemId(R.id.nav_trips);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
