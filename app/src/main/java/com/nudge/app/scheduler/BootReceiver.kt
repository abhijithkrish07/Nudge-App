package com.nudge.app.scheduler

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.nudge.app.data.repository.ReminderRepository
import com.nudge.app.domain.model.ReminderStatus
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import javax.inject.Inject

/**
 * Re-schedules all active reminders after a device reboot,
 * since AlarmManager alarms do not survive reboots.
 */
@AndroidEntryPoint
class BootReceiver : BroadcastReceiver() {

    @Inject lateinit var repository: ReminderRepository
    @Inject lateinit var scheduler: ReminderScheduler

    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return

        scope.launch {
            // Collect active reminders once and reschedule
            repository.observeActive().collect { reminders ->
                val active = reminders.filter { it.status == ReminderStatus.ACTIVE }
                scheduler.rescheduleAll(active)
                // Cancel collection after first emission
                return@collect
            }
        }
    }
}
