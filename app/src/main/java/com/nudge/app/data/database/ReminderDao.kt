package com.nudge.app.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ReminderDao {

    @Query("SELECT * FROM reminders WHERE status NOT IN ('DONE', 'ARCHIVED') ORDER BY triggerTime ASC")
    fun observeActive(): Flow<List<ReminderEntity>>

    @Query("SELECT * FROM reminders WHERE status = 'DONE' ORDER BY completedAt DESC LIMIT 100")
    fun observeCompleted(): Flow<List<ReminderEntity>>

    @Query("SELECT * FROM reminders WHERE type = 'HABIT' AND status = 'ACTIVE' ORDER BY title ASC")
    fun observeHabits(): Flow<List<ReminderEntity>>

    @Query("SELECT * FROM reminders WHERE id = :id")
    suspend fun getById(id: Long): ReminderEntity?

    @Query("SELECT * FROM reminders WHERE status = 'ACTIVE' AND triggerTime <= :nowIso")
    suspend fun getDueReminders(nowIso: String): List<ReminderEntity>

    @Upsert
    suspend fun upsert(reminder: ReminderEntity): Long

    @Query("UPDATE reminders SET status = :status, completedAt = :completedAt WHERE id = :id")
    suspend fun updateStatus(id: Long, status: String, completedAt: String?)

    @Query("UPDATE reminders SET snoozeCount = :count, snoozedUntil = :until, status = 'SNOOZED', triggerTime = :newTrigger WHERE id = :id")
    suspend fun snooze(id: Long, count: Int, until: String, newTrigger: String)

    @Query("UPDATE reminders SET streakCount = :streak, bestStreak = :best, lastCompletedDate = :date WHERE id = :id")
    suspend fun updateStreak(id: Long, streak: Int, best: Int, date: String)

    @Query("UPDATE reminders SET escalationCount = :count WHERE id = :id")
    suspend fun updateEscalationCount(id: Long, count: Int)

    @Query("DELETE FROM reminders WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("SELECT COUNT(*) FROM reminders WHERE status = 'DONE'")
    suspend fun completedCount(): Int

    @Query("SELECT COUNT(*) FROM reminders WHERE status NOT IN ('DONE', 'ARCHIVED')")
    suspend fun activeCount(): Int
}
