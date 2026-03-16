package com.nudge.app.ui.pomodoro

import android.content.Intent
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.nudge.app.scheduler.PomodoroService

@Composable
fun PomodoroScreen() {
    val context = LocalContext.current
    var workMins   by remember { mutableIntStateOf(25) }
    var breakMins  by remember { mutableIntStateOf(5) }
    var cycles     by remember { mutableIntStateOf(4) }
    var running    by remember { mutableStateOf(false) }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text("🍅 Pomodoro", style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold)

        // Animated ring display
        PomodoroRing(progress = if (running) 0.6f else 0f, isBreak = false)

        // Config sliders (only when not running)
        if (!running) {
            PomodoroSlider("🍅 Work", workMins, 5..90) { workMins = it }
            PomodoroSlider("☕ Break", breakMins, 1..30) { breakMins = it }
            PomodoroSlider("🔄 Cycles", cycles, 1..8)  { cycles = it }
        }

        // Start / Stop
        Button(
            onClick = {
                if (!running) {
                    running = true
                    val intent = Intent(context, PomodoroService::class.java).apply {
                        action = PomodoroService.ACTION_START
                        putExtra(PomodoroService.EXTRA_WORK_MINS, workMins)
                        putExtra(PomodoroService.EXTRA_BREAK_MINS, breakMins)
                        putExtra(PomodoroService.EXTRA_CYCLES, cycles)
                    }
                    context.startForegroundService(intent)
                } else {
                    running = false
                    val intent = Intent(context, PomodoroService::class.java).apply {
                        action = PomodoroService.ACTION_STOP
                    }
                    context.startService(intent)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors   = ButtonDefaults.buttonColors(
                containerColor = if (running) Color(0xFFE53935) else Color(0xFFFF6347)
            )
        ) {
            Text(if (running) "⏹ Stop Session" else "▶ Start Focus Session",
                fontSize = 16.sp)
        }

        if (running) {
            Text(
                "Session running in notification bar",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            OutlinedButton(
                onClick = {
                    context.startService(
                        Intent(context, PomodoroService::class.java).apply {
                            action = PomodoroService.ACTION_PAUSE
                        }
                    )
                }
            ) { Text("⏸ Pause / Resume") }
        }

        // Tips card
        Card(colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("🧠 Pomodoro tips", fontWeight = FontWeight.SemiBold)
                listOf(
                    "Work in focused $workMins-min sprints",
                    "Take a ${breakMins}-min break after each sprint",
                    "After $cycles cycles, take a long 20-30 min break",
                    "Put your phone face down during work phase"
                ).forEach { tip ->
                    Text("• $tip", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                }
            }
        }
    }
}

@Composable
private fun PomodoroRing(progress: Float, isBreak: Boolean) {
    val animatedProgress by animateFloatAsState(
        targetValue  = progress,
        animationSpec = tween(800),
        label        = "ring"
    )
    val ringColor = if (isBreak) Color(0xFF4ECDC4) else Color(0xFFFF6347)

    Box(
        Modifier.size(200.dp),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.Canvas(Modifier.fillMaxSize()) {
            drawArc(
                color       = ringColor.copy(alpha = 0.15f),
                startAngle  = -90f,
                sweepAngle  = 360f,
                useCenter   = false,
                style       = Stroke(width = 16.dp.toPx(), cap = StrokeCap.Round)
            )
            drawArc(
                color       = ringColor,
                startAngle  = -90f,
                sweepAngle  = 360f * animatedProgress,
                useCenter   = false,
                style       = Stroke(width = 16.dp.toPx(), cap = StrokeCap.Round)
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(if (isBreak) "☕" else "🍅", fontSize = 36.sp)
            Text(if (isBreak) "Break" else "Focus",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
private fun PomodoroSlider(label: String, value: Int, range: IntRange, onValueChange: (Int) -> Unit) {
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text("$value${if (label.contains("Cycles")) "×" else " min"}",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary)
        }
        Slider(
            value         = value.toFloat(),
            onValueChange = { onValueChange(it.toInt()) },
            valueRange    = range.first.toFloat()..range.last.toFloat(),
            steps         = range.last - range.first - 1
        )
    }
}
