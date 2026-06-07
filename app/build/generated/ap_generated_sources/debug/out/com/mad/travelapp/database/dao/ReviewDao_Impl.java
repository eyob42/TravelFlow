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
import com.mad.travelapp.database.entities.Review;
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
public final class ReviewDao_Impl implements ReviewDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Review> __insertionAdapterOfReview;

  private final EntityDeletionOrUpdateAdapter<Review> __deletionAdapterOfReview;

  private final EntityDeletionOrUpdateAdapter<Review> __updateAdapterOfReview;

  public ReviewDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfReview = new EntityInsertionAdapter<Review>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `reviews` (`reviewId`,`trip_id`,`rating`,`comment`,`review_date`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Review value) {
        stmt.bindLong(1, value.getReviewId());
        stmt.bindLong(2, value.getTripId());
        stmt.bindLong(3, value.getRating());
        if (value.getComment() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getComment());
        }
        if (value.getReviewDate() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getReviewDate());
        }
      }
    };
    this.__deletionAdapterOfReview = new EntityDeletionOrUpdateAdapter<Review>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `reviews` WHERE `reviewId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Review value) {
        stmt.bindLong(1, value.getReviewId());
      }
    };
    this.__updateAdapterOfReview = new EntityDeletionOrUpdateAdapter<Review>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `reviews` SET `reviewId` = ?,`trip_id` = ?,`rating` = ?,`comment` = ?,`review_date` = ? WHERE `reviewId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Review value) {
        stmt.bindLong(1, value.getReviewId());
        stmt.bindLong(2, value.getTripId());
        stmt.bindLong(3, value.getRating());
        if (value.getComment() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getComment());
        }
        if (value.getReviewDate() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getReviewDate());
        }
        stmt.bindLong(6, value.getReviewId());
      }
    };
  }

  @Override
  public void insert(final Review review) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfReview.insert(review);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final Review review) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfReview.handle(review);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Review review) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfReview.handle(review);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<Review>> getReviewsByTrip(final int tripId) {
    final String _sql = "SELECT * FROM reviews WHERE trip_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tripId);
    return __db.getInvalidationTracker().createLiveData(new String[]{"reviews"}, false, new Callable<List<Review>>() {
      @Override
      public List<Review> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfReviewId = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewId");
          final int _cursorIndexOfTripId = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_id");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfComment = CursorUtil.getColumnIndexOrThrow(_cursor, "comment");
          final int _cursorIndexOfReviewDate = CursorUtil.getColumnIndexOrThrow(_cursor, "review_date");
          final List<Review> _result = new ArrayList<Review>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Review _item;
            final int _tmpTripId;
            _tmpTripId = _cursor.getInt(_cursorIndexOfTripId);
            final int _tmpRating;
            _tmpRating = _cursor.getInt(_cursorIndexOfRating);
            final String _tmpComment;
            if (_cursor.isNull(_cursorIndexOfComment)) {
              _tmpComment = null;
            } else {
              _tmpComment = _cursor.getString(_cursorIndexOfComment);
            }
            final String _tmpReviewDate;
            if (_cursor.isNull(_cursorIndexOfReviewDate)) {
              _tmpReviewDate = null;
            } else {
              _tmpReviewDate = _cursor.getString(_cursorIndexOfReviewDate);
            }
            _item = new Review(_tmpTripId,_tmpRating,_tmpComment,_tmpReviewDate);
            final int _tmpReviewId;
            _tmpReviewId = _cursor.getInt(_cursorIndexOfReviewId);
            _item.setReviewId(_tmpReviewId);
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
