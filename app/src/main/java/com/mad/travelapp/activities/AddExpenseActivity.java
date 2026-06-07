package com.mad.travelapp.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.mad.travelapp.R;
import com.mad.travelapp.database.entities.Expense;
import com.mad.travelapp.databinding.ActivityAddExpenseBinding;
import com.mad.travelapp.viewmodel.TripViewModel;
import java.text.SimpleDateFormat;
import java.util.*;

public class AddExpenseActivity extends AppCompatActivity {
    private ActivityAddExpenseBinding binding;
    private TripViewModel tripViewModel;
    private int tripId;
    private String selectedCategory = "food";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddExpenseBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        tripViewModel = new ViewModelProvider(this).get(TripViewModel.class);
        tripId = getIntent().getIntExtra("tripId", -1);

        // Hidden spinner for ViewModel compatibility
        String[] categories = {"food", "transport", "hotel", "shopping", "other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerCategory.setAdapter(adapter);

        setupCategoryChips();

        binding.btnSave.setOnClickListener(v -> {
            String amountStr = binding.editAmount.getText().toString().trim();
            String desc      = binding.editDescription.getText().toString().trim();
            String date      = new SimpleDateFormat("yyyy-MM-dd",
                    Locale.getDefault()).format(new Date());

            if (amountStr.isEmpty()) {
                Toast.makeText(this, "Please enter an amount", Toast.LENGTH_SHORT).show();
                return;
            }
            double amount = Double.parseDouble(amountStr);
            Expense expense = new Expense(tripId, selectedCategory, amount, desc, date);
            tripViewModel.insertExpense(expense);
            Toast.makeText(this, "Expense logged!", Toast.LENGTH_SHORT).show();
            finish();
        });
        binding.btnBack.setOnClickListener(v -> finish());
    }

    private void setupCategoryChips() {
        LinearLayout[] chips = {
                binding.catFood, binding.catHotel,
                binding.catTransport, binding.catShopping
        };
        String[] catValues = {"food", "hotel", "transport", "shopping"};

        for (int i = 0; i < chips.length; i++) {
            final String cat   = catValues[i];
            final LinearLayout chip = chips[i];
            chip.setOnClickListener(v -> {
                for (LinearLayout c : chips) {
                    c.setBackgroundResource(R.drawable.bg_expense_category);
                    TextView lbl = (TextView) c.getChildAt(1);
                    if (lbl != null)
                        lbl.setTextColor(getResources().getColor(R.color.text_secondary, null));
                }
                chip.setBackgroundResource(R.drawable.bg_expense_cat_selected);
                TextView selLbl = (TextView) chip.getChildAt(1);
                if (selLbl != null)
                    selLbl.setTextColor(getResources().getColor(R.color.teal_primary, null));
                selectedCategory = cat;
            });
        }
    }
}
