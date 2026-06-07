package com.mad.travelapp.adapter;

import android.graphics.BitmapFactory;
import android.view.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.mad.travelapp.database.entities.Trip;
import com.mad.travelapp.databinding.ItemTripBinding;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.TripViewHolder> {
    private List<Trip> trips = new ArrayList<>();
    private OnTripClickListener listener;

    public interface OnTripClickListener { void onTripClick(Trip trip); }

    public TripAdapter(OnTripClickListener listener) { this.listener = listener; }

    public void setTrips(List<Trip> trips) {
        this.trips = trips != null ? trips : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new TripViewHolder(ItemTripBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        Trip trip = trips.get(position);
        holder.binding.tvTripName.setText(trip.getTripName());
        holder.binding.tvDestination.setText(trip.getDestination());
        holder.binding.tvDates.setText(trip.getStartDate() + " – " + trip.getEndDate());
        String status = trip.getStatus() != null ? trip.getStatus().toLowerCase() : "planned";
        holder.binding.tvStatus.setText(status.toUpperCase());
        
        int bgRes = com.mad.travelapp.R.drawable.bg_status_upcoming;
        if ("ongoing".equals(status)) bgRes = com.mad.travelapp.R.drawable.bg_status_ongoing;
        else if ("completed".equals(status)) bgRes = com.mad.travelapp.R.drawable.bg_status_completed;
        
        holder.binding.tvStatus.setBackgroundResource(bgRes);
        holder.binding.tvStatus.setTextColor(android.graphics.Color.WHITE);

        // Load cover image if saved
        String imgPath = trip.getImagePath();
        boolean hasImage = false;
        if (imgPath != null && !imgPath.isEmpty()) {
            File f = new File(imgPath);
            if (f.exists()) {
                holder.binding.imgTripCover.setImageBitmap(android.graphics.BitmapFactory.decodeFile(imgPath));
                holder.binding.imgTripCover.setVisibility(android.view.View.VISIBLE);
                holder.binding.viewGradientFallback.setVisibility(android.view.View.GONE);
                hasImage = true;
            }
        }

        if (!hasImage) {
            holder.binding.imgTripCover.setVisibility(android.view.View.GONE);
            holder.binding.viewGradientFallback.setVisibility(android.view.View.VISIBLE);
        }

        // Fix contrast: If using blue background fallback, use white text for sub-info
        int infoColor = hasImage ? 
                androidx.core.content.ContextCompat.getColor(holder.itemView.getContext(), com.mad.travelapp.R.color.text_secondary) :
                android.graphics.Color.WHITE;
        
        holder.binding.tvDestination.setTextColor(infoColor);
        holder.binding.tvDates.setTextColor(infoColor);
        // Ensure destination/calendar icons also contrast
        holder.binding.imgLocationIcon.setImageTintList(android.content.res.ColorStateList.valueOf(infoColor));
        holder.binding.imgCalendarIcon.setImageTintList(android.content.res.ColorStateList.valueOf(infoColor));

        holder.itemView.setOnClickListener(v -> listener.onTripClick(trip));
    }

    @Override public int getItemCount() { return trips.size(); }

    static class TripViewHolder extends RecyclerView.ViewHolder {
        ItemTripBinding binding;
        TripViewHolder(ItemTripBinding b) { super(b.getRoot()); binding = b; }
    }
}
