package com.mad.travelapp.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.mad.travelapp.database.entities.Review;
import java.util.List;

@Dao
public interface ReviewDao {
    @Insert void insert(Review review);
    @Update void update(Review review);
    @Delete void delete(Review review);

    @Query("SELECT * FROM reviews WHERE trip_id = :tripId")
    LiveData<List<Review>> getReviewsByTrip(int tripId);
}
