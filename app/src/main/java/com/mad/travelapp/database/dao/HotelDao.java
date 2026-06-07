package com.mad.travelapp.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.mad.travelapp.database.entities.Hotel;
import java.util.List;

@Dao
public interface HotelDao {
    @Insert void insert(Hotel hotel);
    @Update void update(Hotel hotel);
    @Delete void delete(Hotel hotel);

    @Query("SELECT * FROM hotels WHERE trip_id = :tripId")
    LiveData<List<Hotel>> getHotelsByTrip(int tripId);

    @Query("SELECT * FROM hotels WHERE hotelId = :hotelId LIMIT 1")
    LiveData<Hotel> getHotelById(int hotelId);
}
