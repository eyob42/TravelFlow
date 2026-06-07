package com.mad.travelapp.activities;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.mad.travelapp.database.entities.Review;
import com.mad.travelapp.databinding.ActivityAddReviewBinding;
import com.mad.travelapp.utils.ImagePickerHelper;
import com.mad.travelapp.viewmodel.TripViewModel;
import java.text.SimpleDateFormat;
import java.util.*;

public class AddReviewActivity extends AppCompatActivity {
    private ActivityAddReviewBinding binding;
    private TripViewModel tripViewModel;
    private int tripId;
    private ImagePickerHelper imagePickerHelper;
    private String selectedImagePath = "";

    private static final String[] RATING_LABELS = {
            "", "1.0 · Poor", "2.0 · Fair", "3.0 · Good",
            "4.0 · Loved it", "5.0 · Amazing!"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddReviewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        tripViewModel = new ViewModelProvider(this).get(TripViewModel.class);
        tripId = getIntent().getIntExtra("tripId", -1);

        // Image picker
        imagePickerHelper = new ImagePickerHelper(this,
                binding.imgSelected,
                binding.placeholderLayout,
                binding.editImageBtn,
                (uri, path) -> selectedImagePath = path);
        binding.imagePickerContainer.setOnClickListener(v ->
                imagePickerHelper.showPickerDialog());

        // Live rating label
        binding.ratingBar.setOnRatingBarChangeListener((bar, rating, fromUser) -> {
            int idx = (int) rating;
            if (idx >= 0 && idx < RATING_LABELS.length)
                binding.tvRatingLabel.setText(RATING_LABELS[idx]);
        });

        binding.btnSave.setOnClickListener(v -> {
            int rating  = (int) binding.ratingBar.getRating();
            String comment = binding.editComment.getText().toString().trim();
            String date = new SimpleDateFormat("yyyy-MM-dd",
                    Locale.getDefault()).format(new Date());

            if (rating == 0) {
                Toast.makeText(this, "Please select a rating", Toast.LENGTH_SHORT).show();
                return;
            }
            Review review = new Review(tripId, rating, comment, date);
            tripViewModel.insertReview(review);
            Toast.makeText(this, "Review saved!", Toast.LENGTH_SHORT).show();
            finish();
        });
        binding.btnBack.setOnClickListener(v -> finish());
    }
}
