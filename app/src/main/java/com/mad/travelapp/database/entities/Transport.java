package com.mad.travelapp.database.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;
import androidx.room.ForeignKey;

@Entity(tableName = "transports",
        foreignKeys = @ForeignKey(entity = Trip.class,
                parentColumns = "tripId",
                childColumns = "trip_id",
                onDelete = ForeignKey.CASCADE))
public class Transport {

    @PrimaryKey(autoGenerate = true)
    private int transportId;

    @ColumnInfo(name = "trip_id", index = true)
    private int tripId;

    @ColumnInfo(name = "type")
    private String type; // flight, bus, train, car

    @ColumnInfo(name = "from_location")
    private String fromLocation;

    @ColumnInfo(name = "to_location")
    private String toLocation;

    @ColumnInfo(name = "departure_time")
    private String departureTime;

    @ColumnInfo(name = "cost")
    private double cost;

    public Transport(int tripId, String type, String fromLocation, String toLocation, String departureTime, double cost) {
        this.tripId = tripId;
        this.type = type;
        this.fromLocation = fromLocation;
        this.toLocation = toLocation;
        this.departureTime = departureTime;
        this.cost = cost;
    }

    public int getTransportId() { return transportId; }
    public void setTransportId(int transportId) { this.transportId = transportId; }
    public int getTripId() { return tripId; }
    public void setTripId(int tripId) { this.tripId = tripId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getFromLocation() { return fromLocation; }
    public void setFromLocation(String fromLocation) { this.fromLocation = fromLocation; }
    public String getToLocation() { return toLocation; }
    public void setToLocation(String toLocation) { this.toLocation = toLocation; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }
}
