package com.nudge.app.scheduler

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.*
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.util.concurrent.TimeUnit

/**
 * Escalates a reminder's urgency by re-firing it after a delay.
 * Each escalation bumps the volume by 20% until AlarmActivity takes over.
 */
@HiltWorker
class EscalationWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    companion object {
        private const val KEY_REMINDER_ID   = "reminder_id"
        private const val KEY_DELAY_MINUTES = "delay_minutes"

        fun enqueue(context: Context, reminderId: Long, delayMinutes: Int) {
            val data = workDataOf(
                KEY_REMINDER_ID   to reminderId,
                KEY_DELAY_MINUTES to delayMinutes
            )
            val request = OneTimeWorkRequestBuilder<EscalationWorker>()
                .setInitialDelay(delayMinutes.toLong(), TimeUnit.MINUTES)
                .setInputData(data)
                .addTag("escalation_$reminderId")
                .build()

            WorkManager.getInstance(context)
                .enqueueUniqueWork(
                    "escalation_$reminderId",
                    ExistingWorkPolicy.REPLACE,
                    request
                )
        }

        fun cancel(context: Context, reminderId: Long) {
            WorkManager.getInstance(context).cancelUniqueWork("escalation_$reminderId")
        }
    }

    override suspend fun doWork(): Result {
        val reminderId = inputData.getLong(KEY_REMINDER_ID, -1L)
        if (reminderId == -1L) return Result.failure()

        // Trigger the alarm receiver to handle the next escalation step
        val intent = android.content.Intent(applicationContext, AlarmReceiver::class.java).apply {
            action = AlarmReceiver.ACTION_FIRE
            putExtra(AlarmReceiver.EXTRA_REMINDER_ID, reminderId)
        }
        applicationContext.sendBroadcast(intent)

        return Result.success()
    }
}
