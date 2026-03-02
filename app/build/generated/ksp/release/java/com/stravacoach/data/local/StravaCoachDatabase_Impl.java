package com.stravacoach.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.stravacoach.data.local.dao.RunDao;
import com.stravacoach.data.local.dao.RunDao_Impl;
import com.stravacoach.data.local.dao.RunDetailDao;
import com.stravacoach.data.local.dao.RunDetailDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class StravaCoachDatabase_Impl extends StravaCoachDatabase {
  private volatile RunDao _runDao;

  private volatile RunDetailDao _runDetailDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `runs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `startTime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `distance` REAL NOT NULL, `avgPace` REAL NOT NULL, `maxPace` REAL NOT NULL, `avgHeartRate` INTEGER NOT NULL, `maxHeartRate` INTEGER NOT NULL, `elevationGain` REAL NOT NULL, `coachFeedback` TEXT NOT NULL, `fileName` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `run_details` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `runId` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `altitude` REAL NOT NULL, `heartRate` INTEGER NOT NULL, `speed` REAL NOT NULL, FOREIGN KEY(`runId`) REFERENCES `runs`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_run_details_runId` ON `run_details` (`runId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8e768a98e2babf87b1ad61111c59b801')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `runs`");
        db.execSQL("DROP TABLE IF EXISTS `run_details`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsRuns = new HashMap<String, TableInfo.Column>(11);
        _columnsRuns.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRuns.put("startTime", new TableInfo.Column("startTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRuns.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRuns.put("distance", new TableInfo.Column("distance", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRuns.put("avgPace", new TableInfo.Column("avgPace", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRuns.put("maxPace", new TableInfo.Column("maxPace", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRuns.put("avgHeartRate", new TableInfo.Column("avgHeartRate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRuns.put("maxHeartRate", new TableInfo.Column("maxHeartRate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRuns.put("elevationGain", new TableInfo.Column("elevationGain", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRuns.put("coachFeedback", new TableInfo.Column("coachFeedback", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRuns.put("fileName", new TableInfo.Column("fileName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysRuns = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesRuns = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoRuns = new TableInfo("runs", _columnsRuns, _foreignKeysRuns, _indicesRuns);
        final TableInfo _existingRuns = TableInfo.read(db, "runs");
        if (!_infoRuns.equals(_existingRuns)) {
          return new RoomOpenHelper.ValidationResult(false, "runs(com.stravacoach.data.local.entity.RunEntity).\n"
                  + " Expected:\n" + _infoRuns + "\n"
                  + " Found:\n" + _existingRuns);
        }
        final HashMap<String, TableInfo.Column> _columnsRunDetails = new HashMap<String, TableInfo.Column>(8);
        _columnsRunDetails.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRunDetails.put("runId", new TableInfo.Column("runId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRunDetails.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRunDetails.put("latitude", new TableInfo.Column("latitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRunDetails.put("longitude", new TableInfo.Column("longitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRunDetails.put("altitude", new TableInfo.Column("altitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRunDetails.put("heartRate", new TableInfo.Column("heartRate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRunDetails.put("speed", new TableInfo.Column("speed", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysRunDetails = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysRunDetails.add(new TableInfo.ForeignKey("runs", "CASCADE", "NO ACTION", Arrays.asList("runId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesRunDetails = new HashSet<TableInfo.Index>(1);
        _indicesRunDetails.add(new TableInfo.Index("index_run_details_runId", false, Arrays.asList("runId"), Arrays.asList("ASC")));
        final TableInfo _infoRunDetails = new TableInfo("run_details", _columnsRunDetails, _foreignKeysRunDetails, _indicesRunDetails);
        final TableInfo _existingRunDetails = TableInfo.read(db, "run_details");
        if (!_infoRunDetails.equals(_existingRunDetails)) {
          return new RoomOpenHelper.ValidationResult(false, "run_details(com.stravacoach.data.local.entity.RunDetailEntity).\n"
                  + " Expected:\n" + _infoRunDetails + "\n"
                  + " Found:\n" + _existingRunDetails);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "8e768a98e2babf87b1ad61111c59b801", "4d64e62b54eadca2e870bb05f5ffabfb");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "runs","run_details");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `runs`");
      _db.execSQL("DELETE FROM `run_details`");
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
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(RunDao.class, RunDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(RunDetailDao.class, RunDetailDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public RunDao runDao() {
    if (_runDao != null) {
      return _runDao;
    } else {
      synchronized(this) {
        if(_runDao == null) {
          _runDao = new RunDao_Impl(this);
        }
        return _runDao;
      }
    }
  }

  @Override
  public RunDetailDao runDetailDao() {
    if (_runDetailDao != null) {
      return _runDetailDao;
    } else {
      synchronized(this) {
        if(_runDetailDao == null) {
          _runDetailDao = new RunDetailDao_Impl(this);
        }
        return _runDetailDao;
      }
    }
  }
}
