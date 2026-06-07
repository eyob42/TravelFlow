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
import com.mad.travelapp.database.entities.Hotel;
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
public final class HotelDao_Impl implements HotelDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Hotel> __insertionAdapterOfHotel;

  private final EntityDeletionOrUpdateAdapter<Hotel> __deletionAdapterOfHotel;

  private final EntityDeletionOrUpdateAdapter<Hotel> __updateAdapterOfHotel;

  public HotelDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfHotel = new EntityInsertionAdapter<Hotel>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `hotels` (`hotelId`,`trip_id`,`hotel_name`,`location`,`check_in_date`,`check_out_date`,`price_per_night`,`image_path`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Hotel value) {
        stmt.bindLong(1, value.getHotelId());
        stmt.bindLong(2, value.getTripId());
        if (value.getHotelName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getHotelName());
        }
        if (value.getLocation() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getLocation());
        }
        if (value.getCheckInDate() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getCheckInDate());
        }
        if (value.getCheckOutDate() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getCheckOutDate());
        }
        stmt.bindDouble(7, value.getPricePerNight());
        if (value.getImagePath() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getImagePath());
        }
      }
    };
    this.__deletionAdapterOfHotel = new EntityDeletionOrUpdateAdapter<Hotel>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `hotels` WHERE `hotelId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Hotel value) {
        stmt.bindLong(1, value.getHotelId());
      }
    };
    this.__updateAdapterOfHotel = new EntityDeletionOrUpdateAdapter<Hotel>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `hotels` SET `hotelId` = ?,`trip_id` = ?,`hotel_name` = ?,`location` = ?,`check_in_date` = ?,`check_out_date` = ?,`price_per_night` = ?,`image_path` = ? WHERE `hotelId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Hotel value) {
        stmt.bindLong(1, value.getHotelId());
        stmt.bindLong(2, value.getTripId());
        if (value.getHotelName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getHotelName());
        }
        if (value.getLocation() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getLocation());
        }
        if (value.getCheckInDate() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getCheckInDate());
        }
        if (value.getCheckOutDate() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getCheckOutDate());
        }
        stmt.bindDouble(7, value.getPricePerNight());
        if (value.getImagePath() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getImagePath());
        }
        stmt.bindLong(9, value.getHotelId());
      }
    };
  }

  @Override
  public void insert(final Hotel hotel) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfHotel.insert(hotel);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final Hotel hotel) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfHotel.handle(hotel);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Hotel hotel) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfHotel.handle(hotel);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<Hotel>> getHotelsByTrip(final int tripId) {
    final String _sql = "SELECT * FROM hotels WHERE trip_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tripId);
    return __db.getInvalidationTracker().createLiveData(new String[]{"hotels"}, false, new Callable<List<Hotel>>() {
      @Override
      public List<Hotel> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfHotelId = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelId");
          final int _cursorIndexOfTripId = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_id");
          final int _cursorIndexOfHotelName = CursorUtil.getColumnIndexOrThrow(_cursor, "hotel_name");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfCheckInDate = CursorUtil.getColumnIndexOrThrow(_cursor, "check_in_date");
          final int _cursorIndexOfCheckOutDate = CursorUtil.getColumnIndexOrThrow(_cursor, "check_out_date");
          final int _cursorIndexOfPricePerNight = CursorUtil.getColumnIndexOrThrow(_cursor, "price_per_night");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final List<Hotel> _result = new ArrayList<Hotel>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Hotel _item;
            final int _tmpTripId;
            _tmpTripId = _cursor.getInt(_cursorIndexOfTripId);
            final String _tmpHotelName;
            if (_cursor.isNull(_cursorIndexOfHotelName)) {
              _tmpHotelName = null;
            } else {
              _tmpHotelName = _cursor.getString(_cursorIndexOfHotelName);
            }
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final String _tmpCheckInDate;
            if (_cursor.isNull(_cursorIndexOfCheckInDate)) {
              _tmpCheckInDate = null;
            } else {
              _tmpCheckInDate = _cursor.getString(_cursorIndexOfCheckInDate);
            }
            final String _tmpCheckOutDate;
            if (_cursor.isNull(_cursorIndexOfCheckOutDate)) {
              _tmpCheckOutDate = null;
            } else {
              _tmpCheckOutDate = _cursor.getString(_cursorIndexOfCheckOutDate);
            }
            final double _tmpPricePerNight;
            _tmpPricePerNight = _cursor.getDouble(_cursorIndexOfPricePerNight);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item = new Hotel(_tmpTripId,_tmpHotelName,_tmpLocation,_tmpCheckInDate,_tmpCheckOutDate,_tmpPricePerNight,_tmpImagePath);
            final int _tmpHotelId;
            _tmpHotelId = _cursor.getInt(_cursorIndexOfHotelId);
            _item.setHotelId(_tmpHotelId);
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

  @Override
  public LiveData<Hotel> getHotelById(final int hotelId) {
    final String _sql = "SELECT * FROM hotels WHERE hotelId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, hotelId);
    return __db.getInvalidationTracker().createLiveData(new String[]{"hotels"}, false, new Callable<Hotel>() {
      @Override
      public Hotel call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfHotelId = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelId");
          final int _cursorIndexOfTripId = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_id");
          final int _cursorIndexOfHotelName = CursorUtil.getColumnIndexOrThrow(_cursor, "hotel_name");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfCheckInDate = CursorUtil.getColumnIndexOrThrow(_cursor, "check_in_date");
          final int _cursorIndexOfCheckOutDate = CursorUtil.getColumnIndexOrThrow(_cursor, "check_out_date");
          final int _cursorIndexOfPricePerNight = CursorUtil.getColumnIndexOrThrow(_cursor, "price_per_night");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final Hotel _result;
          if(_cursor.moveToFirst()) {
            final int _tmpTripId;
            _tmpTripId = _cursor.getInt(_cursorIndexOfTripId);
            final String _tmpHotelName;
            if (_cursor.isNull(_cursorIndexOfHotelName)) {
              _tmpHotelName = null;
            } else {
              _tmpHotelName = _cursor.getString(_cursorIndexOfHotelName);
            }
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final String _tmpCheckInDate;
            if (_cursor.isNull(_cursorIndexOfCheckInDate)) {
              _tmpCheckInDate = null;
            } else {
              _tmpCheckInDate = _cursor.getString(_cursorIndexOfCheckInDate);
            }
            final String _tmpCheckOutDate;
            if (_cursor.isNull(_cursorIndexOfCheckOutDate)) {
              _tmpCheckOutDate = null;
            } else {
              _tmpCheckOutDate = _cursor.getString(_cursorIndexOfCheckOutDate);
            }
            final double _tmpPricePerNight;
            _tmpPricePerNight = _cursor.getDouble(_cursorIndexOfPricePerNight);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _result = new Hotel(_tmpTripId,_tmpHotelName,_tmpLocation,_tmpCheckInDate,_tmpCheckOutDate,_tmpPricePerNight,_tmpImagePath);
            final int _tmpHotelId;
            _tmpHotelId = _cursor.getInt(_cursorIndexOfHotelId);
            _result.setHotelId(_tmpHotelId);
          } else {
            _result = null;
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
