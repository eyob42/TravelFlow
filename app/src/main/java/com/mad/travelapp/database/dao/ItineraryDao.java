package com.mad.travelapp.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.mad.travelapp.database.entities.Itinerary;
import java.util.List;

@Dao
public interface ItineraryDao {
    @Insert void insert(Itinerary itinerary);
    @Update void update(Itinerary itinerary);
    @Delete void delete(Itinerary itinerary);

    @Query("SELECT * FROM itineraries WHERE trip_id = :tripId ORDER BY day_number ASC")
    LiveData<List<Itinerary>> getItineraryByTrip(int tripId);
}
