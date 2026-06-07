package com.mad.travelapp.database.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;
import androidx.room.ForeignKey;

@Entity(tableName = "itineraries",
        foreignKeys = @ForeignKey(entity = Trip.class,
                parentColumns = "tripId",
                childColumns = "trip_id",
                onDelete = ForeignKey.CASCADE))
public class Itinerary {

    @PrimaryKey(autoGenerate = true)
    private int itineraryId;

    @ColumnInfo(name = "trip_id", index = true)
    private int tripId;

    @ColumnInfo(name = "day_number")
    private int dayNumber;

    @ColumnInfo(name = "activity_title")
    private String activityTitle;

    @ColumnInfo(name = "activity_time")
    private String activityTime;

    @ColumnInfo(name = "notes")
    private String notes;

    public Itinerary(int tripId, int dayNumber, String activityTitle, String activityTime, String notes) {
        this.tripId = tripId;
        this.dayNumber = dayNumber;
        this.activityTitle = activityTitle;
        this.activityTime = activityTime;
        this.notes = notes;
    }

    public int getItineraryId() { return itineraryId; }
    public void setItineraryId(int itineraryId) { this.itineraryId = itineraryId; }
    public int getTripId() { return tripId; }
    public void setTripId(int tripId) { this.tripId = tripId; }
    public int getDayNumber() { return dayNumber; }
    public void setDayNumber(int dayNumber) { this.dayNumber = dayNumber; }
    public String getActivityTitle() { return activityTitle; }
    public void setActivityTitle(String activityTitle) { this.activityTitle = activityTitle; }
    public String getActivityTime() { return activityTime; }
    public void setActivityTime(String activityTime) { this.activityTime = activityTime; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
