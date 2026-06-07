package com.mad.travelapp.adapter;

import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.mad.travelapp.database.entities.Hotel;
import com.mad.travelapp.databinding.ItemHotelBinding;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HotelAdapter extends RecyclerView.Adapter<HotelAdapter.HotelViewHolder> {
    private List<Hotel> hotels = new ArrayList<>();
    private OnHotelClickListener listener;

    public interface OnHotelClickListener {
        void onHotelClick(Hotel hotel);
        void onHotelLongClick(Hotel hotel);
    }

    public void setOnHotelClickListener(OnHotelClickListener listener) {
        this.listener = listener;
    }

    public void setHotels(List<Hotel> hotels) {
        this.hotels = hotels != null ? hotels : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull @Override
    public HotelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new HotelViewHolder(ItemHotelBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull HotelViewHolder holder, int position) {
        Hotel hotel = hotels.get(position);
        holder.binding.tvHotelName.setText(hotel.getHotelName());
        holder.binding.tvLocation.setText(hotel.getLocation());
        holder.binding.tvDates.setText(hotel.getCheckInDate() + " – " + hotel.getCheckOutDate());
        holder.binding.tvPrice.setText(String.format(Locale.getDefault(), "$%.2f", hotel.getPricePerNight()));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onHotelClick(hotel);
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) listener.onHotelLongClick(hotel);
            return true;
        });

        String imgPath = hotel.getImagePath();
        if (imgPath != null && !imgPath.isEmpty() && new File(imgPath).exists()) {
            holder.binding.imgHotel.setImageBitmap(BitmapFactory.decodeFile(imgPath));
            holder.binding.imgHotel.setPadding(0, 0, 0, 0);
            holder.binding.imgHotel.setImageTintList(null);
            holder.binding.imgOverlay.setVisibility(View.GONE);
        } else {
            holder.binding.imgHotel.setImageResource(com.mad.travelapp.R.drawable.ic_image_placeholder);
            holder.binding.imgHotel.setPadding(30, 30, 30, 30);
            holder.binding.imgOverlay.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public int getItemCount() { return hotels.size(); }

    static class HotelViewHolder extends RecyclerView.ViewHolder {
        ItemHotelBinding binding;
        HotelViewHolder(ItemHotelBinding b) { super(b.getRoot()); binding = b; }
    }
}
