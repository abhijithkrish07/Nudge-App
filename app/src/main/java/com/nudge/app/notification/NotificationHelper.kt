package com.nudge.app.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.nudge.app.domain.model.Reminder
import com.nudge.app.domain.model.ReminderType
import com.nudge.app.scheduler.AlarmReceiver
import com.nudge.app.ui.alarm.AlarmActivity

object Channels {
    const val ALARM     = "nudge_alarm"
    const val REMINDER  = "nudge_reminder"
    const val WHISPER   = "nudge_whisper"
    const val POMODORO  = "nudge_pomodoro"
    const val HABIT     = "nudge_habit"
}

object NotificationHelper {

    fun createChannels(context: Context) {
        val nm = context.getSystemService(NotificationManager::class.java)

        listOf(
            NotificationChannel(Channels.ALARM, "Alarms", NotificationManager.IMPORTANCE_MAX).apply {
                description  = "Full-screen alarms and critical reminders"
                enableVibration(true)
                enableLights(true)
            },
            NotificationChannel(Channels.REMINDER, "Reminders", NotificationManager.IMPORTANCE_HIGH).apply {
                description = "Standard reminders with snooze/done actions"
                enableVibration(true)
            },
            NotificationChannel(Channels.WHISPER, "Whispers", NotificationManager.IMPORTANCE_LOW).apply {
                description = "Silent, low-priority nudges"
            },
            NotificationChannel(Channels.POMODORO, "Pomodoro", NotificationManager.IMPORTANCE_DEFAULT).apply {
                description = "Live Pomodoro countdown"
                setSound(null, null)
            },
            NotificationChannel(Channels.HABIT, "Habits", NotificationManager.IMPORTANCE_DEFAULT).apply {
                description = "Daily habit reminders"
            }
        ).forEach { nm.createNotificationChannel(it) }
    }

    /**
     * Shows the appropriate notification for a reminder.
     * Full-screen alarms are handled by AlarmActivity directly.
     */
    fun show(context: Context, reminder: Reminder) {
        val channel = channelFor(reminder.type)
        val notifId = reminder.id.toInt()

        val doneIntent   = actionIntent(context, reminder.id, AlarmReceiver.ACTION_DONE)
        val snooze5Intent = actionIntent(context, reminder.id, AlarmReceiver.ACTION_SNOOZE_5)
        val snooze15Intent = actionIntent(context, reminder.id, AlarmReceiver.ACTION_SNOOZE_15)

        val builder = NotificationCompat.Builder(context, channel)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("${reminder.emoji} ${reminder.title}")
            .setContentText(reminder.description.ifBlank { reminder.type.description })
            .setAutoCancel(true)
            .setPriority(priorityFor(reminder))
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Done", doneIntent)

        if (reminder.snoozeCount < reminder.maxSnoozes) {
            builder.addAction(android.R.drawable.ic_menu_recent_history, "5 min", snooze5Intent)
            builder.addAction(android.R.drawable.ic_menu_recent_history, "15 min", snooze15Intent)
        }

        // Progress bar for escalating reminders
        if (reminder.type == ReminderType.ESCALATING) {
            val progress = (reminder.escalationCount * 100) / reminder.maxEscalations
            builder.setProgress(100, progress, false)
                .setOngoing(true)
                .setContentText("Escalation ${reminder.escalationCount + 1}/${reminder.maxEscalations}")
        }

        if (reminder.type == ReminderType.HABIT) {
            builder.setSubText("🔥 ${reminder.streakCount} day streak")
        }

        NotificationManagerCompat.from(context).notify(notifId, builder.build())
    }

    fun cancel(context: Context, reminderId: Long) {
        NotificationManagerCompat.from(context).cancel(reminderId.toInt())
    }

    private fun actionIntent(context: Context, reminderId: Long, action: String): PendingIntent {
        val intent = Intent(context, AlarmReceiver::class.java).apply {
            this.action = action
            putExtra(AlarmReceiver.EXTRA_REMINDER_ID, reminderId)
        }
        return PendingIntent.getBroadcast(
            context,
            (reminderId * 100 + action.hashCode()).toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun channelFor(type: ReminderType) = when (type) {
        ReminderType.ALARM, ReminderType.ESCALATING -> Channels.ALARM
        ReminderType.WHISPER                         -> Channels.WHISPER
        ReminderType.POMODORO                        -> Channels.POMODORO
        ReminderType.HABIT                           -> Channels.HABIT
        else                                         -> Channels.REMINDER
    }

    private fun priorityFor(reminder: Reminder) = when (reminder.priority) {
        com.nudge.app.domain.model.Priority.CRITICAL -> NotificationCompat.PRIORITY_MAX
        com.nudge.app.domain.model.Priority.HIGH     -> NotificationCompat.PRIORITY_HIGH
        com.nudge.app.domain.model.Priority.MEDIUM   -> NotificationCompat.PRIORITY_DEFAULT
        com.nudge.app.domain.model.Priority.LOW      -> NotificationCompat.PRIORITY_LOW
    }
}
