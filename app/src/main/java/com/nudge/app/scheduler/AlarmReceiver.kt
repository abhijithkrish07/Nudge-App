package com.nudge.app.scheduler

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.speech.tts.TextToSpeech
import com.nudge.app.data.repository.ReminderRepository
import com.nudge.app.domain.model.*
import com.nudge.app.notification.NotificationHelper
import com.nudge.app.ui.alarm.AlarmActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import java.util.Locale
import javax.inject.Inject

@AndroidEntryPoint
class AlarmReceiver : BroadcastReceiver() {

    companion object {
        const val ACTION_FIRE      = "com.nudge.app.ACTION_FIRE"
        const val ACTION_DONE      = "com.nudge.app.ACTION_DONE"
        const val ACTION_SNOOZE_5  = "com.nudge.app.ACTION_SNOOZE_5"
        const val ACTION_SNOOZE_15 = "com.nudge.app.ACTION_SNOOZE_15"
        const val EXTRA_REMINDER_ID = "reminder_id"
    }

    @Inject lateinit var repository: ReminderRepository
    @Inject lateinit var scheduler: ReminderScheduler

    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    override fun onReceive(context: Context, intent: Intent) {
        val reminderId = intent.getLongExtra(EXTRA_REMINDER_ID, -1L)
        if (reminderId == -1L) return

        scope.launch {
            when (intent.action) {
                ACTION_FIRE     -> handleFire(context, reminderId)
                ACTION_DONE     -> handleDone(context, reminderId)
                ACTION_SNOOZE_5 -> handleSnooze(context, reminderId, 5)
                ACTION_SNOOZE_15 -> handleSnooze(context, reminderId, 15)
            }
        }
    }

    private suspend fun handleFire(context: Context, reminderId: Long) {
        val reminder = repository.getById(reminderId) ?: return
        if (reminder.status == ReminderStatus.DONE || reminder.status == ReminderStatus.ARCHIVED) return

        when (reminder.type) {
            ReminderType.ALARM -> launchAlarmActivity(context, reminder)
            ReminderType.ESCALATING -> handleEscalating(context, reminder)
            ReminderType.WHISPER -> showWhisper(context, reminder)
            ReminderType.HABIT -> showHabitNotification(context, reminder)
            else -> {
                NotificationHelper.show(context, reminder)
                scheduleNextRepeat(reminder)
            }
        }
    }

    private fun launchAlarmActivity(context: Context, reminder: Reminder) {
        speakTts(context, reminder.effectiveTtsMessage())
        val activityIntent = Intent(context, AlarmActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra(EXTRA_REMINDER_ID, reminder.id)
        }
        context.startActivity(activityIntent)
    }

    private suspend fun handleEscalating(context: Context, reminder: Reminder) {
        val escalationCount = repository.incrementEscalation(reminder.id)
        if (escalationCount >= reminder.maxEscalations) {
            // Max escalation reached — treat as full alarm
            launchAlarmActivity(context, reminder)
        } else {
            NotificationHelper.show(context, reminder.copy(escalationCount = escalationCount))
            // Schedule next escalation via WorkManager
            EscalationWorker.enqueue(
                context     = context,
                reminderId  = reminder.id,
                delayMinutes = reminder.escalationIntervalMinutes
            )
        }
    }

    private fun showWhisper(context: Context, reminder: Reminder) {
        NotificationHelper.show(context, reminder)
        scheduleNextRepeat(reminder)
    }

    private fun showHabitNotification(context: Context, reminder: Reminder) {
        NotificationHelper.show(context, reminder)
        scheduleNextRepeat(reminder)
    }

    private fun scheduleNextRepeat(reminder: Reminder) {
        if (reminder.repeatRule == RepeatRule.NONE) return
        val next = nextOccurrence(reminder) ?: return
        scheduler.schedule(reminder.copy(triggerTime = next, escalationCount = 0))
    }

    private suspend fun handleDone(context: Context, reminderId: Long) {
        val reminder = repository.getById(reminderId) ?: return
        NotificationHelper.cancel(context, reminderId)
        scheduler.cancel(reminderId)

        if (reminder.type == ReminderType.HABIT) {
            repository.recordHabitCompletion(reminderId)
            scheduleNextRepeat(reminder)
        } else {
            repository.markDone(reminderId)
        }
    }

    private suspend fun handleSnooze(context: Context, reminderId: Long, minutes: Int) {
        NotificationHelper.cancel(context, reminderId)
        repository.snooze(reminderId, minutes)
        val updated = repository.getById(reminderId) ?: return
        scheduler.schedule(updated)
    }

    private fun speakTts(context: Context, message: String) {
        var tts: TextToSpeech? = null
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale.getDefault()
                tts?.speak(message, TextToSpeech.QUEUE_FLUSH, null, null)
            }
        }
    }
}

/** Computes the next trigger time based on repeat rule. */
fun nextOccurrence(reminder: Reminder): java.time.LocalDateTime? {
    val base = reminder.triggerTime
    return when (reminder.repeatRule) {
        RepeatRule.NONE     -> null
        RepeatRule.DAILY    -> base.plusDays(1)
        RepeatRule.WEEKDAYS -> {
            var next = base.plusDays(1)
            while (next.dayOfWeek.value >= 6) next = next.plusDays(1)
            next
        }
        RepeatRule.WEEKENDS -> {
            var next = base.plusDays(1)
            while (next.dayOfWeek.value < 6) next = next.plusDays(1)
            next
        }
        RepeatRule.WEEKLY   -> base.plusWeeks(1)
        RepeatRule.CUSTOM   -> base.plusDays(1) // simplified
    }
}
