package com.mad.travelapp.activities;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.mad.travelapp.database.entities.Itinerary;
import com.mad.travelapp.databinding.ActivityAddItineraryBinding;
import com.mad.travelapp.viewmodel.TripViewModel;
import java.util.Calendar;

public class AddItineraryActivity extends AppCompatActivity {
    private ActivityAddItineraryBinding binding;
    private TripViewModel tripViewModel;
    private int tripId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddItineraryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        tripViewModel = new ViewModelProvider(this).get(TripViewModel.class);
        tripId = getIntent().getIntExtra("tripId", -1);

        // Time picker
        binding.editTime.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new TimePickerDialog(this,
                    (view, hour, minute) ->
                            binding.editTime.setText(String.format("%02d:%02d", hour, minute)),
                    cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), false)
                    .show();
        });

        binding.btnSave.setOnClickListener(v -> {
            String dayStr = binding.editDay.getText().toString().trim();
            String title  = binding.editTitle.getText().toString().trim();
            String time   = binding.editTime.getText().toString().trim();
            String notes  = binding.editNotes.getText().toString().trim();

            if (dayStr.isEmpty() || title.isEmpty()) {
                Toast.makeText(this, "Day number and title are required", Toast.LENGTH_SHORT).show();
                return;
            }
            int day = Integer.parseInt(dayStr);
            tripViewModel.insertItinerary(new Itinerary(tripId, day, title, time, notes));
            Toast.makeText(this, "Activity added!", Toast.LENGTH_SHORT).show();
            finish();
        });
        binding.btnBack.setOnClickListener(v -> finish());
    }
}
