package com.mad.travelapp.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenHelper;
import androidx.room.RoomOpenHelper.Delegate;
import androidx.room.RoomOpenHelper.ValidationResult;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.room.util.TableInfo.Column;
import androidx.room.util.TableInfo.ForeignKey;
import androidx.room.util.TableInfo.Index;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteOpenHelper.Callback;
import androidx.sqlite.db.SupportSQLiteOpenHelper.Configuration;
import com.mad.travelapp.database.dao.ExpenseDao;
import com.mad.travelapp.database.dao.ExpenseDao_Impl;
import com.mad.travelapp.database.dao.HotelDao;
import com.mad.travelapp.database.dao.HotelDao_Impl;
import com.mad.travelapp.database.dao.ItineraryDao;
import com.mad.travelapp.database.dao.ItineraryDao_Impl;
import com.mad.travelapp.database.dao.ReviewDao;
import com.mad.travelapp.database.dao.ReviewDao_Impl;
import com.mad.travelapp.database.dao.TransportDao;
import com.mad.travelapp.database.dao.TransportDao_Impl;
import com.mad.travelapp.database.dao.TripDao;
import com.mad.travelapp.database.dao.TripDao_Impl;
import com.mad.travelapp.database.dao.UserDao;
import com.mad.travelapp.database.dao.UserDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressWarnings({"unchecked", "deprecation"})
public final class TravelDatabase_Impl extends TravelDatabase {
  private volatile UserDao _userDao;

  private volatile TripDao _tripDao;

  private volatile HotelDao _hotelDao;

  private volatile TransportDao _transportDao;

  private volatile ItineraryDao _itineraryDao;

  private volatile ExpenseDao _expenseDao;

  private volatile ReviewDao _reviewDao;

  @Override
  protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(configuration, new RoomOpenHelper.Delegate(3) {
      @Override
      public void createAllTables(SupportSQLiteDatabase _db) {
        _db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`userId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `full_name` TEXT, `email` TEXT, `password` TEXT, `created_at` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `trips` (`tripId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `user_id` INTEGER NOT NULL, `trip_name` TEXT, `destination` TEXT, `start_date` TEXT, `end_date` TEXT, `description` TEXT, `status` TEXT, `image_path` TEXT, FOREIGN KEY(`user_id`) REFERENCES `users`(`userId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        _db.execSQL("CREATE INDEX IF NOT EXISTS `index_trips_user_id` ON `trips` (`user_id`)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `hotels` (`hotelId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `trip_id` INTEGER NOT NULL, `hotel_name` TEXT, `location` TEXT, `check_in_date` TEXT, `check_out_date` TEXT, `price_per_night` REAL NOT NULL, `image_path` TEXT, FOREIGN KEY(`trip_id`) REFERENCES `trips`(`tripId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        _db.execSQL("CREATE INDEX IF NOT EXISTS `index_hotels_trip_id` ON `hotels` (`trip_id`)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `transports` (`transportId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `trip_id` INTEGER NOT NULL, `type` TEXT, `from_location` TEXT, `to_location` TEXT, `departure_time` TEXT, `cost` REAL NOT NULL, FOREIGN KEY(`trip_id`) REFERENCES `trips`(`tripId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        _db.execSQL("CREATE INDEX IF NOT EXISTS `index_transports_trip_id` ON `transports` (`trip_id`)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `itineraries` (`itineraryId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `trip_id` INTEGER NOT NULL, `day_number` INTEGER NOT NULL, `activity_title` TEXT, `activity_time` TEXT, `notes` TEXT, FOREIGN KEY(`trip_id`) REFERENCES `trips`(`tripId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        _db.execSQL("CREATE INDEX IF NOT EXISTS `index_itineraries_trip_id` ON `itineraries` (`trip_id`)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `expenses` (`expenseId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `trip_id` INTEGER NOT NULL, `category` TEXT, `amount` REAL NOT NULL, `description` TEXT, `date` TEXT, FOREIGN KEY(`trip_id`) REFERENCES `trips`(`tripId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        _db.execSQL("CREATE INDEX IF NOT EXISTS `index_expenses_trip_id` ON `expenses` (`trip_id`)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `reviews` (`reviewId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `trip_id` INTEGER NOT NULL, `rating` INTEGER NOT NULL, `comment` TEXT, `review_date` TEXT, FOREIGN KEY(`trip_id`) REFERENCES `trips`(`tripId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        _db.execSQL("CREATE INDEX IF NOT EXISTS `index_reviews_trip_id` ON `reviews` (`trip_id`)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '26c4d3a00cd566d09d152266dd294c87')");
      }

      @Override
      public void dropAllTables(SupportSQLiteDatabase _db) {
        _db.execSQL("DROP TABLE IF EXISTS `users`");
        _db.execSQL("DROP TABLE IF EXISTS `trips`");
        _db.execSQL("DROP TABLE IF EXISTS `hotels`");
        _db.execSQL("DROP TABLE IF EXISTS `transports`");
        _db.execSQL("DROP TABLE IF EXISTS `itineraries`");
        _db.execSQL("DROP TABLE IF EXISTS `expenses`");
        _db.execSQL("DROP TABLE IF EXISTS `reviews`");
        if (mCallbacks != null) {
          for (int _i = 0, _size = mCallbacks.size(); _i < _size; _i++) {
            mCallbacks.get(_i).onDestructiveMigration(_db);
          }
        }
      }

      @Override
      public void onCreate(SupportSQLiteDatabase _db) {
        if (mCallbacks != null) {
          for (int _i = 0, _size = mCallbacks.size(); _i < _size; _i++) {
            mCallbacks.get(_i).onCreate(_db);
          }
        }
      }

      @Override
      public void onOpen(SupportSQLiteDatabase _db) {
        mDatabase = _db;
        _db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(_db);
        if (mCallbacks != null) {
          for (int _i = 0, _size = mCallbacks.size(); _i < _size; _i++) {
            mCallbacks.get(_i).onOpen(_db);
          }
        }
      }

      @Override
      public void onPreMigrate(SupportSQLiteDatabase _db) {
        DBUtil.dropFtsSyncTriggers(_db);
      }

      @Override
      public void onPostMigrate(SupportSQLiteDatabase _db) {
      }

      @Override
      public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db) {
        final HashMap<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(5);
        _columnsUsers.put("userId", new TableInfo.Column("userId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("full_name", new TableInfo.Column("full_name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("email", new TableInfo.Column("email", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("password", new TableInfo.Column("password", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("created_at", new TableInfo.Column("created_at", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
        final TableInfo _existingUsers = TableInfo.read(_db, "users");
        if (! _infoUsers.equals(_existingUsers)) {
          return new RoomOpenHelper.ValidationResult(false, "users(com.mad.travelapp.database.entities.User).\n"
                  + " Expected:\n" + _infoUsers + "\n"
                  + " Found:\n" + _existingUsers);
        }
        final HashMap<String, TableInfo.Column> _columnsTrips = new HashMap<String, TableInfo.Column>(9);
        _columnsTrips.put("tripId", new TableInfo.Column("tripId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrips.put("user_id", new TableInfo.Column("user_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrips.put("trip_name", new TableInfo.Column("trip_name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrips.put("destination", new TableInfo.Column("destination", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrips.put("start_date", new TableInfo.Column("start_date", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrips.put("end_date", new TableInfo.Column("end_date", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrips.put("description", new TableInfo.Column("description", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrips.put("status", new TableInfo.Column("status", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrips.put("image_path", new TableInfo.Column("image_path", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTrips = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysTrips.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION",Arrays.asList("user_id"), Arrays.asList("userId")));
        final HashSet<TableInfo.Index> _indicesTrips = new HashSet<TableInfo.Index>(1);
        _indicesTrips.add(new TableInfo.Index("index_trips_user_id", false, Arrays.asList("user_id"), Arrays.asList("ASC")));
        final TableInfo _infoTrips = new TableInfo("trips", _columnsTrips, _foreignKeysTrips, _indicesTrips);
        final TableInfo _existingTrips = TableInfo.read(_db, "trips");
        if (! _infoTrips.equals(_existingTrips)) {
          return new RoomOpenHelper.ValidationResult(false, "trips(com.mad.travelapp.database.entities.Trip).\n"
                  + " Expected:\n" + _infoTrips + "\n"
                  + " Found:\n" + _existingTrips);
        }
        final HashMap<String, TableInfo.Column> _columnsHotels = new HashMap<String, TableInfo.Column>(8);
        _columnsHotels.put("hotelId", new TableInfo.Column("hotelId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHotels.put("trip_id", new TableInfo.Column("trip_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHotels.put("hotel_name", new TableInfo.Column("hotel_name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHotels.put("location", new TableInfo.Column("location", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHotels.put("check_in_date", new TableInfo.Column("check_in_date", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHotels.put("check_out_date", new TableInfo.Column("check_out_date", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHotels.put("price_per_night", new TableInfo.Column("price_per_night", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHotels.put("image_path", new TableInfo.Column("image_path", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysHotels = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysHotels.add(new TableInfo.ForeignKey("trips", "CASCADE", "NO ACTION",Arrays.asList("trip_id"), Arrays.asList("tripId")));
        final HashSet<TableInfo.Index> _indicesHotels = new HashSet<TableInfo.Index>(1);
        _indicesHotels.add(new TableInfo.Index("index_hotels_trip_id", false, Arrays.asList("trip_id"), Arrays.asList("ASC")));
        final TableInfo _infoHotels = new TableInfo("hotels", _columnsHotels, _foreignKeysHotels, _indicesHotels);
        final TableInfo _existingHotels = TableInfo.read(_db, "hotels");
        if (! _infoHotels.equals(_existingHotels)) {
          return new RoomOpenHelper.ValidationResult(false, "hotels(com.mad.travelapp.database.entities.Hotel).\n"
                  + " Expected:\n" + _infoHotels + "\n"
                  + " Found:\n" + _existingHotels);
        }
        final HashMap<String, TableInfo.Column> _columnsTransports = new HashMap<String, TableInfo.Column>(7);
        _columnsTransports.put("transportId", new TableInfo.Column("transportId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransports.put("trip_id", new TableInfo.Column("trip_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransports.put("type", new TableInfo.Column("type", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransports.put("from_location", new TableInfo.Column("from_location", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransports.put("to_location", new TableInfo.Column("to_location", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransports.put("departure_time", new TableInfo.Column("departure_time", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransports.put("cost", new TableInfo.Column("cost", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTransports = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysTransports.add(new TableInfo.ForeignKey("trips", "CASCADE", "NO ACTION",Arrays.asList("trip_id"), Arrays.asList("tripId")));
        final HashSet<TableInfo.Index> _indicesTransports = new HashSet<TableInfo.Index>(1);
        _indicesTransports.add(new TableInfo.Index("index_transports_trip_id", false, Arrays.asList("trip_id"), Arrays.asList("ASC")));
        final TableInfo _infoTransports = new TableInfo("transports", _columnsTransports, _foreignKeysTransports, _indicesTransports);
        final TableInfo _existingTransports = TableInfo.read(_db, "transports");
        if (! _infoTransports.equals(_existingTransports)) {
          return new RoomOpenHelper.ValidationResult(false, "transports(com.mad.travelapp.database.entities.Transport).\n"
                  + " Expected:\n" + _infoTransports + "\n"
                  + " Found:\n" + _existingTransports);
        }
        final HashMap<String, TableInfo.Column> _columnsItineraries = new HashMap<String, TableInfo.Column>(6);
        _columnsItineraries.put("itineraryId", new TableInfo.Column("itineraryId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsItineraries.put("trip_id", new TableInfo.Column("trip_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsItineraries.put("day_number", new TableInfo.Column("day_number", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsItineraries.put("activity_title", new TableInfo.Column("activity_title", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsItineraries.put("activity_time", new TableInfo.Column("activity_time", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsItineraries.put("notes", new TableInfo.Column("notes", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysItineraries = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysItineraries.add(new TableInfo.ForeignKey("trips", "CASCADE", "NO ACTION",Arrays.asList("trip_id"), Arrays.asList("tripId")));
        final HashSet<TableInfo.Index> _indicesItineraries = new HashSet<TableInfo.Index>(1);
        _indicesItineraries.add(new TableInfo.Index("index_itineraries_trip_id", false, Arrays.asList("trip_id"), Arrays.asList("ASC")));
        final TableInfo _infoItineraries = new TableInfo("itineraries", _columnsItineraries, _foreignKeysItineraries, _indicesItineraries);
        final TableInfo _existingItineraries = TableInfo.read(_db, "itineraries");
        if (! _infoItineraries.equals(_existingItineraries)) {
          return new RoomOpenHelper.ValidationResult(false, "itineraries(com.mad.travelapp.database.entities.Itinerary).\n"
                  + " Expected:\n" + _infoItineraries + "\n"
                  + " Found:\n" + _existingItineraries);
        }
        final HashMap<String, TableInfo.Column> _columnsExpenses = new HashMap<String, TableInfo.Column>(6);
        _columnsExpenses.put("expenseId", new TableInfo.Column("expenseId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExpenses.put("trip_id", new TableInfo.Column("trip_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExpenses.put("category", new TableInfo.Column("category", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExpenses.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExpenses.put("description", new TableInfo.Column("description", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExpenses.put("date", new TableInfo.Column("date", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysExpenses = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysExpenses.add(new TableInfo.ForeignKey("trips", "CASCADE", "NO ACTION",Arrays.asList("trip_id"), Arrays.asList("tripId")));
        final HashSet<TableInfo.Index> _indicesExpenses = new HashSet<TableInfo.Index>(1);
        _indicesExpenses.add(new TableInfo.Index("index_expenses_trip_id", false, Arrays.asList("trip_id"), Arrays.asList("ASC")));
        final TableInfo _infoExpenses = new TableInfo("expenses", _columnsExpenses, _foreignKeysExpenses, _indicesExpenses);
        final TableInfo _existingExpenses = TableInfo.read(_db, "expenses");
        if (! _infoExpenses.equals(_existingExpenses)) {
          return new RoomOpenHelper.ValidationResult(false, "expenses(com.mad.travelapp.database.entities.Expense).\n"
                  + " Expected:\n" + _infoExpenses + "\n"
                  + " Found:\n" + _existingExpenses);
        }
        final HashMap<String, TableInfo.Column> _columnsReviews = new HashMap<String, TableInfo.Column>(5);
        _columnsReviews.put("reviewId", new TableInfo.Column("reviewId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReviews.put("trip_id", new TableInfo.Column("trip_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReviews.put("rating", new TableInfo.Column("rating", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReviews.put("comment", new TableInfo.Column("comment", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReviews.put("review_date", new TableInfo.Column("review_date", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysReviews = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysReviews.add(new TableInfo.ForeignKey("trips", "CASCADE", "NO ACTION",Arrays.asList("trip_id"), Arrays.asList("tripId")));
        final HashSet<TableInfo.Index> _indicesReviews = new HashSet<TableInfo.Index>(1);
        _indicesReviews.add(new TableInfo.Index("index_reviews_trip_id", false, Arrays.asList("trip_id"), Arrays.asList("ASC")));
        final TableInfo _infoReviews = new TableInfo("reviews", _columnsReviews, _foreignKeysReviews, _indicesReviews);
        final TableInfo _existingReviews = TableInfo.read(_db, "reviews");
        if (! _infoReviews.equals(_existingReviews)) {
          return new RoomOpenHelper.ValidationResult(false, "reviews(com.mad.travelapp.database.entities.Review).\n"
                  + " Expected:\n" + _infoReviews + "\n"
                  + " Found:\n" + _existingReviews);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "26c4d3a00cd566d09d152266dd294c87", "11ed567ce995fc41209c1276a5d8986d");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(configuration.context)
        .name(configuration.name)
        .callback(_openCallback)
        .build();
    final SupportSQLiteOpenHelper _helper = configuration.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "users","trips","hotels","transports","itineraries","expenses","reviews");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `users`");
      _db.execSQL("DELETE FROM `trips`");
      _db.execSQL("DELETE FROM `hotels`");
      _db.execSQL("DELETE FROM `transports`");
      _db.execSQL("DELETE FROM `itineraries`");
      _db.execSQL("DELETE FROM `expenses`");
      _db.execSQL("DELETE FROM `reviews`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(TripDao.class, TripDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(HotelDao.class, HotelDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(TransportDao.class, TransportDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ItineraryDao.class, ItineraryDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ExpenseDao.class, ExpenseDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ReviewDao.class, ReviewDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  public List<Migration> getAutoMigrations(
      @NonNull Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecsMap) {
    return Arrays.asList();
  }

  @Override
  public UserDao userDao() {
    if (_userDao != null) {
      return _userDao;
    } else {
      synchronized(this) {
        if(_userDao == null) {
          _userDao = new UserDao_Impl(this);
        }
        return _userDao;
      }
    }
  }

  @Override
  public TripDao tripDao() {
    if (_tripDao != null) {
      return _tripDao;
    } else {
      synchronized(this) {
        if(_tripDao == null) {
          _tripDao = new TripDao_Impl(this);
        }
        return _tripDao;
      }
    }
  }

  @Override
  public HotelDao hotelDao() {
    if (_hotelDao != null) {
      return _hotelDao;
    } else {
      synchronized(this) {
        if(_hotelDao == null) {
          _hotelDao = new HotelDao_Impl(this);
        }
        return _hotelDao;
      }
    }
  }

  @Override
  public TransportDao transportDao() {
    if (_transportDao != null) {
      return _transportDao;
    } else {
      synchronized(this) {
        if(_transportDao == null) {
          _transportDao = new TransportDao_Impl(this);
        }
        return _transportDao;
      }
    }
  }

  @Override
  public ItineraryDao itineraryDao() {
    if (_itineraryDao != null) {
      return _itineraryDao;
    } else {
      synchronized(this) {
        if(_itineraryDao == null) {
          _itineraryDao = new ItineraryDao_Impl(this);
        }
        return _itineraryDao;
      }
    }
  }

  @Override
  public ExpenseDao expenseDao() {
    if (_expenseDao != null) {
      return _expenseDao;
    } else {
      synchronized(this) {
        if(_expenseDao == null) {
          _expenseDao = new ExpenseDao_Impl(this);
        }
        return _expenseDao;
      }
    }
  }

  @Override
  public ReviewDao reviewDao() {
    if (_reviewDao != null) {
      return _reviewDao;
    } else {
      synchronized(this) {
        if(_reviewDao == null) {
          _reviewDao = new ReviewDao_Impl(this);
        }
        return _reviewDao;
      }
    }
  }
}
