package com.mad.travelapp.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.mad.travelapp.database.entities.Trip;
import java.util.List;

@Dao
public interface TripDao {
    @Insert
    void insert(Trip trip);

    @Update
    void update(Trip trip);

    @Delete
    void delete(Trip trip);

    @Query("SELECT * FROM trips WHERE user_id = :userId ORDER BY start_date DESC")
    LiveData<List<Trip>> getAllTripsByUser(int userId);

    @Query("SELECT * FROM trips WHERE tripId = :tripId LIMIT 1")
    LiveData<Trip> getTripById(int tripId);

    @Query("SELECT COUNT(*) FROM trips WHERE user_id = :userId")
    LiveData<Integer> getTripCount(int userId);
}
