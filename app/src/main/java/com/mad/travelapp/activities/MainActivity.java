package com.mad.travelapp.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.mad.travelapp.R;
import com.mad.travelapp.SessionManager;
import com.mad.travelapp.databinding.ActivityMainBinding;
import com.mad.travelapp.fragments.*;

public class MainActivity extends AppCompatActivity {
    public ActivityMainBinding binding;
    private SessionManager sessionManager;

    private static final String TAG_HOME    = "HOME";
    private static final String TAG_TRIPS   = "TRIPS";
    private static final String TAG_PROFILE = "PROFILE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        sessionManager = new SessionManager(this);
        AppCompatDelegate.setDefaultNightMode(
                sessionManager.isDarkMode()
                        ? AppCompatDelegate.MODE_NIGHT_YES
                        : AppCompatDelegate.MODE_NIGHT_NO);

        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (savedInstanceState == null) {
            showFragment(TAG_HOME);
        }

        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if      (id == R.id.nav_home)    showFragment(TAG_HOME);
            else if (id == R.id.nav_trips)   showFragment(TAG_TRIPS);
            else if (id == R.id.nav_profile) showFragment(TAG_PROFILE);
            return true;
        });
    }

    private void showFragment(String tag) {
        androidx.fragment.app.FragmentManager fm = getSupportFragmentManager();
        Fragment existing = fm.findFragmentByTag(tag);

        FragmentTransaction tx = fm.beginTransaction();

        // Hide all current fragments
        for (Fragment f : fm.getFragments()) {
            tx.hide(f);
        }

        if (existing != null) {
            tx.show(existing);
        } else {
            Fragment newFrag;
            switch (tag) {
                case TAG_TRIPS:   newFrag = new TripsFragment();   break;
                case TAG_PROFILE: newFrag = new ProfileFragment(); break;
                default:          newFrag = new HomeFragment();    break;
            }
            tx.add(R.id.fragment_container, newFrag, tag);
        }
        tx.commit();
    }

    public void logout() {
        sessionManager.clearSession();
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }
}
