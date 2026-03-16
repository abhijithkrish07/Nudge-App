package com.nudge.app.domain.model

import java.time.DayOfWeek
import java.time.LocalDateTime

/**
 * Core domain model — pure Kotlin, no Android/Room dependencies.
 */
data class Reminder(
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val emoji: String = "🔔",

    // ── When ──────────────────────────────────────────────────────────────────
    val triggerTime: LocalDateTime,
    val repeatRule: RepeatRule = RepeatRule.NONE,

    // ── How ───────────────────────────────────────────────────────────────────
    val type: ReminderType = ReminderType.NOTIFICATION,
    val priority: Priority = Priority.MEDIUM,
    val challenge: DismissChallenge = DismissChallenge.NONE,
    val triggerCondition: TriggerCondition = TriggerCondition.TIME,

    // ── Challenge config ──────────────────────────────────────────────────────
    val customPhrase: String = "",          // for TYPED_PHRASE challenge
    val locationName: String = "",          // for LOCATION_* triggers
    val locationLat: Double = 0.0,
    val locationLng: Double = 0.0,
    val locationRadius: Float = 150f,       // metres
    val batteryThreshold: Int = 20,         // % for BATTERY_LOW trigger
    val stepTarget: Int = 500,              // steps for STEP_COUNT trigger

    // ── Fuzzy window ─────────────────────────────────────────────────────────
    val fuzzyWindowStartHour: Int = 14,     // 2 pm
    val fuzzyWindowEndHour: Int = 18,       // 6 pm

    // ── Escalation ────────────────────────────────────────────────────────────
    val escalationIntervalMinutes: Int = 5,
    val escalationCount: Int = 0,
    val maxEscalations: Int = 6,

    // ── Pomodoro ──────────────────────────────────────────────────────────────
    val pomodoroWorkMinutes: Int = 25,
    val pomodoroBreakMinutes: Int = 5,
    val pomodoroCycles: Int = 4,

    // ── Habit / streak ────────────────────────────────────────────────────────
    val streakCount: Int = 0,
    val bestStreak: Int = 0,
    val lastCompletedDate: String? = null,  // ISO date "2024-01-15"

    // ── Snooze tracking ───────────────────────────────────────────────────────
    val snoozeCount: Int = 0,
    val snoozedUntil: LocalDateTime? = null,

    // ── Sound / TTS ───────────────────────────────────────────────────────────
    val volume: Float = 1.0f,               // 0f–1f
    val ttsMessage: String = "",            // empty = use title

    // ── Focus mode ────────────────────────────────────────────────────────────
    val bypassFocusMode: Boolean = false,   // fires even in quiet hours

    // ── Status ────────────────────────────────────────────────────────────────
    val status: ReminderStatus = ReminderStatus.ACTIVE,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val completedAt: LocalDateTime? = null,

    // Tags for filtering
    val tags: List<String> = emptyList()
) {
    /** User-visible time-until string. */
    fun timeUntilLabel(): String {
        val now = LocalDateTime.now()
        if (triggerTime.isBefore(now)) return "overdue"
        val seconds = java.time.Duration.between(now, triggerTime).seconds
        return when {
            seconds < 60         -> "${seconds}s"
            seconds < 3600       -> "${seconds / 60}m"
            seconds < 86400      -> "${seconds / 3600}h ${(seconds % 3600) / 60}m"
            else                 -> "${seconds / 86400}d"
        }
    }

    fun isOverdue(): Boolean =
        status == ReminderStatus.ACTIVE && triggerTime.isBefore(LocalDateTime.now())

    fun effectiveTtsMessage(): String = ttsMessage.ifBlank { title }

    /** Max snooze attempts before the button disappears. */
    val maxSnoozes: Int get() = when (priority) {
        Priority.CRITICAL -> 1
        Priority.HIGH     -> 2
        Priority.MEDIUM   -> 3
        Priority.LOW      -> 5
    }
}

/**
 * Repeat rules — kept simple; complex rules use the days-of-week set.
 */
enum class RepeatRule(val label: String) {
    NONE("One-time"),
    DAILY("Every day"),
    WEEKDAYS("Weekdays only"),
    WEEKENDS("Weekends only"),
    WEEKLY("Every week"),
    CUSTOM("Custom days")
}
