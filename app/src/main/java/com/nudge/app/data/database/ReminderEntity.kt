package com.nudge.app.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.nudge.app.domain.model.*
import java.time.LocalDateTime

/**
 * Room entity — flat representation of the Reminder domain model.
 */
@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String = "",
    val emoji: String = "🔔",

    // Stored as ISO string "2024-01-15T09:30:00"
    val triggerTime: String,
    val repeatRule: String = "NONE",
    val customRepeatDays: String = "",          // comma-separated DayOfWeek names

    val type: String = "NOTIFICATION",
    val priority: String = "MEDIUM",
    val challenge: String = "NONE",
    val triggerCondition: String = "TIME",

    val customPhrase: String = "",
    val locationName: String = "",
    val locationLat: Double = 0.0,
    val locationLng: Double = 0.0,
    val locationRadius: Float = 150f,
    val batteryThreshold: Int = 20,
    val stepTarget: Int = 500,

    val fuzzyWindowStartHour: Int = 14,
    val fuzzyWindowEndHour: Int = 18,

    val escalationIntervalMinutes: Int = 5,
    val escalationCount: Int = 0,
    val maxEscalations: Int = 6,

    val pomodoroWorkMinutes: Int = 25,
    val pomodoroBreakMinutes: Int = 5,
    val pomodoroCycles: Int = 4,

    val streakCount: Int = 0,
    val bestStreak: Int = 0,
    val lastCompletedDate: String? = null,

    val snoozeCount: Int = 0,
    val snoozedUntil: String? = null,

    val volume: Float = 1.0f,
    val ttsMessage: String = "",

    val bypassFocusMode: Int = 0,

    val status: String = "ACTIVE",
    val createdAt: String = LocalDateTime.now().toString(),
    val completedAt: String? = null,

    val tags: String = ""   // JSON array stored as plain text
) {
    fun toDomain(): Reminder = Reminder(
        id                       = id,
        title                    = title,
        description              = description,
        emoji                    = emoji,
        triggerTime              = LocalDateTime.parse(triggerTime),
        repeatRule               = RepeatRule.valueOf(repeatRule),
        type                     = ReminderType.valueOf(type),
        priority                 = Priority.valueOf(priority),
        challenge                = DismissChallenge.valueOf(challenge),
        triggerCondition         = TriggerCondition.valueOf(triggerCondition),
        customPhrase             = customPhrase,
        locationName             = locationName,
        locationLat              = locationLat,
        locationLng              = locationLng,
        locationRadius           = locationRadius,
        batteryThreshold         = batteryThreshold,
        stepTarget               = stepTarget,
        fuzzyWindowStartHour     = fuzzyWindowStartHour,
        fuzzyWindowEndHour       = fuzzyWindowEndHour,
        escalationIntervalMinutes = escalationIntervalMinutes,
        escalationCount          = escalationCount,
        maxEscalations           = maxEscalations,
        pomodoroWorkMinutes      = pomodoroWorkMinutes,
        pomodoroBreakMinutes     = pomodoroBreakMinutes,
        pomodoroCycles           = pomodoroCycles,
        streakCount              = streakCount,
        bestStreak               = bestStreak,
        lastCompletedDate        = lastCompletedDate,
        snoozeCount              = snoozeCount,
        snoozedUntil             = snoozedUntil?.let { LocalDateTime.parse(it) },
        volume                   = volume,
        ttsMessage               = ttsMessage,
        bypassFocusMode          = bypassFocusMode != 0,
        status                   = ReminderStatus.valueOf(status),
        createdAt                = LocalDateTime.parse(createdAt),
        completedAt              = completedAt?.let { LocalDateTime.parse(it) },
        tags                     = if (tags.isBlank()) emptyList()
                                   else tags.split(",").map { it.trim() }
    )
}

fun Reminder.toEntity(): ReminderEntity = ReminderEntity(
    id                        = id,
    title                     = title,
    description               = description,
    emoji                     = emoji,
    triggerTime               = triggerTime.toString(),
    repeatRule                = repeatRule.name,
    type                      = type.name,
    priority                  = priority.name,
    challenge                 = challenge.name,
    triggerCondition          = triggerCondition.name,
    customPhrase              = customPhrase,
    locationName              = locationName,
    locationLat               = locationLat,
    locationLng               = locationLng,
    locationRadius            = locationRadius,
    batteryThreshold          = batteryThreshold,
    stepTarget                = stepTarget,
    fuzzyWindowStartHour      = fuzzyWindowStartHour,
    fuzzyWindowEndHour        = fuzzyWindowEndHour,
    escalationIntervalMinutes = escalationIntervalMinutes,
    escalationCount           = escalationCount,
    maxEscalations            = maxEscalations,
    pomodoroWorkMinutes       = pomodoroWorkMinutes,
    pomodoroBreakMinutes      = pomodoroBreakMinutes,
    pomodoroCycles            = pomodoroCycles,
    streakCount               = streakCount,
    bestStreak                = bestStreak,
    lastCompletedDate         = lastCompletedDate,
    snoozeCount               = snoozeCount,
    snoozedUntil              = snoozedUntil?.toString(),
    volume                    = volume,
    ttsMessage                = ttsMessage,
    bypassFocusMode           = if (bypassFocusMode) 1 else 0,
    status                    = status.name,
    createdAt                 = createdAt.toString(),
    completedAt               = completedAt?.toString(),
    tags                      = tags.joinToString(",")
)
