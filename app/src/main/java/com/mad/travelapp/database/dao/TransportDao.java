package com.mad.travelapp.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.mad.travelapp.database.entities.Transport;
import java.util.List;

@Dao
public interface TransportDao {
    @Insert void insert(Transport transport);
    @Update void update(Transport transport);
    @Delete void delete(Transport transport);

    @Query("SELECT * FROM transports WHERE trip_id = :tripId")
    LiveData<List<Transport>> getTransportsByTrip(int tripId);
}
