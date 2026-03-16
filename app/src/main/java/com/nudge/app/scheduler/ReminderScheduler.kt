package com.nudge.app.scheduler

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.nudge.app.domain.model.Reminder
import com.nudge.app.domain.model.ReminderType
import dagger.hilt.android.qualifiers.ApplicationContext
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.Random
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReminderScheduler @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val alarmManager = context.getSystemService(AlarmManager::class.java)

    fun schedule(reminder: Reminder) {
        val triggerTime = when (reminder.type) {
            ReminderType.FUZZY -> randomTimeInWindow(
                startHour = reminder.fuzzyWindowStartHour,
                endHour   = reminder.fuzzyWindowEndHour
            )
            else -> reminder.triggerTime
        }

        val epochMillis = triggerTime
            .atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

        val pending = buildPendingIntent(reminder.id)

        // setAlarmClock gives the best reliability + shows in the status bar clock icon
        val alarmInfo = AlarmManager.AlarmClockInfo(epochMillis, pending)
        alarmManager.setAlarmClock(alarmInfo, pending)
    }

    fun cancel(reminderId: Long) {
        alarmManager.cancel(buildPendingIntent(reminderId))
    }

    fun rescheduleAll(reminders: List<Reminder>) {
        reminders.forEach { schedule(it) }
    }

    private fun buildPendingIntent(reminderId: Long): PendingIntent {
        val intent = Intent(context, AlarmReceiver::class.java).apply {
            action = AlarmReceiver.ACTION_FIRE
            putExtra(AlarmReceiver.EXTRA_REMINDER_ID, reminderId)
        }
        return PendingIntent.getBroadcast(
            context,
            reminderId.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun randomTimeInWindow(startHour: Int, endHour: Int): LocalDateTime {
        val now = LocalDateTime.now()
        val start = now.withHour(startHour).withMinute(0).withSecond(0)
        val end   = now.withHour(endHour).withMinute(0).withSecond(0)
        val range = java.time.Duration.between(start, end).seconds
        val offset = (Random().nextLong() % range).let { if (it < 0) it + range else it }
        return start.plusSeconds(offset)
    }
}
