package com.mad.travelapp.activities;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.mad.travelapp.R;
import com.mad.travelapp.database.entities.Transport;
import com.mad.travelapp.databinding.ActivityAddTransportBinding;
import com.mad.travelapp.viewmodel.TripViewModel;
import java.util.Calendar;

public class AddTransportActivity extends AppCompatActivity {
    private ActivityAddTransportBinding binding;
    private TripViewModel tripViewModel;
    private int tripId;
    private String selectedType = "flight";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddTransportBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        tripViewModel = new ViewModelProvider(this).get(TripViewModel.class);
        tripId = getIntent().getIntExtra("tripId", -1);

        String[] types = {"flight", "bus", "train", "car"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, types);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerType.setAdapter(adapter);

        setupTransportChips();

        // Date + time picker for departure
        binding.editDeparture.setOnClickListener(v -> showDateTimePicker());

        binding.btnSave.setOnClickListener(v -> {
            String from      = binding.editFrom.getText().toString().trim();
            String to        = binding.editTo.getText().toString().trim();
            String departure = binding.editDeparture.getText().toString().trim();
            String costStr   = binding.editCost.getText().toString().trim();

            if (from.isEmpty() || to.isEmpty() || departure.isEmpty() || costStr.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            double cost = Double.parseDouble(costStr);
            tripViewModel.insertTransport(new Transport(tripId, selectedType, from, to, departure, cost));
            Toast.makeText(this, "Transport added!", Toast.LENGTH_SHORT).show();
            finish();
        });
        binding.btnBack.setOnClickListener(v -> finish());
    }

    private void showDateTimePicker() {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this, com.mad.travelapp.R.style.TealDatePickerDialog, (view, year, month, day) -> {
            String dateStr = String.format("%02d/%02d/%04d", day, month + 1, year);
            new TimePickerDialog(this, (tv, hour, minute) -> {
                String timeStr = String.format("%02d:%02d", hour, minute);
                binding.editDeparture.setText(dateStr + " " + timeStr);
            }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), false).show();
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void setupTransportChips() {
        LinearLayout[] chips = {
                binding.chipPlane, binding.chipBus, binding.chipTrain, binding.chipCar
        };
        String[] typeValues = {"flight", "bus", "train", "car"};

        for (int i = 0; i < chips.length; i++) {
            final String type = typeValues[i];
            final LinearLayout chip = chips[i];
            chip.setOnClickListener(v -> {
                for (LinearLayout c : chips) {
                    c.setBackgroundResource(R.drawable.bg_transport_chip);
                    ImageView icon = (ImageView) c.getChildAt(0);
                    TextView label = (TextView) c.getChildAt(1);
                    if (icon != null) icon.setImageTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.brand_primary, null)));
                    if (label != null) label.setTextColor(getResources().getColor(R.color.text_secondary, null));
                }
                chip.setBackgroundResource(R.drawable.bg_transport_chip_selected);
                ImageView selIcon = (ImageView) chip.getChildAt(0);
                TextView selLabel = (TextView) chip.getChildAt(1);
                if (selIcon != null) selIcon.setImageTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.white, null)));
                if (selLabel != null) selLabel.setTextColor(getResources().getColor(R.color.white, null));
                selectedType = type;
            });
        }
    }
}
