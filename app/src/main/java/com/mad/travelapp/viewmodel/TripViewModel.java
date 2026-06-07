package com.mad.travelapp.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.mad.travelapp.database.entities.*;
import com.mad.travelapp.repository.TripRepository;
import java.util.List;

public class TripViewModel extends AndroidViewModel {
    private final TripRepository repository;

    public TripViewModel(@NonNull Application application) {
        super(application);
        repository = new TripRepository(application);
    }

    // Trip
    public void insertTrip(Trip trip)   { repository.insertTrip(trip); }
    public void updateTrip(Trip trip)   { repository.updateTrip(trip); }
    public void deleteTrip(Trip trip)   { repository.deleteTrip(trip); }
    public LiveData<List<Trip>> getAllTripsByUser(int userId) { return repository.getAllTripsByUser(userId); }
    public LiveData<Trip>       getTripById(int id)          { return repository.getTripById(id); }
    public LiveData<Integer>    getTripCount(int userId)     { return repository.getTripCount(userId); }

    // Hotel
    public void insertHotel(Hotel h)   { repository.insertHotel(h); }
    public void updateHotel(Hotel h)   { repository.updateHotel(h); }
    public void deleteHotel(Hotel h)   { repository.deleteHotel(h); }
    public LiveData<List<Hotel>> getHotelsByTrip(int tripId) { return repository.getHotelsByTrip(tripId); }
    public LiveData<Hotel>       getHotelById(int id)        { return repository.getHotelById(id); }

    // Transport
    public void insertTransport(Transport t)   { repository.insertTransport(t); }
    public void updateTransport(Transport t)   { repository.updateTransport(t); }
    public void deleteTransport(Transport t)   { repository.deleteTransport(t); }
    public LiveData<List<Transport>> getTransportsByTrip(int id) { return repository.getTransportsByTrip(id); }

    // Itinerary
    public void insertItinerary(Itinerary i)   { repository.insertItinerary(i); }
    public void updateItinerary(Itinerary i)   { repository.updateItinerary(i); }
    public void deleteItinerary(Itinerary i)   { repository.deleteItinerary(i); }
    public LiveData<List<Itinerary>> getItineraryByTrip(int id) { return repository.getItineraryByTrip(id); }

    // Expense
    public void insertExpense(Expense e)   { repository.insertExpense(e); }
    public void updateExpense(Expense e)   { repository.updateExpense(e); }
    public void deleteExpense(Expense e)   { repository.deleteExpense(e); }
    public LiveData<List<Expense>> getExpensesByTrip(int id)     { return repository.getExpensesByTrip(id); }
    public LiveData<Double>        getTotalExpense(int tripId)    { return repository.getTotalExpense(tripId); }
    public LiveData<Double>        getTotalExpenseByUser(int uid) { return repository.getTotalExpenseByUser(uid); }

    // Review
    public void insertReview(Review r)   { repository.insertReview(r); }
    public void updateReview(Review r)   { repository.updateReview(r); }
    public void deleteReview(Review r)   { repository.deleteReview(r); }
    public LiveData<List<Review>> getReviewsByTrip(int tripId) { return repository.getReviewsByTrip(tripId); }
}
