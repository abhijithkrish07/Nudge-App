package com.nudge.app.ui.alarm

import android.app.KeyguardManager
import android.media.RingtoneManager
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.nudge.app.data.repository.ReminderRepository
import com.nudge.app.domain.model.Reminder
import com.nudge.app.scheduler.AlarmReceiver
import com.nudge.app.ui.theme.NudgeTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import javax.inject.Inject

@AndroidEntryPoint
class AlarmActivity : ComponentActivity() {

    @Inject lateinit var repository: ReminderRepository

    private var ringtone: android.media.Ringtone? = null
    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Unlock and wake screen
        @Suppress("DEPRECATION")
        window.addFlags(
            WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON or
            WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD or
            WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
            WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON
        )

        val reminderId = intent.getLongExtra(AlarmReceiver.EXTRA_REMINDER_ID, -1L)

        scope.launch {
            val reminder = repository.getById(reminderId)
            if (reminder == null) { finish(); return@launch }

            // Start ringtone
            startRingtone(reminder)

            setContent {
                NudgeTheme {
                    AlarmScreen(
                        reminder = reminder,
                        onDismiss = {
                            scope.launch {
                                stopRingtone()
                                // Broadcast done action to AlarmReceiver (handles DB + scheduling)
                                val i = android.content.Intent(
                                    this@AlarmActivity, AlarmReceiver::class.java
                                ).apply {
                                    action = AlarmReceiver.ACTION_DONE
                                    putExtra(AlarmReceiver.EXTRA_REMINDER_ID, reminderId)
                                }
                                sendBroadcast(i)
                                finish()
                            }
                        },
                        onSnooze = { mins ->
                            scope.launch {
                                stopRingtone()
                                val i = android.content.Intent(
                                    this@AlarmActivity, AlarmReceiver::class.java
                                ).apply {
                                    action = if (mins <= 5) AlarmReceiver.ACTION_SNOOZE_5
                                             else AlarmReceiver.ACTION_SNOOZE_15
                                    putExtra(AlarmReceiver.EXTRA_REMINDER_ID, reminderId)
                                }
                                sendBroadcast(i)
                                finish()
                            }
                        }
                    )
                }
            }
        }
    }

    private fun startRingtone(reminder: Reminder) {
        val uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
        ringtone = RingtoneManager.getRingtone(this, uri)
        ringtone?.isLooping = true
        ringtone?.play()
    }

    private fun stopRingtone() {
        ringtone?.stop()
        ringtone = null
    }

    override fun onDestroy() {
        stopRingtone()
        scope.cancel()
        super.onDestroy()
    }
}

@Composable
private fun AlarmScreen(
    reminder: Reminder,
    onDismiss: () -> Unit,
    onSnooze: (Int) -> Unit
) {
    // Pulsing animation for the alarm circle
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue  = 1.10f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Box(
        Modifier
            .fillMaxSize()
            .background(Color(0xFF0D0D0D)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Pulsing emoji circle
            Box(
                Modifier
                    .scale(scale)
                    .size(160.dp)
                    .background(Color(0xFFFF6B6B).copy(alpha = 0.2f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(reminder.emoji, fontSize = 64.sp)
            }

            Text(
                text       = reminder.title,
                fontSize   = 28.sp,
                fontWeight = FontWeight.Bold,
                color      = Color.White,
                textAlign  = TextAlign.Center,
                modifier   = Modifier.padding(horizontal = 32.dp)
            )

            if (reminder.description.isNotBlank()) {
                Text(
                    text  = reminder.description,
                    color = Color.White.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center,
                    modifier  = Modifier.padding(horizontal = 32.dp)
                )
            }

            Text(
                text  = "${reminder.type.emoji} ${reminder.type.label}  •  ${reminder.priority.emoji} ${reminder.priority.label}",
                color = Color(0xFFFF6B6B),
                style = MaterialTheme.typography.labelMedium
            )

            Spacer(Modifier.height(16.dp))

            // Dismiss button
            Button(
                onClick = onDismiss,
                modifier = Modifier.size(80.dp),
                shape    = CircleShape,
                colors   = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
            ) {
                Icon(Icons.Default.Check, "Dismiss", Modifier.size(32.dp))
            }

            // Snooze options (hidden after max snoozes)
            if (reminder.snoozeCount < reminder.maxSnoozes) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(
                        onClick = { onSnooze(5) },
                        colors  = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                    ) { Text("💤 5 min") }
                    OutlinedButton(
                        onClick = { onSnooze(15) },
                        colors  = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                    ) { Text("💤 15 min") }
                }
            } else {
                Text(
                    "No more snoozes! 😤",
                    color = Color(0xFFFF6B35),
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}
