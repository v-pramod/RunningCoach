package com.stravacoach.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.stravacoach.data.local.entity.RunEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class RunDao_Impl implements RunDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<RunEntity> __insertionAdapterOfRunEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteRun;

  public RunDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfRunEntity = new EntityInsertionAdapter<RunEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `runs` (`id`,`startTime`,`duration`,`distance`,`avgPace`,`maxPace`,`avgHeartRate`,`maxHeartRate`,`elevationGain`,`coachFeedback`,`fileName`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RunEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getStartTime());
        statement.bindLong(3, entity.getDuration());
        statement.bindDouble(4, entity.getDistance());
        statement.bindDouble(5, entity.getAvgPace());
        statement.bindDouble(6, entity.getMaxPace());
        statement.bindLong(7, entity.getAvgHeartRate());
        statement.bindLong(8, entity.getMaxHeartRate());
        statement.bindDouble(9, entity.getElevationGain());
        statement.bindString(10, entity.getCoachFeedback());
        statement.bindString(11, entity.getFileName());
      }
    };
    this.__preparedStmtOfDeleteRun = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM runs WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertRun(final RunEntity run, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfRunEntity.insertAndReturnId(run);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteRun(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteRun.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteRun.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<RunEntity>> getAllRuns() {
    final String _sql = "SELECT * FROM runs ORDER BY startTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"runs"}, new Callable<List<RunEntity>>() {
      @Override
      @NonNull
      public List<RunEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfDistance = CursorUtil.getColumnIndexOrThrow(_cursor, "distance");
          final int _cursorIndexOfAvgPace = CursorUtil.getColumnIndexOrThrow(_cursor, "avgPace");
          final int _cursorIndexOfMaxPace = CursorUtil.getColumnIndexOrThrow(_cursor, "maxPace");
          final int _cursorIndexOfAvgHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "avgHeartRate");
          final int _cursorIndexOfMaxHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "maxHeartRate");
          final int _cursorIndexOfElevationGain = CursorUtil.getColumnIndexOrThrow(_cursor, "elevationGain");
          final int _cursorIndexOfCoachFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "coachFeedback");
          final int _cursorIndexOfFileName = CursorUtil.getColumnIndexOrThrow(_cursor, "fileName");
          final List<RunEntity> _result = new ArrayList<RunEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RunEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final long _tmpDuration;
            _tmpDuration = _cursor.getLong(_cursorIndexOfDuration);
            final double _tmpDistance;
            _tmpDistance = _cursor.getDouble(_cursorIndexOfDistance);
            final double _tmpAvgPace;
            _tmpAvgPace = _cursor.getDouble(_cursorIndexOfAvgPace);
            final double _tmpMaxPace;
            _tmpMaxPace = _cursor.getDouble(_cursorIndexOfMaxPace);
            final int _tmpAvgHeartRate;
            _tmpAvgHeartRate = _cursor.getInt(_cursorIndexOfAvgHeartRate);
            final int _tmpMaxHeartRate;
            _tmpMaxHeartRate = _cursor.getInt(_cursorIndexOfMaxHeartRate);
            final double _tmpElevationGain;
            _tmpElevationGain = _cursor.getDouble(_cursorIndexOfElevationGain);
            final String _tmpCoachFeedback;
            _tmpCoachFeedback = _cursor.getString(_cursorIndexOfCoachFeedback);
            final String _tmpFileName;
            _tmpFileName = _cursor.getString(_cursorIndexOfFileName);
            _item = new RunEntity(_tmpId,_tmpStartTime,_tmpDuration,_tmpDistance,_tmpAvgPace,_tmpMaxPace,_tmpAvgHeartRate,_tmpMaxHeartRate,_tmpElevationGain,_tmpCoachFeedback,_tmpFileName);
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
  public Object getRunById(final long id, final Continuation<? super RunEntity> $completion) {
    final String _sql = "SELECT * FROM runs WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<RunEntity>() {
      @Override
      @Nullable
      public RunEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfDistance = CursorUtil.getColumnIndexOrThrow(_cursor, "distance");
          final int _cursorIndexOfAvgPace = CursorUtil.getColumnIndexOrThrow(_cursor, "avgPace");
          final int _cursorIndexOfMaxPace = CursorUtil.getColumnIndexOrThrow(_cursor, "maxPace");
          final int _cursorIndexOfAvgHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "avgHeartRate");
          final int _cursorIndexOfMaxHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "maxHeartRate");
          final int _cursorIndexOfElevationGain = CursorUtil.getColumnIndexOrThrow(_cursor, "elevationGain");
          final int _cursorIndexOfCoachFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "coachFeedback");
          final int _cursorIndexOfFileName = CursorUtil.getColumnIndexOrThrow(_cursor, "fileName");
          final RunEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final long _tmpDuration;
            _tmpDuration = _cursor.getLong(_cursorIndexOfDuration);
            final double _tmpDistance;
            _tmpDistance = _cursor.getDouble(_cursorIndexOfDistance);
            final double _tmpAvgPace;
            _tmpAvgPace = _cursor.getDouble(_cursorIndexOfAvgPace);
            final double _tmpMaxPace;
            _tmpMaxPace = _cursor.getDouble(_cursorIndexOfMaxPace);
            final int _tmpAvgHeartRate;
            _tmpAvgHeartRate = _cursor.getInt(_cursorIndexOfAvgHeartRate);
            final int _tmpMaxHeartRate;
            _tmpMaxHeartRate = _cursor.getInt(_cursorIndexOfMaxHeartRate);
            final double _tmpElevationGain;
            _tmpElevationGain = _cursor.getDouble(_cursorIndexOfElevationGain);
            final String _tmpCoachFeedback;
            _tmpCoachFeedback = _cursor.getString(_cursorIndexOfCoachFeedback);
            final String _tmpFileName;
            _tmpFileName = _cursor.getString(_cursorIndexOfFileName);
            _result = new RunEntity(_tmpId,_tmpStartTime,_tmpDuration,_tmpDistance,_tmpAvgPace,_tmpMaxPace,_tmpAvgHeartRate,_tmpMaxHeartRate,_tmpElevationGain,_tmpCoachFeedback,_tmpFileName);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<RunEntity>> getRecentRuns(final int limit) {
    final String _sql = "SELECT * FROM runs ORDER BY startTime DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"runs"}, new Callable<List<RunEntity>>() {
      @Override
      @NonNull
      public List<RunEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfDistance = CursorUtil.getColumnIndexOrThrow(_cursor, "distance");
          final int _cursorIndexOfAvgPace = CursorUtil.getColumnIndexOrThrow(_cursor, "avgPace");
          final int _cursorIndexOfMaxPace = CursorUtil.getColumnIndexOrThrow(_cursor, "maxPace");
          final int _cursorIndexOfAvgHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "avgHeartRate");
          final int _cursorIndexOfMaxHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "maxHeartRate");
          final int _cursorIndexOfElevationGain = CursorUtil.getColumnIndexOrThrow(_cursor, "elevationGain");
          final int _cursorIndexOfCoachFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "coachFeedback");
          final int _cursorIndexOfFileName = CursorUtil.getColumnIndexOrThrow(_cursor, "fileName");
          final List<RunEntity> _result = new ArrayList<RunEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RunEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final long _tmpDuration;
            _tmpDuration = _cursor.getLong(_cursorIndexOfDuration);
            final double _tmpDistance;
            _tmpDistance = _cursor.getDouble(_cursorIndexOfDistance);
            final double _tmpAvgPace;
            _tmpAvgPace = _cursor.getDouble(_cursorIndexOfAvgPace);
            final double _tmpMaxPace;
            _tmpMaxPace = _cursor.getDouble(_cursorIndexOfMaxPace);
            final int _tmpAvgHeartRate;
            _tmpAvgHeartRate = _cursor.getInt(_cursorIndexOfAvgHeartRate);
            final int _tmpMaxHeartRate;
            _tmpMaxHeartRate = _cursor.getInt(_cursorIndexOfMaxHeartRate);
            final double _tmpElevationGain;
            _tmpElevationGain = _cursor.getDouble(_cursorIndexOfElevationGain);
            final String _tmpCoachFeedback;
            _tmpCoachFeedback = _cursor.getString(_cursorIndexOfCoachFeedback);
            final String _tmpFileName;
            _tmpFileName = _cursor.getString(_cursorIndexOfFileName);
            _item = new RunEntity(_tmpId,_tmpStartTime,_tmpDuration,_tmpDistance,_tmpAvgPace,_tmpMaxPace,_tmpAvgHeartRate,_tmpMaxHeartRate,_tmpElevationGain,_tmpCoachFeedback,_tmpFileName);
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
  public Object getRunCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM runs";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
