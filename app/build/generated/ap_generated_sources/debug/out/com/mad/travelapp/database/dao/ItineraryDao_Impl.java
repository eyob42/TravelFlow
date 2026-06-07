package com.mad.travelapp.database.dao;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.mad.travelapp.database.entities.Itinerary;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class ItineraryDao_Impl implements ItineraryDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Itinerary> __insertionAdapterOfItinerary;

  private final EntityDeletionOrUpdateAdapter<Itinerary> __deletionAdapterOfItinerary;

  private final EntityDeletionOrUpdateAdapter<Itinerary> __updateAdapterOfItinerary;

  public ItineraryDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfItinerary = new EntityInsertionAdapter<Itinerary>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `itineraries` (`itineraryId`,`trip_id`,`day_number`,`activity_title`,`activity_time`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Itinerary value) {
        stmt.bindLong(1, value.getItineraryId());
        stmt.bindLong(2, value.getTripId());
        stmt.bindLong(3, value.getDayNumber());
        if (value.getActivityTitle() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getActivityTitle());
        }
        if (value.getActivityTime() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getActivityTime());
        }
        if (value.getNotes() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getNotes());
        }
      }
    };
    this.__deletionAdapterOfItinerary = new EntityDeletionOrUpdateAdapter<Itinerary>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `itineraries` WHERE `itineraryId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Itinerary value) {
        stmt.bindLong(1, value.getItineraryId());
      }
    };
    this.__updateAdapterOfItinerary = new EntityDeletionOrUpdateAdapter<Itinerary>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `itineraries` SET `itineraryId` = ?,`trip_id` = ?,`day_number` = ?,`activity_title` = ?,`activity_time` = ?,`notes` = ? WHERE `itineraryId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Itinerary value) {
        stmt.bindLong(1, value.getItineraryId());
        stmt.bindLong(2, value.getTripId());
        stmt.bindLong(3, value.getDayNumber());
        if (value.getActivityTitle() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getActivityTitle());
        }
        if (value.getActivityTime() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getActivityTime());
        }
        if (value.getNotes() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getNotes());
        }
        stmt.bindLong(7, value.getItineraryId());
      }
    };
  }

  @Override
  public void insert(final Itinerary itinerary) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfItinerary.insert(itinerary);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final Itinerary itinerary) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfItinerary.handle(itinerary);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Itinerary itinerary) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfItinerary.handle(itinerary);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<Itinerary>> getItineraryByTrip(final int tripId) {
    final String _sql = "SELECT * FROM itineraries WHERE trip_id = ? ORDER BY day_number ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tripId);
    return __db.getInvalidationTracker().createLiveData(new String[]{"itineraries"}, false, new Callable<List<Itinerary>>() {
      @Override
      public List<Itinerary> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfItineraryId = CursorUtil.getColumnIndexOrThrow(_cursor, "itineraryId");
          final int _cursorIndexOfTripId = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_id");
          final int _cursorIndexOfDayNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "day_number");
          final int _cursorIndexOfActivityTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "activity_title");
          final int _cursorIndexOfActivityTime = CursorUtil.getColumnIndexOrThrow(_cursor, "activity_time");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<Itinerary> _result = new ArrayList<Itinerary>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Itinerary _item;
            final int _tmpTripId;
            _tmpTripId = _cursor.getInt(_cursorIndexOfTripId);
            final int _tmpDayNumber;
            _tmpDayNumber = _cursor.getInt(_cursorIndexOfDayNumber);
            final String _tmpActivityTitle;
            if (_cursor.isNull(_cursorIndexOfActivityTitle)) {
              _tmpActivityTitle = null;
            } else {
              _tmpActivityTitle = _cursor.getString(_cursorIndexOfActivityTitle);
            }
            final String _tmpActivityTime;
            if (_cursor.isNull(_cursorIndexOfActivityTime)) {
              _tmpActivityTime = null;
            } else {
              _tmpActivityTime = _cursor.getString(_cursorIndexOfActivityTime);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new Itinerary(_tmpTripId,_tmpDayNumber,_tmpActivityTitle,_tmpActivityTime,_tmpNotes);
            final int _tmpItineraryId;
            _tmpItineraryId = _cursor.getInt(_cursorIndexOfItineraryId);
            _item.setItineraryId(_tmpItineraryId);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
