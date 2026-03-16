package com.nudge.app.scheduler

import android.app.*
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.nudge.app.notification.Channels
import com.nudge.app.ui.MainActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import java.util.concurrent.TimeUnit

/**
 * Foreground service that drives Pomodoro sessions.
 * Shows a live countdown in the notification bar, cycling work → break → work.
 */
@AndroidEntryPoint
class PomodoroService : Service() {

    companion object {
        const val ACTION_START  = "com.nudge.app.POMODORO_START"
        const val ACTION_PAUSE  = "com.nudge.app.POMODORO_PAUSE"
        const val ACTION_STOP   = "com.nudge.app.POMODORO_STOP"
        const val EXTRA_WORK_MINS  = "work_mins"
        const val EXTRA_BREAK_MINS = "break_mins"
        const val EXTRA_CYCLES     = "cycles"
        const val NOTIF_ID = 9999
    }

    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())
    private var timerJob: Job? = null

    private var workMinutes  = 25
    private var breakMinutes = 5
    private var totalCycles  = 4

    private var currentCycle   = 1
    private var isBreak        = false
    private var isPaused       = false
    private var remainingSeconds = 0

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> {
                workMinutes  = intent.getIntExtra(EXTRA_WORK_MINS, 25)
                breakMinutes = intent.getIntExtra(EXTRA_BREAK_MINS, 5)
                totalCycles  = intent.getIntExtra(EXTRA_CYCLES, 4)
                remainingSeconds = workMinutes * 60
                startForeground(NOTIF_ID, buildNotification())
                startTick()
            }
            ACTION_PAUSE -> { isPaused = !isPaused }
            ACTION_STOP  -> stopSelf()
        }
        return START_NOT_STICKY
    }

    private fun startTick() {
        timerJob?.cancel()
        timerJob = scope.launch {
            while (remainingSeconds > 0) {
                if (!isPaused) {
                    delay(1_000)
                    remainingSeconds--
                    updateNotification()
                } else {
                    delay(500)
                }
            }
            onPhaseComplete()
        }
    }

    private fun onPhaseComplete() {
        if (!isBreak) {
            // Work phase done → start break
            isBreak = true
            remainingSeconds = breakMinutes * 60
            startTick()
        } else {
            // Break done → next cycle or finish
            isBreak = false
            currentCycle++
            if (currentCycle > totalCycles) {
                // All cycles complete — stop service
                stopSelf()
            } else {
                remainingSeconds = workMinutes * 60
                startTick()
            }
        }
    }

    private fun buildNotification(): android.app.Notification {
        val phase   = if (isBreak) "☕ Break" else "🍅 Focus"
        val elapsed = formatTime(remainingSeconds)
        val cycleLabel = "Cycle $currentCycle/$totalCycles"

        val pauseIntent = PendingIntent.getService(
            this, 0,
            Intent(this, PomodoroService::class.java).apply { action = ACTION_PAUSE },
            PendingIntent.FLAG_IMMUTABLE
        )
        val stopIntent = PendingIntent.getService(
            this, 1,
            Intent(this, PomodoroService::class.java).apply { action = ACTION_STOP },
            PendingIntent.FLAG_IMMUTABLE
        )
        val openIntent = PendingIntent.getActivity(
            this, 0,
            Intent(this, MainActivity::class.java).apply { putExtra("nav_target", "pomodoro") },
            PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, Channels.POMODORO)
            .setSmallIcon(android.R.drawable.ic_menu_recent_history)
            .setContentTitle("$phase  •  $cycleLabel")
            .setContentText("⏱ $elapsed remaining")
            .setOngoing(true)
            .setSilent(true)
            .setContentIntent(openIntent)
            .addAction(android.R.drawable.ic_media_pause, if (isPaused) "Resume" else "Pause", pauseIntent)
            .addAction(android.R.drawable.ic_delete, "Stop", stopIntent)
            .setProgress(totalDurationSeconds(), totalDurationSeconds() - remainingSeconds, false)
            .build()
    }

    private fun updateNotification() {
        val nm = getSystemService(NotificationManager::class.java)
        nm.notify(NOTIF_ID, buildNotification())
    }

    private fun totalDurationSeconds() =
        (if (isBreak) breakMinutes else workMinutes) * 60

    private fun formatTime(seconds: Int): String {
        val m = seconds / 60
        val s = seconds % 60
        return "%02d:%02d".format(m, s)
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }
}
