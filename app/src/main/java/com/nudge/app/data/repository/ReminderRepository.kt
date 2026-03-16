package com.nudge.app.data.repository

import com.nudge.app.data.database.ReminderDao
import com.nudge.app.data.database.toEntity
import com.nudge.app.domain.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.LocalDateTime
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReminderRepository @Inject constructor(private val dao: ReminderDao) {

    fun observeActive(): Flow<List<Reminder>> =
        dao.observeActive().map { list -> list.map { it.toDomain() } }

    fun observeHabits(): Flow<List<Reminder>> =
        dao.observeHabits().map { list -> list.map { it.toDomain() } }

    fun observeCompleted(): Flow<List<Reminder>> =
        dao.observeCompleted().map { list -> list.map { it.toDomain() } }

    suspend fun getById(id: Long): Reminder? = dao.getById(id)?.toDomain()

    /** Returns the new ID. */
    suspend fun save(reminder: Reminder): Long = dao.upsert(reminder.toEntity())

    suspend fun markDone(id: Long) {
        dao.updateStatus(id, "DONE", LocalDateTime.now().toString())
    }

    suspend fun archive(id: Long) {
        dao.updateStatus(id, "ARCHIVED", null)
    }

    suspend fun snooze(id: Long, minutes: Int) {
        val reminder = dao.getById(id) ?: return
        val newTime  = LocalDateTime.now().plusMinutes(minutes.toLong())
        dao.snooze(
            id         = id,
            count      = reminder.snoozeCount + 1,
            until      = newTime.toString(),
            newTrigger = newTime.toString()
        )
    }

    /**
     * Increments streak if the habit was last completed on a different calendar day.
     * Resets streak if it was missed (gap > 1 day).
     */
    suspend fun recordHabitCompletion(id: Long) {
        val entity = dao.getById(id) ?: return
        val today  = LocalDate.now()

        val lastDate = entity.lastCompletedDate?.let { LocalDate.parse(it) }
        val newStreak = when {
            lastDate == null                          -> 1
            lastDate == today.minusDays(1)           -> entity.streakCount + 1
            lastDate == today                         -> entity.streakCount   // already done today
            else                                      -> 1  // missed days — reset
        }
        val best = maxOf(newStreak, entity.bestStreak)
        dao.updateStreak(id, newStreak, best, today.toString())
        dao.updateStatus(id, "ACTIVE", null)
    }

    suspend fun incrementEscalation(id: Long): Int {
        val entity = dao.getById(id) ?: return 0
        val next   = entity.escalationCount + 1
        dao.updateEscalationCount(id, next)
        return next
    }

    suspend fun delete(id: Long) = dao.delete(id)

    suspend fun completedCount(): Int = dao.completedCount()
    suspend fun activeCount(): Int    = dao.activeCount()
}
