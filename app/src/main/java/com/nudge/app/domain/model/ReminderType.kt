package com.nudge.app.domain.model

/**
 * The delivery style of a reminder — determines how it fires and looks.
 */
enum class ReminderType(val label: String, val emoji: String, val description: String) {
    NOTIFICATION(
        label = "Notification",
        emoji = "🔔",
        description = "Standard heads-up notification with snooze / done actions"
    ),
    ALARM(
        label = "Alarm",
        emoji = "🚨",
        description = "Full-screen alarm that wakes the screen — TTS reads your message"
    ),
    ESCALATING(
        label = "Escalating",
        emoji = "📢",
        description = "Starts as a whisper, grows louder every few minutes until you act"
    ),
    POMODORO(
        label = "Pomodoro",
        emoji = "🍅",
        description = "Live 25/5 focus-session timer running in your notification bar"
    ),
    HABIT(
        label = "Habit",
        emoji = "🏅",
        description = "Daily habit with streak tracking and a heatmap calendar"
    ),
    FUZZY(
        label = "Fuzzy",
        emoji = "🎲",
        description = "Fires at a random moment inside a time window you define"
    ),
    WHISPER(
        label = "Whisper",
        emoji = "🤫",
        description = "No sound — silent LED pulse + a low-priority notification"
    )
}

/**
 * The challenge the user must complete to dismiss the reminder.
 */
enum class DismissChallenge(val label: String, val emoji: String, val description: String) {
    NONE(
        label = "One tap",
        emoji = "👆",
        description = "Dismiss with a single tap"
    ),
    MATH(
        label = "Math problem",
        emoji = "🧮",
        description = "Solve an arithmetic equation before dismissing (difficulty = priority)"
    ),
    SHAKE(
        label = "Shake it",
        emoji = "📳",
        description = "Shake the phone 10 times to dismiss — no cheating!"
    ),
    TYPED_PHRASE(
        label = "Type a phrase",
        emoji = "⌨️",
        description = "Type a custom phrase exactly as written to prove you're awake"
    ),
    PHOTO_PROOF(
        label = "Photo proof",
        emoji = "📸",
        description = "Take a photo as proof that you did the thing (saved to gallery)"
    )
}

/**
 * Optional contextual trigger that fires the reminder instead of (or in addition to) time.
 */
enum class TriggerCondition(val label: String, val emoji: String) {
    TIME("Specific time", "🕐"),
    LOCATION_ARRIVE("On arrival", "📍"),
    LOCATION_LEAVE("On departure", "🚪"),
    BATTERY_LOW("Battery drops to %", "🔋"),
    STEP_COUNT("After N steps today", "👟")
}

/**
 * Priority drives sound, vibration pattern, and escalation speed.
 */
enum class Priority(val label: String, val emoji: String, val soundName: String) {
    LOW("Low", "🟢", "Tink"),
    MEDIUM("Medium", "🟡", "Ping"),
    HIGH("High", "🟠", "Glass"),
    CRITICAL("Critical", "🔴", "Alarm_Loud")
}

/**
 * Lifecycle state of a reminder.
 */
enum class ReminderStatus { ACTIVE, SNOOZED, DONE, ARCHIVED }
