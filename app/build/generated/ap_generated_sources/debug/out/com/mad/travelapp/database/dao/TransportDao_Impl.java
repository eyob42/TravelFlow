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
import com.mad.travelapp.database.entities.Transport;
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
public final class TransportDao_Impl implements TransportDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Transport> __insertionAdapterOfTransport;

  private final EntityDeletionOrUpdateAdapter<Transport> __deletionAdapterOfTransport;

  private final EntityDeletionOrUpdateAdapter<Transport> __updateAdapterOfTransport;

  public TransportDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTransport = new EntityInsertionAdapter<Transport>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `transports` (`transportId`,`trip_id`,`type`,`from_location`,`to_location`,`departure_time`,`cost`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Transport value) {
        stmt.bindLong(1, value.getTransportId());
        stmt.bindLong(2, value.getTripId());
        if (value.getType() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getType());
        }
        if (value.getFromLocation() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getFromLocation());
        }
        if (value.getToLocation() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getToLocation());
        }
        if (value.getDepartureTime() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getDepartureTime());
        }
        stmt.bindDouble(7, value.getCost());
      }
    };
    this.__deletionAdapterOfTransport = new EntityDeletionOrUpdateAdapter<Transport>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `transports` WHERE `transportId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Transport value) {
        stmt.bindLong(1, value.getTransportId());
      }
    };
    this.__updateAdapterOfTransport = new EntityDeletionOrUpdateAdapter<Transport>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `transports` SET `transportId` = ?,`trip_id` = ?,`type` = ?,`from_location` = ?,`to_location` = ?,`departure_time` = ?,`cost` = ? WHERE `transportId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Transport value) {
        stmt.bindLong(1, value.getTransportId());
        stmt.bindLong(2, value.getTripId());
        if (value.getType() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getType());
        }
        if (value.getFromLocation() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getFromLocation());
        }
        if (value.getToLocation() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getToLocation());
        }
        if (value.getDepartureTime() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getDepartureTime());
        }
        stmt.bindDouble(7, value.getCost());
        stmt.bindLong(8, value.getTransportId());
      }
    };
  }

  @Override
  public void insert(final Transport transport) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfTransport.insert(transport);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final Transport transport) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfTransport.handle(transport);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Transport transport) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfTransport.handle(transport);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<Transport>> getTransportsByTrip(final int tripId) {
    final String _sql = "SELECT * FROM transports WHERE trip_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tripId);
    return __db.getInvalidationTracker().createLiveData(new String[]{"transports"}, false, new Callable<List<Transport>>() {
      @Override
      public List<Transport> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfTransportId = CursorUtil.getColumnIndexOrThrow(_cursor, "transportId");
          final int _cursorIndexOfTripId = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_id");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfFromLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "from_location");
          final int _cursorIndexOfToLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "to_location");
          final int _cursorIndexOfDepartureTime = CursorUtil.getColumnIndexOrThrow(_cursor, "departure_time");
          final int _cursorIndexOfCost = CursorUtil.getColumnIndexOrThrow(_cursor, "cost");
          final List<Transport> _result = new ArrayList<Transport>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Transport _item;
            final int _tmpTripId;
            _tmpTripId = _cursor.getInt(_cursorIndexOfTripId);
            final String _tmpType;
            if (_cursor.isNull(_cursorIndexOfType)) {
              _tmpType = null;
            } else {
              _tmpType = _cursor.getString(_cursorIndexOfType);
            }
            final String _tmpFromLocation;
            if (_cursor.isNull(_cursorIndexOfFromLocation)) {
              _tmpFromLocation = null;
            } else {
              _tmpFromLocation = _cursor.getString(_cursorIndexOfFromLocation);
            }
            final String _tmpToLocation;
            if (_cursor.isNull(_cursorIndexOfToLocation)) {
              _tmpToLocation = null;
            } else {
              _tmpToLocation = _cursor.getString(_cursorIndexOfToLocation);
            }
            final String _tmpDepartureTime;
            if (_cursor.isNull(_cursorIndexOfDepartureTime)) {
              _tmpDepartureTime = null;
            } else {
              _tmpDepartureTime = _cursor.getString(_cursorIndexOfDepartureTime);
            }
            final double _tmpCost;
            _tmpCost = _cursor.getDouble(_cursorIndexOfCost);
            _item = new Transport(_tmpTripId,_tmpType,_tmpFromLocation,_tmpToLocation,_tmpDepartureTime,_tmpCost);
            final int _tmpTransportId;
            _tmpTransportId = _cursor.getInt(_cursorIndexOfTransportId);
            _item.setTransportId(_tmpTransportId);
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
