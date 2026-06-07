package com.mad.travelapp.activities;

import android.app.DatePickerDialog;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.mad.travelapp.R;
import com.mad.travelapp.SessionManager;
import com.mad.travelapp.database.entities.Trip;
import com.mad.travelapp.databinding.ActivityAddTripBinding;
import com.mad.travelapp.utils.ImagePickerHelper;
import com.mad.travelapp.viewmodel.TripViewModel;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Calendar;

public class AddTripActivity extends AppCompatActivity {
    private ActivityAddTripBinding binding;
    private TripViewModel vm;
    private SessionManager session;
    private Trip editTrip = null;
    private ImagePickerHelper imagePickerHelper;
    private String selectedImagePath = "";
    private String selectedStatus = "planned"; // default

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddTripBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        vm      = new ViewModelProvider(this).get(TripViewModel.class);
        session = new SessionManager(this);

        // Hidden spinner (needed by binding reference in existing code)
        String[] statuses = {"planned", "ongoing", "completed"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, statuses);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerStatus.setAdapter(adapter);

        // Status chip click listeners — update selectedStatus variable
        binding.statusPlanned.setOnClickListener(v   -> setStatus("planned"));
        binding.statusOngoing.setOnClickListener(v   -> setStatus("ongoing"));
        binding.statusCompleted.setOnClickListener(v -> setStatus("completed"));

        // Image picker
        imagePickerHelper = new ImagePickerHelper(this,
                binding.imgSelected,
                binding.placeholderLayout,
                binding.editImageBtn,
                (uri, path) -> saveImageToPrivateStorage(uri));
        binding.imagePickerContainer.setOnClickListener(v ->
                imagePickerHelper.showPickerDialog());

        // Date pickers
        binding.editStartDate.setOnClickListener(v -> showDatePicker(true));
        binding.editEndDate.setOnClickListener(v   -> showDatePicker(false));

        // Edit mode
        int tripId = getIntent().getIntExtra("tripId", -1);
        if (tripId != -1) {
            if (binding.tvScreenTitle != null) binding.tvScreenTitle.setText("Edit Trip");
            binding.btnSave.setText("Update Trip");
            vm.getTripById(tripId).observe(this, trip -> {
                if (trip == null) return;
                editTrip = trip;
                binding.editTripName.setText(trip.getTripName());
                binding.editDestination.setText(trip.getDestination());
                binding.editStartDate.setText(trip.getStartDate());
                binding.editEndDate.setText(trip.getEndDate());
                binding.editDescription.setText(trip.getDescription());
                selectedStatus = trip.getStatus();
                setStatus(selectedStatus);
                String imgPath = trip.getImagePath();
                if (imgPath != null && !imgPath.isEmpty()) {
                    selectedImagePath = imgPath;
                    File f = new File(imgPath);
                    if (f.exists()) {
                        binding.imgSelected.setImageBitmap(
                                BitmapFactory.decodeFile(imgPath));
                        binding.imgSelected.setVisibility(android.view.View.VISIBLE);
                        binding.placeholderLayout.setVisibility(android.view.View.GONE);
                    }
                }
            });
        }

        binding.btnSave.setOnClickListener(v -> saveTrip());
        binding.btnBack.setOnClickListener(v -> finish());
    }

    /** Highlight the selected status chip */
    private void setStatus(String status) {
        selectedStatus = status;
        // Sync hidden spinner
        String[] statuses = {"planned", "ongoing", "completed"};
        for (int i = 0; i < statuses.length; i++)
            if (statuses[i].equals(status)) { binding.spinnerStatus.setSelection(i); break; }
        // Visual feedback
        int selectedBg   = R.drawable.bg_chip_selected;
        int unselectedBg = R.drawable.bg_chip_unselected;
        
        int white = getResources().getColor(R.color.white, null);
        int gray  = getResources().getColor(R.color.text_secondary, null);

        binding.statusPlanned.setBackgroundResource(
                "planned".equals(status)   ? selectedBg : unselectedBg);
        binding.statusPlanned.setTextColor(
                "planned".equals(status)   ? white : gray);

        binding.statusOngoing.setBackgroundResource(
                "ongoing".equals(status)   ? selectedBg : unselectedBg);
        binding.statusOngoing.setTextColor(
                "ongoing".equals(status)   ? white : gray);

        binding.statusCompleted.setBackgroundResource(
                "completed".equals(status) ? selectedBg : unselectedBg);
        binding.statusCompleted.setTextColor(
                "completed".equals(status) ? white : gray);
    }

    private void showDatePicker(boolean isStart) {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this,
                R.style.TealDatePickerDialog,
                (view, year, month, day) -> {
                    String date = String.format("%02d/%02d/%04d", day, month + 1, year);
                    if (isStart) binding.editStartDate.setText(date);
                    else         binding.editEndDate.setText(date);
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void saveImageToPrivateStorage(Uri uri) {
        new Thread(() -> {
            try {
                InputStream in = getContentResolver().openInputStream(uri);
                BitmapFactory.Options opts = new BitmapFactory.Options();
                opts.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(in, null, opts);
                if (in != null) in.close();
                opts.inSampleSize = calculateInSampleSize(opts, 800, 600);
                opts.inJustDecodeBounds = false;
                in = getContentResolver().openInputStream(uri);
                Bitmap bmp = BitmapFactory.decodeStream(in, null, opts);
                if (in != null) in.close();
                if (bmp == null) return;
                File out = new File(getFilesDir(),
                        "trip_" + session.getUserId() + "_" + System.currentTimeMillis() + ".jpg");
                FileOutputStream fos = new FileOutputStream(out);
                bmp.compress(Bitmap.CompressFormat.JPEG, 85, fos);
                fos.close();
                selectedImagePath = out.getAbsolutePath();
            } catch (Exception e) { e.printStackTrace(); }
        }).start();
    }

    private static int calculateInSampleSize(BitmapFactory.Options o, int rW, int rH) {
        int h = o.outHeight, w = o.outWidth, s = 1;
        if (h > rH || w > rW) {
            int hh = h / 2, hw = w / 2;
            while ((hh / s) >= rH && (hw / s) >= rW) s *= 2;
        }
        return s;
    }

    private void saveTrip() {
        String name  = binding.editTripName.getText().toString().trim();
        String dest  = binding.editDestination.getText().toString().trim();
        String start = binding.editStartDate.getText().toString().trim();
        String end   = binding.editEndDate.getText().toString().trim();
        String desc  = binding.editDescription.getText().toString().trim();

        if (name.isEmpty() || dest.isEmpty()) {
            Toast.makeText(this, "Trip name and destination are required", Toast.LENGTH_SHORT).show();
            return;
        }
        if (start.isEmpty() || end.isEmpty()) {
            Toast.makeText(this, "Please select start and end dates", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            if (editTrip != null) {
                // Update existing trip
                editTrip.setTripName(name);
                editTrip.setDestination(dest);
                editTrip.setStartDate(start);
                editTrip.setEndDate(end);
                editTrip.setDescription(desc);
                editTrip.setStatus(selectedStatus);
                if (!selectedImagePath.isEmpty()) editTrip.setImagePath(selectedImagePath);
                vm.updateTrip(editTrip);
                Toast.makeText(this, "Trip updated!", Toast.LENGTH_SHORT).show();
            } else {
                // Insert new trip
                Trip trip = new Trip(
                        session.getUserId(), name, dest, start, end, desc,
                        selectedStatus, selectedImagePath);
                vm.insertTrip(trip);
                Toast.makeText(this, "Trip saved!", Toast.LENGTH_SHORT).show();
            }
            finish();
        } catch (Exception e) {
            Toast.makeText(this, "Error saving trip: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }
}
