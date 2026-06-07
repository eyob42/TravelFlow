package com.mad.travelapp.database.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;
import androidx.room.ForeignKey;

@Entity(tableName = "reviews",
        foreignKeys = @ForeignKey(entity = Trip.class,
                parentColumns = "tripId",
                childColumns = "trip_id",
                onDelete = ForeignKey.CASCADE))
public class Review {

    @PrimaryKey(autoGenerate = true)
    private int reviewId;

    @ColumnInfo(name = "trip_id", index = true)
    private int tripId;

    @ColumnInfo(name = "rating")
    private int rating; // 1 to 5

    @ColumnInfo(name = "comment")
    private String comment;

    @ColumnInfo(name = "review_date")
    private String reviewDate;

    public Review(int tripId, int rating, String comment, String reviewDate) {
        this.tripId = tripId;
        this.rating = rating;
        this.comment = comment;
        this.reviewDate = reviewDate;
    }

    public int getReviewId() { return reviewId; }
    public void setReviewId(int reviewId) { this.reviewId = reviewId; }
    public int getTripId() { return tripId; }
    public void setTripId(int tripId) { this.tripId = tripId; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public String getReviewDate() { return reviewDate; }
    public void setReviewDate(String reviewDate) { this.reviewDate = reviewDate; }
}
