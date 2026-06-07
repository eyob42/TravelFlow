package com.mad.travelapp.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.mad.travelapp.database.TravelDatabase;
import com.mad.travelapp.database.dao.*;
import com.mad.travelapp.database.entities.*;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TripRepository {
    private final TripDao       tripDao;
    private final HotelDao      hotelDao;
    private final TransportDao  transportDao;
    private final ItineraryDao  itineraryDao;
    private final ExpenseDao    expenseDao;
    private final ReviewDao     reviewDao;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public TripRepository(Application application) {
        TravelDatabase db = TravelDatabase.getInstance(application);
        tripDao       = db.tripDao();
        hotelDao      = db.hotelDao();
        transportDao  = db.transportDao();
        itineraryDao  = db.itineraryDao();
        expenseDao    = db.expenseDao();
        reviewDao     = db.reviewDao();
    }

    // --- Trip ---
    public void insertTrip(Trip trip)   { executor.execute(() -> tripDao.insert(trip)); }
    public void updateTrip(Trip trip)   { executor.execute(() -> tripDao.update(trip)); }
    public void deleteTrip(Trip trip)   { executor.execute(() -> tripDao.delete(trip)); }
    public LiveData<List<Trip>> getAllTripsByUser(int userId) { return tripDao.getAllTripsByUser(userId); }
    public LiveData<Trip>       getTripById(int id)          { return tripDao.getTripById(id); }
    public LiveData<Integer>    getTripCount(int userId)     { return tripDao.getTripCount(userId); }

    // --- Hotel ---
    public void insertHotel(Hotel h)   { executor.execute(() -> hotelDao.insert(h)); }
    public void updateHotel(Hotel h)   { executor.execute(() -> hotelDao.update(h)); }
    public void deleteHotel(Hotel h)   { executor.execute(() -> hotelDao.delete(h)); }
    public LiveData<List<Hotel>> getHotelsByTrip(int tripId) { return hotelDao.getHotelsByTrip(tripId); }
    public LiveData<Hotel>       getHotelById(int id)        { return hotelDao.getHotelById(id); }

    // --- Transport ---
    public void insertTransport(Transport t)   { executor.execute(() -> transportDao.insert(t)); }
    public void updateTransport(Transport t)   { executor.execute(() -> transportDao.update(t)); }
    public void deleteTransport(Transport t)   { executor.execute(() -> transportDao.delete(t)); }
    public LiveData<List<Transport>> getTransportsByTrip(int id) { return transportDao.getTransportsByTrip(id); }

    // --- Itinerary ---
    public void insertItinerary(Itinerary i)   { executor.execute(() -> itineraryDao.insert(i)); }
    public void updateItinerary(Itinerary i)   { executor.execute(() -> itineraryDao.update(i)); }
    public void deleteItinerary(Itinerary i)   { executor.execute(() -> itineraryDao.delete(i)); }
    public LiveData<List<Itinerary>> getItineraryByTrip(int id) { return itineraryDao.getItineraryByTrip(id); }

    // --- Expense ---
    public void insertExpense(Expense e)   { executor.execute(() -> expenseDao.insert(e)); }
    public void updateExpense(Expense e)   { executor.execute(() -> expenseDao.update(e)); }
    public void deleteExpense(Expense e)   { executor.execute(() -> expenseDao.delete(e)); }
    public LiveData<List<Expense>> getExpensesByTrip(int tripId) { return expenseDao.getExpensesByTrip(tripId); }
    public LiveData<Double> getTotalExpense(int tripId)          { return expenseDao.getTotalExpenseByTrip(tripId); }
    public LiveData<Double> getTotalExpenseByUser(int userId)    { return expenseDao.getTotalExpenseByUser(userId); }

    // --- Review ---
    public void insertReview(Review r)   { executor.execute(() -> reviewDao.insert(r)); }
    public void updateReview(Review r)   { executor.execute(() -> reviewDao.update(r)); }
    public void deleteReview(Review r)   { executor.execute(() -> reviewDao.delete(r)); }
    public LiveData<List<Review>> getReviewsByTrip(int tripId) { return reviewDao.getReviewsByTrip(tripId); }
}
