package com.mad.travelapp.database.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;
import androidx.room.ForeignKey;

@Entity(tableName = "hotels",
        foreignKeys = @ForeignKey(entity = Trip.class,
                parentColumns = "tripId",
                childColumns = "trip_id",
                onDelete = ForeignKey.CASCADE))
public class Hotel {

    @PrimaryKey(autoGenerate = true)
    private int hotelId;

    @ColumnInfo(name = "trip_id", index = true)
    private int tripId;

    @ColumnInfo(name = "hotel_name")
    private String hotelName;

    @ColumnInfo(name = "location")
    private String location;

    @ColumnInfo(name = "check_in_date")
    private String checkInDate;

    @ColumnInfo(name = "check_out_date")
    private String checkOutDate;

    @ColumnInfo(name = "price_per_night")
    private double pricePerNight;

    @ColumnInfo(name = "image_path")
    private String imagePath;

    public Hotel(int tripId, String hotelName, String location, String checkInDate, String checkOutDate, double pricePerNight, String imagePath) {
        this.tripId = tripId;
        this.hotelName = hotelName;
        this.location = location;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.pricePerNight = pricePerNight;
        this.imagePath = imagePath;
    }

    public int getHotelId() { return hotelId; }
    public void setHotelId(int hotelId) { this.hotelId = hotelId; }
    public int getTripId() { return tripId; }
    public void setTripId(int tripId) { this.tripId = tripId; }
    public String getHotelName() { return hotelName; }
    public void setHotelName(String hotelName) { this.hotelName = hotelName; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getCheckInDate() { return checkInDate; }
    public void setCheckInDate(String checkInDate) { this.checkInDate = checkInDate; }
    public String getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(String checkOutDate) { this.checkOutDate = checkOutDate; }
    public double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(double pricePerNight) { this.pricePerNight = pricePerNight; }
    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}
