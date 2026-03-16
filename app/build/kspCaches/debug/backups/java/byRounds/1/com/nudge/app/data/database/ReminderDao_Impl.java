package com.nudge.app.data.database;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.EntityUpsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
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
public final class ReminderDao_Impl implements ReminderDao {
  private final RoomDatabase __db;

  private final SharedSQLiteStatement __preparedStmtOfUpdateStatus;

  private final SharedSQLiteStatement __preparedStmtOfSnooze;

  private final SharedSQLiteStatement __preparedStmtOfUpdateStreak;

  private final SharedSQLiteStatement __preparedStmtOfUpdateEscalationCount;

  private final SharedSQLiteStatement __preparedStmtOfDelete;

  private final EntityUpsertionAdapter<ReminderEntity> __upsertionAdapterOfReminderEntity;

  public ReminderDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__preparedStmtOfUpdateStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE reminders SET status = ?, completedAt = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfSnooze = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE reminders SET snoozeCount = ?, snoozedUntil = ?, status = 'SNOOZED', triggerTime = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateStreak = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE reminders SET streakCount = ?, bestStreak = ?, lastCompletedDate = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateEscalationCount = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE reminders SET escalationCount = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM reminders WHERE id = ?";
        return _query;
      }
    };
    this.__upsertionAdapterOfReminderEntity = new EntityUpsertionAdapter<ReminderEntity>(new EntityInsertionAdapter<ReminderEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `reminders` (`id`,`title`,`description`,`emoji`,`triggerTime`,`repeatRule`,`customRepeatDays`,`type`,`priority`,`challenge`,`triggerCondition`,`customPhrase`,`locationName`,`locationLat`,`locationLng`,`locationRadius`,`batteryThreshold`,`stepTarget`,`fuzzyWindowStartHour`,`fuzzyWindowEndHour`,`escalationIntervalMinutes`,`escalationCount`,`maxEscalations`,`pomodoroWorkMinutes`,`pomodoroBreakMinutes`,`pomodoroCycles`,`streakCount`,`bestStreak`,`lastCompletedDate`,`snoozeCount`,`snoozedUntil`,`volume`,`ttsMessage`,`bypassFocusMode`,`status`,`createdAt`,`completedAt`,`tags`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ReminderEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getDescription());
        statement.bindString(4, entity.getEmoji());
        statement.bindString(5, entity.getTriggerTime());
        statement.bindString(6, entity.getRepeatRule());
        statement.bindString(7, entity.getCustomRepeatDays());
        statement.bindString(8, entity.getType());
        statement.bindString(9, entity.getPriority());
        statement.bindString(10, entity.getChallenge());
        statement.bindString(11, entity.getTriggerCondition());
        statement.bindString(12, entity.getCustomPhrase());
        statement.bindString(13, entity.getLocationName());
        statement.bindDouble(14, entity.getLocationLat());
        statement.bindDouble(15, entity.getLocationLng());
        statement.bindDouble(16, entity.getLocationRadius());
        statement.bindLong(17, entity.getBatteryThreshold());
        statement.bindLong(18, entity.getStepTarget());
        statement.bindLong(19, entity.getFuzzyWindowStartHour());
        statement.bindLong(20, entity.getFuzzyWindowEndHour());
        statement.bindLong(21, entity.getEscalationIntervalMinutes());
        statement.bindLong(22, entity.getEscalationCount());
        statement.bindLong(23, entity.getMaxEscalations());
        statement.bindLong(24, entity.getPomodoroWorkMinutes());
        statement.bindLong(25, entity.getPomodoroBreakMinutes());
        statement.bindLong(26, entity.getPomodoroCycles());
        statement.bindLong(27, entity.getStreakCount());
        statement.bindLong(28, entity.getBestStreak());
        if (entity.getLastCompletedDate() == null) {
          statement.bindNull(29);
        } else {
          statement.bindString(29, entity.getLastCompletedDate());
        }
        statement.bindLong(30, entity.getSnoozeCount());
        if (entity.getSnoozedUntil() == null) {
          statement.bindNull(31);
        } else {
          statement.bindString(31, entity.getSnoozedUntil());
        }
        statement.bindDouble(32, entity.getVolume());
        statement.bindString(33, entity.getTtsMessage());
        statement.bindLong(34, entity.getBypassFocusMode());
        statement.bindString(35, entity.getStatus());
        statement.bindString(36, entity.getCreatedAt());
        if (entity.getCompletedAt() == null) {
          statement.bindNull(37);
        } else {
          statement.bindString(37, entity.getCompletedAt());
        }
        statement.bindString(38, entity.getTags());
      }
    }, new EntityDeletionOrUpdateAdapter<ReminderEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `reminders` SET `id` = ?,`title` = ?,`description` = ?,`emoji` = ?,`triggerTime` = ?,`repeatRule` = ?,`customRepeatDays` = ?,`type` = ?,`priority` = ?,`challenge` = ?,`triggerCondition` = ?,`customPhrase` = ?,`locationName` = ?,`locationLat` = ?,`locationLng` = ?,`locationRadius` = ?,`batteryThreshold` = ?,`stepTarget` = ?,`fuzzyWindowStartHour` = ?,`fuzzyWindowEndHour` = ?,`escalationIntervalMinutes` = ?,`escalationCount` = ?,`maxEscalations` = ?,`pomodoroWorkMinutes` = ?,`pomodoroBreakMinutes` = ?,`pomodoroCycles` = ?,`streakCount` = ?,`bestStreak` = ?,`lastCompletedDate` = ?,`snoozeCount` = ?,`snoozedUntil` = ?,`volume` = ?,`ttsMessage` = ?,`bypassFocusMode` = ?,`status` = ?,`createdAt` = ?,`completedAt` = ?,`tags` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ReminderEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getDescription());
        statement.bindString(4, entity.getEmoji());
        statement.bindString(5, entity.getTriggerTime());
        statement.bindString(6, entity.getRepeatRule());
        statement.bindString(7, entity.getCustomRepeatDays());
        statement.bindString(8, entity.getType());
        statement.bindString(9, entity.getPriority());
        statement.bindString(10, entity.getChallenge());
        statement.bindString(11, entity.getTriggerCondition());
        statement.bindString(12, entity.getCustomPhrase());
        statement.bindString(13, entity.getLocationName());
        statement.bindDouble(14, entity.getLocationLat());
        statement.bindDouble(15, entity.getLocationLng());
        statement.bindDouble(16, entity.getLocationRadius());
        statement.bindLong(17, entity.getBatteryThreshold());
        statement.bindLong(18, entity.getStepTarget());
        statement.bindLong(19, entity.getFuzzyWindowStartHour());
        statement.bindLong(20, entity.getFuzzyWindowEndHour());
        statement.bindLong(21, entity.getEscalationIntervalMinutes());
        statement.bindLong(22, entity.getEscalationCount());
        statement.bindLong(23, entity.getMaxEscalations());
        statement.bindLong(24, entity.getPomodoroWorkMinutes());
        statement.bindLong(25, entity.getPomodoroBreakMinutes());
        statement.bindLong(26, entity.getPomodoroCycles());
        statement.bindLong(27, entity.getStreakCount());
        statement.bindLong(28, entity.getBestStreak());
        if (entity.getLastCompletedDate() == null) {
          statement.bindNull(29);
        } else {
          statement.bindString(29, entity.getLastCompletedDate());
        }
        statement.bindLong(30, entity.getSnoozeCount());
        if (entity.getSnoozedUntil() == null) {
          statement.bindNull(31);
        } else {
          statement.bindString(31, entity.getSnoozedUntil());
        }
        statement.bindDouble(32, entity.getVolume());
        statement.bindString(33, entity.getTtsMessage());
        statement.bindLong(34, entity.getBypassFocusMode());
        statement.bindString(35, entity.getStatus());
        statement.bindString(36, entity.getCreatedAt());
        if (entity.getCompletedAt() == null) {
          statement.bindNull(37);
        } else {
          statement.bindString(37, entity.getCompletedAt());
        }
        statement.bindString(38, entity.getTags());
        statement.bindLong(39, entity.getId());
      }
    });
  }

  @Override
  public Object updateStatus(final long id, final String status, final String completedAt,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateStatus.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, status);
        _argIndex = 2;
        if (completedAt == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, completedAt);
        }
        _argIndex = 3;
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
          __preparedStmtOfUpdateStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object snooze(final long id, final int count, final String until, final String newTrigger,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSnooze.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, count);
        _argIndex = 2;
        _stmt.bindString(_argIndex, until);
        _argIndex = 3;
        _stmt.bindString(_argIndex, newTrigger);
        _argIndex = 4;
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
          __preparedStmtOfSnooze.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateStreak(final long id, final int streak, final int best, final String date,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateStreak.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, streak);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, best);
        _argIndex = 3;
        _stmt.bindString(_argIndex, date);
        _argIndex = 4;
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
          __preparedStmtOfUpdateStreak.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateEscalationCount(final long id, final int count,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateEscalationCount.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, count);
        _argIndex = 2;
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
          __preparedStmtOfUpdateEscalationCount.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDelete.acquire();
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
          __preparedStmtOfDelete.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object upsert(final ReminderEntity reminder,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __upsertionAdapterOfReminderEntity.upsertAndReturnId(reminder);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ReminderEntity>> observeActive() {
    final String _sql = "SELECT * FROM reminders WHERE status NOT IN ('DONE', 'ARCHIVED') ORDER BY triggerTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"reminders"}, new Callable<List<ReminderEntity>>() {
      @Override
      @NonNull
      public List<ReminderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
          final int _cursorIndexOfTriggerTime = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerTime");
          final int _cursorIndexOfRepeatRule = CursorUtil.getColumnIndexOrThrow(_cursor, "repeatRule");
          final int _cursorIndexOfCustomRepeatDays = CursorUtil.getColumnIndexOrThrow(_cursor, "customRepeatDays");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfChallenge = CursorUtil.getColumnIndexOrThrow(_cursor, "challenge");
          final int _cursorIndexOfTriggerCondition = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerCondition");
          final int _cursorIndexOfCustomPhrase = CursorUtil.getColumnIndexOrThrow(_cursor, "customPhrase");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "locationName");
          final int _cursorIndexOfLocationLat = CursorUtil.getColumnIndexOrThrow(_cursor, "locationLat");
          final int _cursorIndexOfLocationLng = CursorUtil.getColumnIndexOrThrow(_cursor, "locationLng");
          final int _cursorIndexOfLocationRadius = CursorUtil.getColumnIndexOrThrow(_cursor, "locationRadius");
          final int _cursorIndexOfBatteryThreshold = CursorUtil.getColumnIndexOrThrow(_cursor, "batteryThreshold");
          final int _cursorIndexOfStepTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "stepTarget");
          final int _cursorIndexOfFuzzyWindowStartHour = CursorUtil.getColumnIndexOrThrow(_cursor, "fuzzyWindowStartHour");
          final int _cursorIndexOfFuzzyWindowEndHour = CursorUtil.getColumnIndexOrThrow(_cursor, "fuzzyWindowEndHour");
          final int _cursorIndexOfEscalationIntervalMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "escalationIntervalMinutes");
          final int _cursorIndexOfEscalationCount = CursorUtil.getColumnIndexOrThrow(_cursor, "escalationCount");
          final int _cursorIndexOfMaxEscalations = CursorUtil.getColumnIndexOrThrow(_cursor, "maxEscalations");
          final int _cursorIndexOfPomodoroWorkMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroWorkMinutes");
          final int _cursorIndexOfPomodoroBreakMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroBreakMinutes");
          final int _cursorIndexOfPomodoroCycles = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroCycles");
          final int _cursorIndexOfStreakCount = CursorUtil.getColumnIndexOrThrow(_cursor, "streakCount");
          final int _cursorIndexOfBestStreak = CursorUtil.getColumnIndexOrThrow(_cursor, "bestStreak");
          final int _cursorIndexOfLastCompletedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastCompletedDate");
          final int _cursorIndexOfSnoozeCount = CursorUtil.getColumnIndexOrThrow(_cursor, "snoozeCount");
          final int _cursorIndexOfSnoozedUntil = CursorUtil.getColumnIndexOrThrow(_cursor, "snoozedUntil");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfTtsMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "ttsMessage");
          final int _cursorIndexOfBypassFocusMode = CursorUtil.getColumnIndexOrThrow(_cursor, "bypassFocusMode");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfTags = CursorUtil.getColumnIndexOrThrow(_cursor, "tags");
          final List<ReminderEntity> _result = new ArrayList<ReminderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReminderEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpEmoji;
            _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
            final String _tmpTriggerTime;
            _tmpTriggerTime = _cursor.getString(_cursorIndexOfTriggerTime);
            final String _tmpRepeatRule;
            _tmpRepeatRule = _cursor.getString(_cursorIndexOfRepeatRule);
            final String _tmpCustomRepeatDays;
            _tmpCustomRepeatDays = _cursor.getString(_cursorIndexOfCustomRepeatDays);
            final String _tmpType;
            _tmpType = _cursor.getString(_cursorIndexOfType);
            final String _tmpPriority;
            _tmpPriority = _cursor.getString(_cursorIndexOfPriority);
            final String _tmpChallenge;
            _tmpChallenge = _cursor.getString(_cursorIndexOfChallenge);
            final String _tmpTriggerCondition;
            _tmpTriggerCondition = _cursor.getString(_cursorIndexOfTriggerCondition);
            final String _tmpCustomPhrase;
            _tmpCustomPhrase = _cursor.getString(_cursorIndexOfCustomPhrase);
            final String _tmpLocationName;
            _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            final double _tmpLocationLat;
            _tmpLocationLat = _cursor.getDouble(_cursorIndexOfLocationLat);
            final double _tmpLocationLng;
            _tmpLocationLng = _cursor.getDouble(_cursorIndexOfLocationLng);
            final float _tmpLocationRadius;
            _tmpLocationRadius = _cursor.getFloat(_cursorIndexOfLocationRadius);
            final int _tmpBatteryThreshold;
            _tmpBatteryThreshold = _cursor.getInt(_cursorIndexOfBatteryThreshold);
            final int _tmpStepTarget;
            _tmpStepTarget = _cursor.getInt(_cursorIndexOfStepTarget);
            final int _tmpFuzzyWindowStartHour;
            _tmpFuzzyWindowStartHour = _cursor.getInt(_cursorIndexOfFuzzyWindowStartHour);
            final int _tmpFuzzyWindowEndHour;
            _tmpFuzzyWindowEndHour = _cursor.getInt(_cursorIndexOfFuzzyWindowEndHour);
            final int _tmpEscalationIntervalMinutes;
            _tmpEscalationIntervalMinutes = _cursor.getInt(_cursorIndexOfEscalationIntervalMinutes);
            final int _tmpEscalationCount;
            _tmpEscalationCount = _cursor.getInt(_cursorIndexOfEscalationCount);
            final int _tmpMaxEscalations;
            _tmpMaxEscalations = _cursor.getInt(_cursorIndexOfMaxEscalations);
            final int _tmpPomodoroWorkMinutes;
            _tmpPomodoroWorkMinutes = _cursor.getInt(_cursorIndexOfPomodoroWorkMinutes);
            final int _tmpPomodoroBreakMinutes;
            _tmpPomodoroBreakMinutes = _cursor.getInt(_cursorIndexOfPomodoroBreakMinutes);
            final int _tmpPomodoroCycles;
            _tmpPomodoroCycles = _cursor.getInt(_cursorIndexOfPomodoroCycles);
            final int _tmpStreakCount;
            _tmpStreakCount = _cursor.getInt(_cursorIndexOfStreakCount);
            final int _tmpBestStreak;
            _tmpBestStreak = _cursor.getInt(_cursorIndexOfBestStreak);
            final String _tmpLastCompletedDate;
            if (_cursor.isNull(_cursorIndexOfLastCompletedDate)) {
              _tmpLastCompletedDate = null;
            } else {
              _tmpLastCompletedDate = _cursor.getString(_cursorIndexOfLastCompletedDate);
            }
            final int _tmpSnoozeCount;
            _tmpSnoozeCount = _cursor.getInt(_cursorIndexOfSnoozeCount);
            final String _tmpSnoozedUntil;
            if (_cursor.isNull(_cursorIndexOfSnoozedUntil)) {
              _tmpSnoozedUntil = null;
            } else {
              _tmpSnoozedUntil = _cursor.getString(_cursorIndexOfSnoozedUntil);
            }
            final float _tmpVolume;
            _tmpVolume = _cursor.getFloat(_cursorIndexOfVolume);
            final String _tmpTtsMessage;
            _tmpTtsMessage = _cursor.getString(_cursorIndexOfTtsMessage);
            final int _tmpBypassFocusMode;
            _tmpBypassFocusMode = _cursor.getInt(_cursorIndexOfBypassFocusMode);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getString(_cursorIndexOfCreatedAt);
            final String _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getString(_cursorIndexOfCompletedAt);
            }
            final String _tmpTags;
            _tmpTags = _cursor.getString(_cursorIndexOfTags);
            _item = new ReminderEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpEmoji,_tmpTriggerTime,_tmpRepeatRule,_tmpCustomRepeatDays,_tmpType,_tmpPriority,_tmpChallenge,_tmpTriggerCondition,_tmpCustomPhrase,_tmpLocationName,_tmpLocationLat,_tmpLocationLng,_tmpLocationRadius,_tmpBatteryThreshold,_tmpStepTarget,_tmpFuzzyWindowStartHour,_tmpFuzzyWindowEndHour,_tmpEscalationIntervalMinutes,_tmpEscalationCount,_tmpMaxEscalations,_tmpPomodoroWorkMinutes,_tmpPomodoroBreakMinutes,_tmpPomodoroCycles,_tmpStreakCount,_tmpBestStreak,_tmpLastCompletedDate,_tmpSnoozeCount,_tmpSnoozedUntil,_tmpVolume,_tmpTtsMessage,_tmpBypassFocusMode,_tmpStatus,_tmpCreatedAt,_tmpCompletedAt,_tmpTags);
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
  public Flow<List<ReminderEntity>> observeCompleted() {
    final String _sql = "SELECT * FROM reminders WHERE status = 'DONE' ORDER BY completedAt DESC LIMIT 100";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"reminders"}, new Callable<List<ReminderEntity>>() {
      @Override
      @NonNull
      public List<ReminderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
          final int _cursorIndexOfTriggerTime = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerTime");
          final int _cursorIndexOfRepeatRule = CursorUtil.getColumnIndexOrThrow(_cursor, "repeatRule");
          final int _cursorIndexOfCustomRepeatDays = CursorUtil.getColumnIndexOrThrow(_cursor, "customRepeatDays");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfChallenge = CursorUtil.getColumnIndexOrThrow(_cursor, "challenge");
          final int _cursorIndexOfTriggerCondition = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerCondition");
          final int _cursorIndexOfCustomPhrase = CursorUtil.getColumnIndexOrThrow(_cursor, "customPhrase");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "locationName");
          final int _cursorIndexOfLocationLat = CursorUtil.getColumnIndexOrThrow(_cursor, "locationLat");
          final int _cursorIndexOfLocationLng = CursorUtil.getColumnIndexOrThrow(_cursor, "locationLng");
          final int _cursorIndexOfLocationRadius = CursorUtil.getColumnIndexOrThrow(_cursor, "locationRadius");
          final int _cursorIndexOfBatteryThreshold = CursorUtil.getColumnIndexOrThrow(_cursor, "batteryThreshold");
          final int _cursorIndexOfStepTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "stepTarget");
          final int _cursorIndexOfFuzzyWindowStartHour = CursorUtil.getColumnIndexOrThrow(_cursor, "fuzzyWindowStartHour");
          final int _cursorIndexOfFuzzyWindowEndHour = CursorUtil.getColumnIndexOrThrow(_cursor, "fuzzyWindowEndHour");
          final int _cursorIndexOfEscalationIntervalMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "escalationIntervalMinutes");
          final int _cursorIndexOfEscalationCount = CursorUtil.getColumnIndexOrThrow(_cursor, "escalationCount");
          final int _cursorIndexOfMaxEscalations = CursorUtil.getColumnIndexOrThrow(_cursor, "maxEscalations");
          final int _cursorIndexOfPomodoroWorkMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroWorkMinutes");
          final int _cursorIndexOfPomodoroBreakMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroBreakMinutes");
          final int _cursorIndexOfPomodoroCycles = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroCycles");
          final int _cursorIndexOfStreakCount = CursorUtil.getColumnIndexOrThrow(_cursor, "streakCount");
          final int _cursorIndexOfBestStreak = CursorUtil.getColumnIndexOrThrow(_cursor, "bestStreak");
          final int _cursorIndexOfLastCompletedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastCompletedDate");
          final int _cursorIndexOfSnoozeCount = CursorUtil.getColumnIndexOrThrow(_cursor, "snoozeCount");
          final int _cursorIndexOfSnoozedUntil = CursorUtil.getColumnIndexOrThrow(_cursor, "snoozedUntil");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfTtsMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "ttsMessage");
          final int _cursorIndexOfBypassFocusMode = CursorUtil.getColumnIndexOrThrow(_cursor, "bypassFocusMode");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfTags = CursorUtil.getColumnIndexOrThrow(_cursor, "tags");
          final List<ReminderEntity> _result = new ArrayList<ReminderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReminderEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpEmoji;
            _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
            final String _tmpTriggerTime;
            _tmpTriggerTime = _cursor.getString(_cursorIndexOfTriggerTime);
            final String _tmpRepeatRule;
            _tmpRepeatRule = _cursor.getString(_cursorIndexOfRepeatRule);
            final String _tmpCustomRepeatDays;
            _tmpCustomRepeatDays = _cursor.getString(_cursorIndexOfCustomRepeatDays);
            final String _tmpType;
            _tmpType = _cursor.getString(_cursorIndexOfType);
            final String _tmpPriority;
            _tmpPriority = _cursor.getString(_cursorIndexOfPriority);
            final String _tmpChallenge;
            _tmpChallenge = _cursor.getString(_cursorIndexOfChallenge);
            final String _tmpTriggerCondition;
            _tmpTriggerCondition = _cursor.getString(_cursorIndexOfTriggerCondition);
            final String _tmpCustomPhrase;
            _tmpCustomPhrase = _cursor.getString(_cursorIndexOfCustomPhrase);
            final String _tmpLocationName;
            _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            final double _tmpLocationLat;
            _tmpLocationLat = _cursor.getDouble(_cursorIndexOfLocationLat);
            final double _tmpLocationLng;
            _tmpLocationLng = _cursor.getDouble(_cursorIndexOfLocationLng);
            final float _tmpLocationRadius;
            _tmpLocationRadius = _cursor.getFloat(_cursorIndexOfLocationRadius);
            final int _tmpBatteryThreshold;
            _tmpBatteryThreshold = _cursor.getInt(_cursorIndexOfBatteryThreshold);
            final int _tmpStepTarget;
            _tmpStepTarget = _cursor.getInt(_cursorIndexOfStepTarget);
            final int _tmpFuzzyWindowStartHour;
            _tmpFuzzyWindowStartHour = _cursor.getInt(_cursorIndexOfFuzzyWindowStartHour);
            final int _tmpFuzzyWindowEndHour;
            _tmpFuzzyWindowEndHour = _cursor.getInt(_cursorIndexOfFuzzyWindowEndHour);
            final int _tmpEscalationIntervalMinutes;
            _tmpEscalationIntervalMinutes = _cursor.getInt(_cursorIndexOfEscalationIntervalMinutes);
            final int _tmpEscalationCount;
            _tmpEscalationCount = _cursor.getInt(_cursorIndexOfEscalationCount);
            final int _tmpMaxEscalations;
            _tmpMaxEscalations = _cursor.getInt(_cursorIndexOfMaxEscalations);
            final int _tmpPomodoroWorkMinutes;
            _tmpPomodoroWorkMinutes = _cursor.getInt(_cursorIndexOfPomodoroWorkMinutes);
            final int _tmpPomodoroBreakMinutes;
            _tmpPomodoroBreakMinutes = _cursor.getInt(_cursorIndexOfPomodoroBreakMinutes);
            final int _tmpPomodoroCycles;
            _tmpPomodoroCycles = _cursor.getInt(_cursorIndexOfPomodoroCycles);
            final int _tmpStreakCount;
            _tmpStreakCount = _cursor.getInt(_cursorIndexOfStreakCount);
            final int _tmpBestStreak;
            _tmpBestStreak = _cursor.getInt(_cursorIndexOfBestStreak);
            final String _tmpLastCompletedDate;
            if (_cursor.isNull(_cursorIndexOfLastCompletedDate)) {
              _tmpLastCompletedDate = null;
            } else {
              _tmpLastCompletedDate = _cursor.getString(_cursorIndexOfLastCompletedDate);
            }
            final int _tmpSnoozeCount;
            _tmpSnoozeCount = _cursor.getInt(_cursorIndexOfSnoozeCount);
            final String _tmpSnoozedUntil;
            if (_cursor.isNull(_cursorIndexOfSnoozedUntil)) {
              _tmpSnoozedUntil = null;
            } else {
              _tmpSnoozedUntil = _cursor.getString(_cursorIndexOfSnoozedUntil);
            }
            final float _tmpVolume;
            _tmpVolume = _cursor.getFloat(_cursorIndexOfVolume);
            final String _tmpTtsMessage;
            _tmpTtsMessage = _cursor.getString(_cursorIndexOfTtsMessage);
            final int _tmpBypassFocusMode;
            _tmpBypassFocusMode = _cursor.getInt(_cursorIndexOfBypassFocusMode);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getString(_cursorIndexOfCreatedAt);
            final String _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getString(_cursorIndexOfCompletedAt);
            }
            final String _tmpTags;
            _tmpTags = _cursor.getString(_cursorIndexOfTags);
            _item = new ReminderEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpEmoji,_tmpTriggerTime,_tmpRepeatRule,_tmpCustomRepeatDays,_tmpType,_tmpPriority,_tmpChallenge,_tmpTriggerCondition,_tmpCustomPhrase,_tmpLocationName,_tmpLocationLat,_tmpLocationLng,_tmpLocationRadius,_tmpBatteryThreshold,_tmpStepTarget,_tmpFuzzyWindowStartHour,_tmpFuzzyWindowEndHour,_tmpEscalationIntervalMinutes,_tmpEscalationCount,_tmpMaxEscalations,_tmpPomodoroWorkMinutes,_tmpPomodoroBreakMinutes,_tmpPomodoroCycles,_tmpStreakCount,_tmpBestStreak,_tmpLastCompletedDate,_tmpSnoozeCount,_tmpSnoozedUntil,_tmpVolume,_tmpTtsMessage,_tmpBypassFocusMode,_tmpStatus,_tmpCreatedAt,_tmpCompletedAt,_tmpTags);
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
  public Flow<List<ReminderEntity>> observeHabits() {
    final String _sql = "SELECT * FROM reminders WHERE type = 'HABIT' AND status = 'ACTIVE' ORDER BY title ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"reminders"}, new Callable<List<ReminderEntity>>() {
      @Override
      @NonNull
      public List<ReminderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
          final int _cursorIndexOfTriggerTime = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerTime");
          final int _cursorIndexOfRepeatRule = CursorUtil.getColumnIndexOrThrow(_cursor, "repeatRule");
          final int _cursorIndexOfCustomRepeatDays = CursorUtil.getColumnIndexOrThrow(_cursor, "customRepeatDays");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfChallenge = CursorUtil.getColumnIndexOrThrow(_cursor, "challenge");
          final int _cursorIndexOfTriggerCondition = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerCondition");
          final int _cursorIndexOfCustomPhrase = CursorUtil.getColumnIndexOrThrow(_cursor, "customPhrase");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "locationName");
          final int _cursorIndexOfLocationLat = CursorUtil.getColumnIndexOrThrow(_cursor, "locationLat");
          final int _cursorIndexOfLocationLng = CursorUtil.getColumnIndexOrThrow(_cursor, "locationLng");
          final int _cursorIndexOfLocationRadius = CursorUtil.getColumnIndexOrThrow(_cursor, "locationRadius");
          final int _cursorIndexOfBatteryThreshold = CursorUtil.getColumnIndexOrThrow(_cursor, "batteryThreshold");
          final int _cursorIndexOfStepTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "stepTarget");
          final int _cursorIndexOfFuzzyWindowStartHour = CursorUtil.getColumnIndexOrThrow(_cursor, "fuzzyWindowStartHour");
          final int _cursorIndexOfFuzzyWindowEndHour = CursorUtil.getColumnIndexOrThrow(_cursor, "fuzzyWindowEndHour");
          final int _cursorIndexOfEscalationIntervalMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "escalationIntervalMinutes");
          final int _cursorIndexOfEscalationCount = CursorUtil.getColumnIndexOrThrow(_cursor, "escalationCount");
          final int _cursorIndexOfMaxEscalations = CursorUtil.getColumnIndexOrThrow(_cursor, "maxEscalations");
          final int _cursorIndexOfPomodoroWorkMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroWorkMinutes");
          final int _cursorIndexOfPomodoroBreakMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroBreakMinutes");
          final int _cursorIndexOfPomodoroCycles = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroCycles");
          final int _cursorIndexOfStreakCount = CursorUtil.getColumnIndexOrThrow(_cursor, "streakCount");
          final int _cursorIndexOfBestStreak = CursorUtil.getColumnIndexOrThrow(_cursor, "bestStreak");
          final int _cursorIndexOfLastCompletedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastCompletedDate");
          final int _cursorIndexOfSnoozeCount = CursorUtil.getColumnIndexOrThrow(_cursor, "snoozeCount");
          final int _cursorIndexOfSnoozedUntil = CursorUtil.getColumnIndexOrThrow(_cursor, "snoozedUntil");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfTtsMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "ttsMessage");
          final int _cursorIndexOfBypassFocusMode = CursorUtil.getColumnIndexOrThrow(_cursor, "bypassFocusMode");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfTags = CursorUtil.getColumnIndexOrThrow(_cursor, "tags");
          final List<ReminderEntity> _result = new ArrayList<ReminderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReminderEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpEmoji;
            _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
            final String _tmpTriggerTime;
            _tmpTriggerTime = _cursor.getString(_cursorIndexOfTriggerTime);
            final String _tmpRepeatRule;
            _tmpRepeatRule = _cursor.getString(_cursorIndexOfRepeatRule);
            final String _tmpCustomRepeatDays;
            _tmpCustomRepeatDays = _cursor.getString(_cursorIndexOfCustomRepeatDays);
            final String _tmpType;
            _tmpType = _cursor.getString(_cursorIndexOfType);
            final String _tmpPriority;
            _tmpPriority = _cursor.getString(_cursorIndexOfPriority);
            final String _tmpChallenge;
            _tmpChallenge = _cursor.getString(_cursorIndexOfChallenge);
            final String _tmpTriggerCondition;
            _tmpTriggerCondition = _cursor.getString(_cursorIndexOfTriggerCondition);
            final String _tmpCustomPhrase;
            _tmpCustomPhrase = _cursor.getString(_cursorIndexOfCustomPhrase);
            final String _tmpLocationName;
            _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            final double _tmpLocationLat;
            _tmpLocationLat = _cursor.getDouble(_cursorIndexOfLocationLat);
            final double _tmpLocationLng;
            _tmpLocationLng = _cursor.getDouble(_cursorIndexOfLocationLng);
            final float _tmpLocationRadius;
            _tmpLocationRadius = _cursor.getFloat(_cursorIndexOfLocationRadius);
            final int _tmpBatteryThreshold;
            _tmpBatteryThreshold = _cursor.getInt(_cursorIndexOfBatteryThreshold);
            final int _tmpStepTarget;
            _tmpStepTarget = _cursor.getInt(_cursorIndexOfStepTarget);
            final int _tmpFuzzyWindowStartHour;
            _tmpFuzzyWindowStartHour = _cursor.getInt(_cursorIndexOfFuzzyWindowStartHour);
            final int _tmpFuzzyWindowEndHour;
            _tmpFuzzyWindowEndHour = _cursor.getInt(_cursorIndexOfFuzzyWindowEndHour);
            final int _tmpEscalationIntervalMinutes;
            _tmpEscalationIntervalMinutes = _cursor.getInt(_cursorIndexOfEscalationIntervalMinutes);
            final int _tmpEscalationCount;
            _tmpEscalationCount = _cursor.getInt(_cursorIndexOfEscalationCount);
            final int _tmpMaxEscalations;
            _tmpMaxEscalations = _cursor.getInt(_cursorIndexOfMaxEscalations);
            final int _tmpPomodoroWorkMinutes;
            _tmpPomodoroWorkMinutes = _cursor.getInt(_cursorIndexOfPomodoroWorkMinutes);
            final int _tmpPomodoroBreakMinutes;
            _tmpPomodoroBreakMinutes = _cursor.getInt(_cursorIndexOfPomodoroBreakMinutes);
            final int _tmpPomodoroCycles;
            _tmpPomodoroCycles = _cursor.getInt(_cursorIndexOfPomodoroCycles);
            final int _tmpStreakCount;
            _tmpStreakCount = _cursor.getInt(_cursorIndexOfStreakCount);
            final int _tmpBestStreak;
            _tmpBestStreak = _cursor.getInt(_cursorIndexOfBestStreak);
            final String _tmpLastCompletedDate;
            if (_cursor.isNull(_cursorIndexOfLastCompletedDate)) {
              _tmpLastCompletedDate = null;
            } else {
              _tmpLastCompletedDate = _cursor.getString(_cursorIndexOfLastCompletedDate);
            }
            final int _tmpSnoozeCount;
            _tmpSnoozeCount = _cursor.getInt(_cursorIndexOfSnoozeCount);
            final String _tmpSnoozedUntil;
            if (_cursor.isNull(_cursorIndexOfSnoozedUntil)) {
              _tmpSnoozedUntil = null;
            } else {
              _tmpSnoozedUntil = _cursor.getString(_cursorIndexOfSnoozedUntil);
            }
            final float _tmpVolume;
            _tmpVolume = _cursor.getFloat(_cursorIndexOfVolume);
            final String _tmpTtsMessage;
            _tmpTtsMessage = _cursor.getString(_cursorIndexOfTtsMessage);
            final int _tmpBypassFocusMode;
            _tmpBypassFocusMode = _cursor.getInt(_cursorIndexOfBypassFocusMode);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getString(_cursorIndexOfCreatedAt);
            final String _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getString(_cursorIndexOfCompletedAt);
            }
            final String _tmpTags;
            _tmpTags = _cursor.getString(_cursorIndexOfTags);
            _item = new ReminderEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpEmoji,_tmpTriggerTime,_tmpRepeatRule,_tmpCustomRepeatDays,_tmpType,_tmpPriority,_tmpChallenge,_tmpTriggerCondition,_tmpCustomPhrase,_tmpLocationName,_tmpLocationLat,_tmpLocationLng,_tmpLocationRadius,_tmpBatteryThreshold,_tmpStepTarget,_tmpFuzzyWindowStartHour,_tmpFuzzyWindowEndHour,_tmpEscalationIntervalMinutes,_tmpEscalationCount,_tmpMaxEscalations,_tmpPomodoroWorkMinutes,_tmpPomodoroBreakMinutes,_tmpPomodoroCycles,_tmpStreakCount,_tmpBestStreak,_tmpLastCompletedDate,_tmpSnoozeCount,_tmpSnoozedUntil,_tmpVolume,_tmpTtsMessage,_tmpBypassFocusMode,_tmpStatus,_tmpCreatedAt,_tmpCompletedAt,_tmpTags);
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
  public Object getById(final long id, final Continuation<? super ReminderEntity> $completion) {
    final String _sql = "SELECT * FROM reminders WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ReminderEntity>() {
      @Override
      @Nullable
      public ReminderEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
          final int _cursorIndexOfTriggerTime = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerTime");
          final int _cursorIndexOfRepeatRule = CursorUtil.getColumnIndexOrThrow(_cursor, "repeatRule");
          final int _cursorIndexOfCustomRepeatDays = CursorUtil.getColumnIndexOrThrow(_cursor, "customRepeatDays");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfChallenge = CursorUtil.getColumnIndexOrThrow(_cursor, "challenge");
          final int _cursorIndexOfTriggerCondition = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerCondition");
          final int _cursorIndexOfCustomPhrase = CursorUtil.getColumnIndexOrThrow(_cursor, "customPhrase");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "locationName");
          final int _cursorIndexOfLocationLat = CursorUtil.getColumnIndexOrThrow(_cursor, "locationLat");
          final int _cursorIndexOfLocationLng = CursorUtil.getColumnIndexOrThrow(_cursor, "locationLng");
          final int _cursorIndexOfLocationRadius = CursorUtil.getColumnIndexOrThrow(_cursor, "locationRadius");
          final int _cursorIndexOfBatteryThreshold = CursorUtil.getColumnIndexOrThrow(_cursor, "batteryThreshold");
          final int _cursorIndexOfStepTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "stepTarget");
          final int _cursorIndexOfFuzzyWindowStartHour = CursorUtil.getColumnIndexOrThrow(_cursor, "fuzzyWindowStartHour");
          final int _cursorIndexOfFuzzyWindowEndHour = CursorUtil.getColumnIndexOrThrow(_cursor, "fuzzyWindowEndHour");
          final int _cursorIndexOfEscalationIntervalMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "escalationIntervalMinutes");
          final int _cursorIndexOfEscalationCount = CursorUtil.getColumnIndexOrThrow(_cursor, "escalationCount");
          final int _cursorIndexOfMaxEscalations = CursorUtil.getColumnIndexOrThrow(_cursor, "maxEscalations");
          final int _cursorIndexOfPomodoroWorkMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroWorkMinutes");
          final int _cursorIndexOfPomodoroBreakMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroBreakMinutes");
          final int _cursorIndexOfPomodoroCycles = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroCycles");
          final int _cursorIndexOfStreakCount = CursorUtil.getColumnIndexOrThrow(_cursor, "streakCount");
          final int _cursorIndexOfBestStreak = CursorUtil.getColumnIndexOrThrow(_cursor, "bestStreak");
          final int _cursorIndexOfLastCompletedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastCompletedDate");
          final int _cursorIndexOfSnoozeCount = CursorUtil.getColumnIndexOrThrow(_cursor, "snoozeCount");
          final int _cursorIndexOfSnoozedUntil = CursorUtil.getColumnIndexOrThrow(_cursor, "snoozedUntil");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfTtsMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "ttsMessage");
          final int _cursorIndexOfBypassFocusMode = CursorUtil.getColumnIndexOrThrow(_cursor, "bypassFocusMode");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfTags = CursorUtil.getColumnIndexOrThrow(_cursor, "tags");
          final ReminderEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpEmoji;
            _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
            final String _tmpTriggerTime;
            _tmpTriggerTime = _cursor.getString(_cursorIndexOfTriggerTime);
            final String _tmpRepeatRule;
            _tmpRepeatRule = _cursor.getString(_cursorIndexOfRepeatRule);
            final String _tmpCustomRepeatDays;
            _tmpCustomRepeatDays = _cursor.getString(_cursorIndexOfCustomRepeatDays);
            final String _tmpType;
            _tmpType = _cursor.getString(_cursorIndexOfType);
            final String _tmpPriority;
            _tmpPriority = _cursor.getString(_cursorIndexOfPriority);
            final String _tmpChallenge;
            _tmpChallenge = _cursor.getString(_cursorIndexOfChallenge);
            final String _tmpTriggerCondition;
            _tmpTriggerCondition = _cursor.getString(_cursorIndexOfTriggerCondition);
            final String _tmpCustomPhrase;
            _tmpCustomPhrase = _cursor.getString(_cursorIndexOfCustomPhrase);
            final String _tmpLocationName;
            _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            final double _tmpLocationLat;
            _tmpLocationLat = _cursor.getDouble(_cursorIndexOfLocationLat);
            final double _tmpLocationLng;
            _tmpLocationLng = _cursor.getDouble(_cursorIndexOfLocationLng);
            final float _tmpLocationRadius;
            _tmpLocationRadius = _cursor.getFloat(_cursorIndexOfLocationRadius);
            final int _tmpBatteryThreshold;
            _tmpBatteryThreshold = _cursor.getInt(_cursorIndexOfBatteryThreshold);
            final int _tmpStepTarget;
            _tmpStepTarget = _cursor.getInt(_cursorIndexOfStepTarget);
            final int _tmpFuzzyWindowStartHour;
            _tmpFuzzyWindowStartHour = _cursor.getInt(_cursorIndexOfFuzzyWindowStartHour);
            final int _tmpFuzzyWindowEndHour;
            _tmpFuzzyWindowEndHour = _cursor.getInt(_cursorIndexOfFuzzyWindowEndHour);
            final int _tmpEscalationIntervalMinutes;
            _tmpEscalationIntervalMinutes = _cursor.getInt(_cursorIndexOfEscalationIntervalMinutes);
            final int _tmpEscalationCount;
            _tmpEscalationCount = _cursor.getInt(_cursorIndexOfEscalationCount);
            final int _tmpMaxEscalations;
            _tmpMaxEscalations = _cursor.getInt(_cursorIndexOfMaxEscalations);
            final int _tmpPomodoroWorkMinutes;
            _tmpPomodoroWorkMinutes = _cursor.getInt(_cursorIndexOfPomodoroWorkMinutes);
            final int _tmpPomodoroBreakMinutes;
            _tmpPomodoroBreakMinutes = _cursor.getInt(_cursorIndexOfPomodoroBreakMinutes);
            final int _tmpPomodoroCycles;
            _tmpPomodoroCycles = _cursor.getInt(_cursorIndexOfPomodoroCycles);
            final int _tmpStreakCount;
            _tmpStreakCount = _cursor.getInt(_cursorIndexOfStreakCount);
            final int _tmpBestStreak;
            _tmpBestStreak = _cursor.getInt(_cursorIndexOfBestStreak);
            final String _tmpLastCompletedDate;
            if (_cursor.isNull(_cursorIndexOfLastCompletedDate)) {
              _tmpLastCompletedDate = null;
            } else {
              _tmpLastCompletedDate = _cursor.getString(_cursorIndexOfLastCompletedDate);
            }
            final int _tmpSnoozeCount;
            _tmpSnoozeCount = _cursor.getInt(_cursorIndexOfSnoozeCount);
            final String _tmpSnoozedUntil;
            if (_cursor.isNull(_cursorIndexOfSnoozedUntil)) {
              _tmpSnoozedUntil = null;
            } else {
              _tmpSnoozedUntil = _cursor.getString(_cursorIndexOfSnoozedUntil);
            }
            final float _tmpVolume;
            _tmpVolume = _cursor.getFloat(_cursorIndexOfVolume);
            final String _tmpTtsMessage;
            _tmpTtsMessage = _cursor.getString(_cursorIndexOfTtsMessage);
            final int _tmpBypassFocusMode;
            _tmpBypassFocusMode = _cursor.getInt(_cursorIndexOfBypassFocusMode);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getString(_cursorIndexOfCreatedAt);
            final String _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getString(_cursorIndexOfCompletedAt);
            }
            final String _tmpTags;
            _tmpTags = _cursor.getString(_cursorIndexOfTags);
            _result = new ReminderEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpEmoji,_tmpTriggerTime,_tmpRepeatRule,_tmpCustomRepeatDays,_tmpType,_tmpPriority,_tmpChallenge,_tmpTriggerCondition,_tmpCustomPhrase,_tmpLocationName,_tmpLocationLat,_tmpLocationLng,_tmpLocationRadius,_tmpBatteryThreshold,_tmpStepTarget,_tmpFuzzyWindowStartHour,_tmpFuzzyWindowEndHour,_tmpEscalationIntervalMinutes,_tmpEscalationCount,_tmpMaxEscalations,_tmpPomodoroWorkMinutes,_tmpPomodoroBreakMinutes,_tmpPomodoroCycles,_tmpStreakCount,_tmpBestStreak,_tmpLastCompletedDate,_tmpSnoozeCount,_tmpSnoozedUntil,_tmpVolume,_tmpTtsMessage,_tmpBypassFocusMode,_tmpStatus,_tmpCreatedAt,_tmpCompletedAt,_tmpTags);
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
  public Object getDueReminders(final String nowIso,
      final Continuation<? super List<ReminderEntity>> $completion) {
    final String _sql = "SELECT * FROM reminders WHERE status = 'ACTIVE' AND triggerTime <= ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, nowIso);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReminderEntity>>() {
      @Override
      @NonNull
      public List<ReminderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
          final int _cursorIndexOfTriggerTime = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerTime");
          final int _cursorIndexOfRepeatRule = CursorUtil.getColumnIndexOrThrow(_cursor, "repeatRule");
          final int _cursorIndexOfCustomRepeatDays = CursorUtil.getColumnIndexOrThrow(_cursor, "customRepeatDays");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfChallenge = CursorUtil.getColumnIndexOrThrow(_cursor, "challenge");
          final int _cursorIndexOfTriggerCondition = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerCondition");
          final int _cursorIndexOfCustomPhrase = CursorUtil.getColumnIndexOrThrow(_cursor, "customPhrase");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "locationName");
          final int _cursorIndexOfLocationLat = CursorUtil.getColumnIndexOrThrow(_cursor, "locationLat");
          final int _cursorIndexOfLocationLng = CursorUtil.getColumnIndexOrThrow(_cursor, "locationLng");
          final int _cursorIndexOfLocationRadius = CursorUtil.getColumnIndexOrThrow(_cursor, "locationRadius");
          final int _cursorIndexOfBatteryThreshold = CursorUtil.getColumnIndexOrThrow(_cursor, "batteryThreshold");
          final int _cursorIndexOfStepTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "stepTarget");
          final int _cursorIndexOfFuzzyWindowStartHour = CursorUtil.getColumnIndexOrThrow(_cursor, "fuzzyWindowStartHour");
          final int _cursorIndexOfFuzzyWindowEndHour = CursorUtil.getColumnIndexOrThrow(_cursor, "fuzzyWindowEndHour");
          final int _cursorIndexOfEscalationIntervalMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "escalationIntervalMinutes");
          final int _cursorIndexOfEscalationCount = CursorUtil.getColumnIndexOrThrow(_cursor, "escalationCount");
          final int _cursorIndexOfMaxEscalations = CursorUtil.getColumnIndexOrThrow(_cursor, "maxEscalations");
          final int _cursorIndexOfPomodoroWorkMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroWorkMinutes");
          final int _cursorIndexOfPomodoroBreakMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroBreakMinutes");
          final int _cursorIndexOfPomodoroCycles = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroCycles");
          final int _cursorIndexOfStreakCount = CursorUtil.getColumnIndexOrThrow(_cursor, "streakCount");
          final int _cursorIndexOfBestStreak = CursorUtil.getColumnIndexOrThrow(_cursor, "bestStreak");
          final int _cursorIndexOfLastCompletedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastCompletedDate");
          final int _cursorIndexOfSnoozeCount = CursorUtil.getColumnIndexOrThrow(_cursor, "snoozeCount");
          final int _cursorIndexOfSnoozedUntil = CursorUtil.getColumnIndexOrThrow(_cursor, "snoozedUntil");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfTtsMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "ttsMessage");
          final int _cursorIndexOfBypassFocusMode = CursorUtil.getColumnIndexOrThrow(_cursor, "bypassFocusMode");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfTags = CursorUtil.getColumnIndexOrThrow(_cursor, "tags");
          final List<ReminderEntity> _result = new ArrayList<ReminderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReminderEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpEmoji;
            _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
            final String _tmpTriggerTime;
            _tmpTriggerTime = _cursor.getString(_cursorIndexOfTriggerTime);
            final String _tmpRepeatRule;
            _tmpRepeatRule = _cursor.getString(_cursorIndexOfRepeatRule);
            final String _tmpCustomRepeatDays;
            _tmpCustomRepeatDays = _cursor.getString(_cursorIndexOfCustomRepeatDays);
            final String _tmpType;
            _tmpType = _cursor.getString(_cursorIndexOfType);
            final String _tmpPriority;
            _tmpPriority = _cursor.getString(_cursorIndexOfPriority);
            final String _tmpChallenge;
            _tmpChallenge = _cursor.getString(_cursorIndexOfChallenge);
            final String _tmpTriggerCondition;
            _tmpTriggerCondition = _cursor.getString(_cursorIndexOfTriggerCondition);
            final String _tmpCustomPhrase;
            _tmpCustomPhrase = _cursor.getString(_cursorIndexOfCustomPhrase);
            final String _tmpLocationName;
            _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            final double _tmpLocationLat;
            _tmpLocationLat = _cursor.getDouble(_cursorIndexOfLocationLat);
            final double _tmpLocationLng;
            _tmpLocationLng = _cursor.getDouble(_cursorIndexOfLocationLng);
            final float _tmpLocationRadius;
            _tmpLocationRadius = _cursor.getFloat(_cursorIndexOfLocationRadius);
            final int _tmpBatteryThreshold;
            _tmpBatteryThreshold = _cursor.getInt(_cursorIndexOfBatteryThreshold);
            final int _tmpStepTarget;
            _tmpStepTarget = _cursor.getInt(_cursorIndexOfStepTarget);
            final int _tmpFuzzyWindowStartHour;
            _tmpFuzzyWindowStartHour = _cursor.getInt(_cursorIndexOfFuzzyWindowStartHour);
            final int _tmpFuzzyWindowEndHour;
            _tmpFuzzyWindowEndHour = _cursor.getInt(_cursorIndexOfFuzzyWindowEndHour);
            final int _tmpEscalationIntervalMinutes;
            _tmpEscalationIntervalMinutes = _cursor.getInt(_cursorIndexOfEscalationIntervalMinutes);
            final int _tmpEscalationCount;
            _tmpEscalationCount = _cursor.getInt(_cursorIndexOfEscalationCount);
            final int _tmpMaxEscalations;
            _tmpMaxEscalations = _cursor.getInt(_cursorIndexOfMaxEscalations);
            final int _tmpPomodoroWorkMinutes;
            _tmpPomodoroWorkMinutes = _cursor.getInt(_cursorIndexOfPomodoroWorkMinutes);
            final int _tmpPomodoroBreakMinutes;
            _tmpPomodoroBreakMinutes = _cursor.getInt(_cursorIndexOfPomodoroBreakMinutes);
            final int _tmpPomodoroCycles;
            _tmpPomodoroCycles = _cursor.getInt(_cursorIndexOfPomodoroCycles);
            final int _tmpStreakCount;
            _tmpStreakCount = _cursor.getInt(_cursorIndexOfStreakCount);
            final int _tmpBestStreak;
            _tmpBestStreak = _cursor.getInt(_cursorIndexOfBestStreak);
            final String _tmpLastCompletedDate;
            if (_cursor.isNull(_cursorIndexOfLastCompletedDate)) {
              _tmpLastCompletedDate = null;
            } else {
              _tmpLastCompletedDate = _cursor.getString(_cursorIndexOfLastCompletedDate);
            }
            final int _tmpSnoozeCount;
            _tmpSnoozeCount = _cursor.getInt(_cursorIndexOfSnoozeCount);
            final String _tmpSnoozedUntil;
            if (_cursor.isNull(_cursorIndexOfSnoozedUntil)) {
              _tmpSnoozedUntil = null;
            } else {
              _tmpSnoozedUntil = _cursor.getString(_cursorIndexOfSnoozedUntil);
            }
            final float _tmpVolume;
            _tmpVolume = _cursor.getFloat(_cursorIndexOfVolume);
            final String _tmpTtsMessage;
            _tmpTtsMessage = _cursor.getString(_cursorIndexOfTtsMessage);
            final int _tmpBypassFocusMode;
            _tmpBypassFocusMode = _cursor.getInt(_cursorIndexOfBypassFocusMode);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getString(_cursorIndexOfCreatedAt);
            final String _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getString(_cursorIndexOfCompletedAt);
            }
            final String _tmpTags;
            _tmpTags = _cursor.getString(_cursorIndexOfTags);
            _item = new ReminderEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpEmoji,_tmpTriggerTime,_tmpRepeatRule,_tmpCustomRepeatDays,_tmpType,_tmpPriority,_tmpChallenge,_tmpTriggerCondition,_tmpCustomPhrase,_tmpLocationName,_tmpLocationLat,_tmpLocationLng,_tmpLocationRadius,_tmpBatteryThreshold,_tmpStepTarget,_tmpFuzzyWindowStartHour,_tmpFuzzyWindowEndHour,_tmpEscalationIntervalMinutes,_tmpEscalationCount,_tmpMaxEscalations,_tmpPomodoroWorkMinutes,_tmpPomodoroBreakMinutes,_tmpPomodoroCycles,_tmpStreakCount,_tmpBestStreak,_tmpLastCompletedDate,_tmpSnoozeCount,_tmpSnoozedUntil,_tmpVolume,_tmpTtsMessage,_tmpBypassFocusMode,_tmpStatus,_tmpCreatedAt,_tmpCompletedAt,_tmpTags);
            _result.add(_item);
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
  public Object completedCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM reminders WHERE status = 'DONE'";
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

  @Override
  public Object activeCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM reminders WHERE status NOT IN ('DONE', 'ARCHIVED')";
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
