package com.mad.travelapp.database.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;
import androidx.room.ForeignKey;

@Entity(tableName = "expenses",
        foreignKeys = @ForeignKey(entity = Trip.class,
                parentColumns = "tripId",
                childColumns = "trip_id",
                onDelete = ForeignKey.CASCADE))
public class Expense {

    @PrimaryKey(autoGenerate = true)
    private int expenseId;

    @ColumnInfo(name = "trip_id", index = true)
    private int tripId;

    @ColumnInfo(name = "category")
    private String category; // food, transport, hotel, other

    @ColumnInfo(name = "amount")
    private double amount;

    @ColumnInfo(name = "description")
    private String description;

    @ColumnInfo(name = "date")
    private String date;

    public Expense(int tripId, String category, double amount, String description, String date) {
        this.tripId = tripId;
        this.category = category;
        this.amount = amount;
        this.description = description;
        this.date = date;
    }

    public int getExpenseId() { return expenseId; }
    public void setExpenseId(int expenseId) { this.expenseId = expenseId; }
    public int getTripId() { return tripId; }
    public void setTripId(int tripId) { this.tripId = tripId; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}
