package com.mad.travelapp.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.mad.travelapp.database.entities.Expense;
import java.util.List;

@Dao
public interface ExpenseDao {
    @Insert  void insert(Expense expense);
    @Update  void update(Expense expense);
    @Delete  void delete(Expense expense);

    @Query("SELECT * FROM expenses WHERE trip_id = :tripId")
    LiveData<List<Expense>> getExpensesByTrip(int tripId);

    @Query("SELECT SUM(amount) FROM expenses WHERE trip_id = :tripId")
    LiveData<Double> getTotalExpenseByTrip(int tripId);

    // JOIN query — total across ALL trips for a user (used in HomeFragment)
    @Query("SELECT SUM(e.amount) FROM expenses e " +
           "INNER JOIN trips t ON e.trip_id = t.tripId " +
           "WHERE t.user_id = :userId")
    LiveData<Double> getTotalExpenseByUser(int userId);
}
