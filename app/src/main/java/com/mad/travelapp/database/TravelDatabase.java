package com.mad.travelapp.database;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.mad.travelapp.database.dao.*;
import com.mad.travelapp.database.entities.*;

@Database(entities = {User.class, Trip.class, Hotel.class, Transport.class,
        Itinerary.class, Expense.class, Review.class},
        version = 3, exportSchema = false)
public abstract class TravelDatabase extends RoomDatabase {

    private static volatile TravelDatabase INSTANCE;

    /** Adds image_path column to trips — preserves all existing data */
    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase db) {
            db.execSQL(
                "ALTER TABLE trips ADD COLUMN image_path TEXT"
            );
        }
    };

    /** Adds image_path column to hotels */
    static final Migration MIGRATION_2_3 = new Migration(2, 3) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase db) {
            db.execSQL(
                "ALTER TABLE hotels ADD COLUMN image_path TEXT"
            );
        }
    };

    public abstract UserDao       userDao();
    public abstract TripDao       tripDao();
    public abstract HotelDao      hotelDao();
    public abstract TransportDao  transportDao();
    public abstract ItineraryDao  itineraryDao();
    public abstract ExpenseDao    expenseDao();
    public abstract ReviewDao     reviewDao();

    public static TravelDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (TravelDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            TravelDatabase.class,
                            "travel_database"
                    )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                    .fallbackToDestructiveMigration() // safety net only
                    .build();
                }
            }
        }
        return INSTANCE;
    }
}
