package com.mad.travelapp.fragments;

import android.Manifest;
import android.content.ContentValues;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.*;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.mad.travelapp.SessionManager;
import com.mad.travelapp.activities.MainActivity;
import com.mad.travelapp.databinding.FragmentProfileBinding;
import com.mad.travelapp.viewmodel.TripViewModel;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private SessionManager session;
    private TripViewModel vm;
    private Uri pendingCameraUri;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler  = new Handler(Looper.getMainLooper());

    // All launchers must be registered in onCreate — NOT onViewCreated
    private ActivityResultLauncher<String>   galleryLauncher;
    private ActivityResultLauncher<Uri>      cameraLauncher;
    private ActivityResultLauncher<String>   permLauncher;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Register in onCreate — this is the ONLY valid place for fragments
        galleryLauncher = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> { if (uri != null) saveAvatar(uri); });

        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.TakePicture(),
                success -> {
                    if (Boolean.TRUE.equals(success) && pendingCameraUri != null)
                        saveAvatar(pendingCameraUri);
                });

        permLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                granted -> {
                    if (Boolean.TRUE.equals(granted)) openCamera();
                    else Toast.makeText(requireContext(),
                            "Camera permission denied", Toast.LENGTH_SHORT).show();
                });
    }

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        session = new SessionManager(requireContext());
        vm      = new ViewModelProvider(this).get(TripViewModel.class);

        // Name & initials
        String name = session.getUserName();
        binding.tvProfileName.setText(name != null && !name.isEmpty() ? name : "User");
        if (name != null && !name.isEmpty())
            binding.tvAvatarInitials.setText(String.valueOf(name.charAt(0)).toUpperCase());

        restoreAvatar();

        binding.avatarContainer.setOnClickListener(v -> showAvatarDialog());

        // Stats
        vm.getTripCount(session.getUserId())
          .observe(getViewLifecycleOwner(), count ->
                  binding.tvStatTrips.setText(count != null ? String.valueOf(count) : "0"));

        vm.getAllTripsByUser(session.getUserId())
          .observe(getViewLifecycleOwner(), trips -> {
              if (trips == null) { binding.tvStatCountries.setText("0"); return; }
              Set<String> c = new HashSet<>();
              for (com.mad.travelapp.database.entities.Trip t : trips)
                  if (t.getDestination() != null && !t.getDestination().isEmpty())
                      c.add(t.getDestination().trim().toLowerCase());
              binding.tvStatCountries.setText(String.valueOf(c.size()));
          });

        binding.tvStatReviews.setText("0");

        // Settings rows
        updateDarkLabel();
        binding.rowDarkMode.setOnClickListener(v -> toggleDark());
        binding.rowNotifications.setOnClickListener(v ->
                Toast.makeText(requireContext(), "Notifications: coming soon",
                        Toast.LENGTH_SHORT).show());
        binding.rowPrivacy.setOnClickListener(v ->
                new AlertDialog.Builder(requireContext())
                        .setTitle("Privacy & Security")
                        .setMessage("All data is stored locally on this device.")
                        .setPositiveButton("OK", null).show());
        binding.rowAbout.setOnClickListener(v ->
                new AlertDialog.Builder(requireContext())
                        .setTitle("About TravelFlow")
                        .setMessage("TravelFlow v1.0\nSt. Mary's University\nMobile App Dev — 2018 E.C.")
                        .setPositiveButton("OK", null).show());
        binding.btnLogout.setOnClickListener(v ->
                new AlertDialog.Builder(requireContext())
                        .setTitle("Log Out")
                        .setMessage("Are you sure you want to log out?")
                        .setPositiveButton("Log Out", (d, w) -> {
                            if (getActivity() instanceof MainActivity)
                                ((MainActivity) getActivity()).logout();
                        })
                        .setNegativeButton("Cancel", null).show());
    }

    private void showAvatarDialog() {
        new AlertDialog.Builder(requireContext())
                .setTitle("Change Photo")
                .setItems(new CharSequence[]{"Take Photo", "Choose from Gallery", "Cancel"},
                        (d, which) -> {
                            if (which == 0) checkCameraPermission();
                            else if (which == 1) galleryLauncher.launch("image/*");
                        }).show();
    }

    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            openCamera();
        } else {
            permLauncher.launch(Manifest.permission.CAMERA);
        }
    }

    private void openCamera() {
        ContentValues cv = new ContentValues();
        cv.put(MediaStore.Images.Media.TITLE, "avatar_" + System.currentTimeMillis());
        pendingCameraUri = requireActivity().getContentResolver()
                .insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, cv);
        if (pendingCameraUri != null) cameraLauncher.launch(pendingCameraUri);
    }

    private void saveAvatar(Uri uri) {
        executor.execute(() -> {
            try {
                InputStream in = requireActivity().getContentResolver().openInputStream(uri);
                BitmapFactory.Options opts = new BitmapFactory.Options();
                opts.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(in, null, opts);
                if (in != null) in.close();
                opts.inSampleSize  = sampleSize(opts, 400, 400);
                opts.inJustDecodeBounds = false;
                in = requireActivity().getContentResolver().openInputStream(uri);
                Bitmap bmp = BitmapFactory.decodeStream(in, null, opts);
                if (in != null) in.close();
                if (bmp == null) return;

                File out = new File(requireActivity().getFilesDir(),
                        "avatar_" + session.getUserId() + ".jpg");
                FileOutputStream fos = new FileOutputStream(out);
                bmp.compress(Bitmap.CompressFormat.JPEG, 85, fos);
                fos.close();
                session.saveAvatarPath(out.getAbsolutePath());

                Bitmap finalBmp = bmp;
                mainHandler.post(() -> showAvatar(finalBmp));
            } catch (Exception e) { e.printStackTrace(); }
        });
    }

    private void restoreAvatar() {
        String path = session.getAvatarPath();
        if (path == null || path.isEmpty()) return;
        File f = new File(path);
        if (!f.exists()) return;
        executor.execute(() -> {
            BitmapFactory.Options opts = new BitmapFactory.Options();
            opts.inSampleSize = 2;
            Bitmap bmp = BitmapFactory.decodeFile(path, opts);
            mainHandler.post(() -> showAvatar(bmp));
        });
    }

    private void showAvatar(Bitmap bmp) {
        if (binding == null || bmp == null) return;
        binding.imgAvatar.setImageBitmap(bmp);
        binding.imgAvatar.setVisibility(View.VISIBLE);
        binding.avatarFallback.setVisibility(View.GONE);
    }

    private static int sampleSize(BitmapFactory.Options o, int rW, int rH) {
        int h = o.outHeight, w = o.outWidth, s = 1;
        if (h > rH || w > rW) {
            int hh = h / 2, hw = w / 2;
            while ((hh / s) >= rH && (hw / s) >= rW) s *= 2;
        }
        return s;
    }

    private void toggleDark() {
        boolean dark = !session.isDarkMode();
        session.setDarkMode(dark);
        AppCompatDelegate.setDefaultNightMode(dark
                ? AppCompatDelegate.MODE_NIGHT_YES
                : AppCompatDelegate.MODE_NIGHT_NO);
        updateDarkLabel();
    }

    private void updateDarkLabel() {
        if (binding != null)
            binding.tvDarkModeValue.setText(session.isDarkMode() ? "On" : "Off");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
