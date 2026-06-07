package com.mad.travelapp.activities;

import android.app.DatePickerDialog;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.mad.travelapp.SessionManager;
import com.mad.travelapp.database.entities.Hotel;
import com.mad.travelapp.databinding.ActivityAddHotelBinding;
import com.mad.travelapp.utils.ImagePickerHelper;
import com.mad.travelapp.viewmodel.TripViewModel;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Calendar;

public class AddHotelActivity extends AppCompatActivity {
    private ActivityAddHotelBinding binding;
    private TripViewModel tripViewModel;
    private SessionManager session;
    private int tripId;
    private int hotelId = -1;
    private Hotel editHotel = null;
    private ImagePickerHelper imagePickerHelper;
    private String selectedImagePath = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddHotelBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        tripViewModel = new ViewModelProvider(this).get(TripViewModel.class);
        session = new SessionManager(this);
        tripId  = getIntent().getIntExtra("tripId", -1);
        hotelId = getIntent().getIntExtra("hotelId", -1);

        imagePickerHelper = new ImagePickerHelper(this,
                binding.imgSelected, binding.placeholderLayout, binding.editImageBtn,
                (uri, path) -> saveImageToPrivateStorage(uri));
        binding.imagePickerContainer.setOnClickListener(v -> imagePickerHelper.showPickerDialog());

        if (hotelId != -1) {
            binding.btnSave.setText("Update Hotel");
            tripViewModel.getHotelById(hotelId).observe(this, hotel -> {
                if (hotel == null) return;
                editHotel = hotel;
                binding.editHotelName.setText(hotel.getHotelName());
                binding.editLocation.setText(hotel.getLocation());
                binding.editCheckIn.setText(hotel.getCheckInDate());
                binding.editCheckOut.setText(hotel.getCheckOutDate());
                binding.editPrice.setText(String.valueOf(hotel.getPricePerNight()));
                selectedImagePath = hotel.getImagePath();
                if (selectedImagePath != null && !selectedImagePath.isEmpty()) {
                    imagePickerHelper.loadExistingImage(selectedImagePath);
                }
            });
        }

        // Date pickers for check-in / check-out
        binding.editCheckIn.setOnClickListener(v  -> showDatePicker(true));
        binding.editCheckOut.setOnClickListener(v -> showDatePicker(false));

        binding.btnSave.setOnClickListener(v -> {
            if (binding.editHotelName.getText() == null || binding.editLocation.getText() == null ||
                    binding.editCheckIn.getText() == null || binding.editCheckOut.getText() == null ||
                    binding.editPrice.getText() == null) return;

            String name     = binding.editHotelName.getText().toString().trim();
            String location = binding.editLocation.getText().toString().trim();
            String checkIn  = binding.editCheckIn.getText().toString().trim();
            String checkOut = binding.editCheckOut.getText().toString().trim();
            String priceStr = binding.editPrice.getText().toString().trim();

            if (name.isEmpty() || location.isEmpty() || checkIn.isEmpty()
                    || checkOut.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            double price = Double.parseDouble(priceStr);
            if (editHotel != null) {
                editHotel.setHotelName(name);
                editHotel.setLocation(location);
                editHotel.setCheckInDate(checkIn);
                editHotel.setCheckOutDate(checkOut);
                editHotel.setPricePerNight(price);
                editHotel.setImagePath(selectedImagePath);
                tripViewModel.updateHotel(editHotel);
                Toast.makeText(this, "Hotel updated!", Toast.LENGTH_SHORT).show();
            } else {
                tripViewModel.insertHotel(new Hotel(tripId, name, location, checkIn, checkOut, price, selectedImagePath));
                Toast.makeText(this, "Hotel added!", Toast.LENGTH_SHORT).show();
            }
            finish();
        });
        binding.btnBack.setOnClickListener(v -> finish());
    }

    private void showDatePicker(boolean isCheckIn) {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this, com.mad.travelapp.R.style.TealDatePickerDialog,
                (view, year, month, day) -> {
                    String date = String.format(java.util.Locale.getDefault(), "%02d/%02d/%04d", day, month + 1, year);
                    if (isCheckIn) binding.editCheckIn.setText(date);
                    else           binding.editCheckOut.setText(date);
                },
                cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH))
                .show();
    }

    private void saveImageToPrivateStorage(android.net.Uri uri) {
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
                android.graphics.Bitmap bmp = BitmapFactory.decodeStream(in, null, opts);
                if (in != null) in.close();
                if (bmp == null) return;
                File out = new File(getFilesDir(),
                        "hotel_" + session.getUserId() + "_" + System.currentTimeMillis() + ".jpg");
                FileOutputStream fos = new FileOutputStream(out);
                bmp.compress(android.graphics.Bitmap.CompressFormat.JPEG, 85, fos);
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
}
