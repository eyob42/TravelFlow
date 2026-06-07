package com.mad.travelapp.utils;

import android.Manifest;
import android.app.AlertDialog;
import android.content.ContentValues;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ImagePickerHelper {

    public interface OnImageSelectedListener {
        void onImageSelected(Uri imageUri, String imagePath);
    }

    private final AppCompatActivity activity;
    private final ImageView imgSelected;
    private final LinearLayout placeholderLayout;
    private final LinearLayout editImageBtn;
    private final OnImageSelectedListener listener;
    private Uri cameraImageUri;

    private final ActivityResultLauncher<String>   galleryLauncher;
    private final ActivityResultLauncher<Uri>      cameraLauncher;
    private final ActivityResultLauncher<String[]> permissionLauncher;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler  = new Handler(Looper.getMainLooper());

    public ImagePickerHelper(AppCompatActivity activity,
                             ImageView imgSelected,
                             LinearLayout placeholderLayout,
                             LinearLayout editImageBtn,
                             OnImageSelectedListener listener) {
        this.activity          = activity;
        this.imgSelected       = imgSelected;
        this.placeholderLayout = placeholderLayout;
        this.editImageBtn      = editImageBtn;
        this.listener          = listener;

        galleryLauncher = activity.registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> { if (uri != null) loadImageAsync(uri); });

        cameraLauncher = activity.registerForActivityResult(
                new ActivityResultContracts.TakePicture(),
                success -> {
                    if (Boolean.TRUE.equals(success) && cameraImageUri != null)
                        loadImageAsync(cameraImageUri);
                });

        permissionLauncher = activity.registerForActivityResult(
                new ActivityResultContracts.RequestMultiplePermissions(),
                result -> {
                    Boolean granted = result.get(Manifest.permission.CAMERA);
                    if (Boolean.TRUE.equals(granted)) launchCamera();
                });
    }

    public void showPickerDialog() {
        new AlertDialog.Builder(activity)
                .setTitle("Add Photo")
                .setItems(new CharSequence[]{"Take a Photo", "Choose from Gallery", "Cancel"},
                        (dialog, which) -> {
                            if (which == 0)      checkCameraPermission();
                            else if (which == 1) galleryLauncher.launch("image/*");
                        })
                .show();
    }

    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(activity, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            launchCamera();
        } else {
            permissionLauncher.launch(new String[]{Manifest.permission.CAMERA});
        }
    }

    private void launchCamera() {
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.TITLE, "travel_" + System.currentTimeMillis());
        cameraImageUri = activity.getContentResolver()
                .insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
        if (cameraImageUri != null) cameraLauncher.launch(cameraImageUri);
    }

    // Decode bitmap on background thread, show on main thread — no Glide needed
    private void loadImageAsync(Uri uri) {
        executor.execute(() -> {
            try {
                InputStream stream = activity.getContentResolver().openInputStream(uri);
                // First pass: get dimensions
                BitmapFactory.Options opts = new BitmapFactory.Options();
                opts.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(stream, null, opts);
                if (stream != null) stream.close();

                // Sample down to ~800px wide to avoid OOM
                opts.inSampleSize = calculateInSampleSize(opts, 800, 600);
                opts.inJustDecodeBounds = false;

                stream = activity.getContentResolver().openInputStream(uri);
                Bitmap bitmap = BitmapFactory.decodeStream(stream, null, opts);
                if (stream != null) stream.close();

                Bitmap finalBitmap = bitmap;
                mainHandler.post(() -> showBitmap(finalBitmap, uri));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private void showBitmap(Bitmap bitmap, Uri uri) {
        if (bitmap == null) return;
        imgSelected.setImageBitmap(bitmap);
        imgSelected.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imgSelected.setVisibility(View.VISIBLE);
        if (placeholderLayout != null) placeholderLayout.setVisibility(View.GONE);
        if (editImageBtn     != null) editImageBtn.setVisibility(View.VISIBLE);
        if (listener         != null) listener.onImageSelected(uri, uri.toString());
    }

    private static int calculateInSampleSize(BitmapFactory.Options opts,
                                              int reqWidth, int reqHeight) {
        int height = opts.outHeight, width = opts.outWidth;
        int inSampleSize = 1;
        if (height > reqHeight || width > reqWidth) {
            int halfH = height / 2, halfW = width / 2;
            while ((halfH / inSampleSize) >= reqHeight
                    && (halfW / inSampleSize) >= reqWidth) {
                inSampleSize *= 2;
            }
        }
        return inSampleSize;
    }

    public void loadExistingImage(String imagePath) {
        if (imagePath == null || imagePath.isEmpty()) return;
        try {
            Uri uri = Uri.parse(imagePath);
            loadImageAsync(uri);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
