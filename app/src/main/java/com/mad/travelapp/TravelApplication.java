package com.mad.travelapp;

import android.app.Application;
import com.mad.travelapp.database.TravelDatabase;

public class TravelApplication extends Application {
    private TravelDatabase database;

    @Override
    public void onCreate() {
        super.onCreate();
        database = TravelDatabase.getInstance(this);
    }

    public TravelDatabase getDatabase() {
        return database;
    }
}
