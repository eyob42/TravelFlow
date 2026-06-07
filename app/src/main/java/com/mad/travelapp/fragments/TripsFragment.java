package com.mad.travelapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mad.travelapp.R;
import com.mad.travelapp.SessionManager;
import com.mad.travelapp.activities.AddTripActivity;
import com.mad.travelapp.activities.TripDetailActivity;
import com.mad.travelapp.adapter.TripAdapter;
import com.mad.travelapp.database.entities.Trip;
import com.mad.travelapp.databinding.FragmentTripsBinding;
import com.mad.travelapp.viewmodel.TripViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TripsFragment extends Fragment {
    private FragmentTripsBinding binding;
    private TripViewModel vm;
    private TripAdapter adapter;
    private SessionManager session;
    private List<Trip> allTrips = new ArrayList<>();
    private String activeFilter = "all";

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentTripsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        vm      = new ViewModelProvider(this).get(TripViewModel.class);
        session = new SessionManager(requireContext());

        adapter = new TripAdapter(trip -> {
            Intent i = new Intent(requireContext(), TripDetailActivity.class);
            i.putExtra("tripId", trip.getTripId());
            startActivity(i);
        });

        binding.recyclerTrips.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerTrips.setAdapter(adapter);

        // Single observer — store full list, apply filter locally
        vm.getAllTripsByUser(session.getUserId())
          .observe(getViewLifecycleOwner(), trips -> {
              allTrips = trips != null ? trips : new ArrayList<>();
              binding.tvTripCount.setText(allTrips.size() + " trips");
              applyFilter(activeFilter);
          });

        setupFilterChips();

        binding.fabAddTrip.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), AddTripActivity.class)));
    }

    private void applyFilter(String filter) {
        List<Trip> filtered;
        if ("all".equals(filter)) {
            filtered = allTrips;
        } else {
            filtered = allTrips.stream()
                    .filter(t -> t.getStatus() != null
                            && t.getStatus().equalsIgnoreCase(filter))
                    .collect(Collectors.toList());
        }
        boolean empty = filtered.isEmpty();
        binding.layoutEmptyState.setVisibility(empty ? View.VISIBLE : View.GONE);
        binding.recyclerTrips.setVisibility(empty ? View.GONE : View.VISIBLE);
        adapter.setTrips(filtered);
    }

    private void setupFilterChips() {
        TextView[] chips   = {binding.chipAll, binding.chipUpcoming,
                              binding.chipOngoing, binding.chipCompleted};
        String[]   filters = {"all", "planned", "ongoing", "completed"};

        for (int i = 0; i < chips.length; i++) {
            final String filter = filters[i];
            final TextView chip = chips[i];
            chip.setOnClickListener(v -> {
                activeFilter = filter;
                // Reset all chips
                for (TextView c : chips) {
                    c.setBackgroundResource(R.drawable.bg_chip_unselected);
                    c.setTextColor(getResources().getColor(R.color.text_secondary, null));
                }
                // Activate selected chip
                chip.setBackgroundResource(R.drawable.bg_chip_selected);
                chip.setTextColor(getResources().getColor(R.color.white, null));
                // Filter locally — no new observer
                applyFilter(filter);
            });
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
