package com.nudge.app.ui.challenge

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import kotlin.math.abs
import kotlin.math.sqrt
import kotlin.random.Random

/** The challenge screen is pushed on top of the alarm screen when a challenge is set. */
@Composable
fun ChallengeScreen(
    challengeType: com.nudge.app.domain.model.DismissChallenge,
    customPhrase: String = "",
    priority: com.nudge.app.domain.model.Priority = com.nudge.app.domain.model.Priority.MEDIUM,
    onChallengeComplete: () -> Unit
) {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color(0xFF0D0D0D)),
        contentAlignment = Alignment.Center
    ) {
        when (challengeType) {
            com.nudge.app.domain.model.DismissChallenge.NONE -> {
                onChallengeComplete()
            }
            com.nudge.app.domain.model.DismissChallenge.MATH -> {
                MathChallenge(priority = priority, onSolved = onChallengeComplete)
            }
            com.nudge.app.domain.model.DismissChallenge.SHAKE -> {
                ShakeChallenge(onSolved = onChallengeComplete)
            }
            com.nudge.app.domain.model.DismissChallenge.TYPED_PHRASE -> {
                TypedPhraseChallenge(phrase = customPhrase, onSolved = onChallengeComplete)
            }
            com.nudge.app.domain.model.DismissChallenge.PHOTO_PROOF -> {
                PhotoProofChallenge(onSolved = onChallengeComplete)
            }
        }
    }
}

// ── Math Challenge ────────────────────────────────────────────────────────────

@Composable
private fun MathChallenge(
    priority: com.nudge.app.domain.model.Priority,
    onSolved: () -> Unit
) {
    val difficulty = when (priority) {
        com.nudge.app.domain.model.Priority.LOW      -> 1
        com.nudge.app.domain.model.Priority.MEDIUM   -> 2
        com.nudge.app.domain.model.Priority.HIGH     -> 3
        com.nudge.app.domain.model.Priority.CRITICAL -> 4
    }

    var answer by remember { mutableStateOf("") }
    var isWrong by remember { mutableStateOf(false) }
    var wrongCount by remember { mutableStateOf(0) }

    val (question, correctAnswer) = remember { generateMathQuestion(difficulty) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp),
        modifier = Modifier.padding(32.dp)
    ) {
        Text("🧮", fontSize = 48.sp)
        Text(
            "Solve to dismiss",
            color = Color.White.copy(alpha = 0.7f),
            style = MaterialTheme.typography.labelLarge
        )
        Text(
            text       = question,
            fontSize   = 36.sp,
            fontWeight = FontWeight.Bold,
            color      = Color.White,
            textAlign  = TextAlign.Center
        )
        AnimatedVisibility(visible = isWrong) {
            Text("❌ Wrong!  Try again ($wrongCount attempts)",
                color = Color(0xFFFF6B6B),
                style = MaterialTheme.typography.labelMedium)
        }
        OutlinedTextField(
            value         = answer,
            onValueChange = { answer = it.filter { c -> c.isDigit() || c == '-' } },
            label         = { Text("Your answer") },
            colors        = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = if (isWrong) Color(0xFFFF6B6B) else MaterialTheme.colorScheme.primary
            ),
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                keyboardType = androidx.compose.ui.text.input.KeyboardType.NumberPassword
            )
        )
        Button(
            onClick = {
                if (answer.trim() == correctAnswer.toString()) {
                    onSolved()
                } else {
                    isWrong = true
                    wrongCount++
                    answer = ""
                }
            },
            enabled = answer.isNotBlank()
        ) {
            Text("Submit ✓")
        }
    }
}

private fun generateMathQuestion(difficulty: Int): Pair<String, Int> {
    val a = Random.nextInt(5, 10 + difficulty * 15)
    val b = Random.nextInt(2, 5 + difficulty * 10)
    return when (difficulty) {
        1    -> "$a + $b = ?" to (a + b)
        2    -> {
            val op = listOf("+", "-", "×").random()
            when (op) {
                "+"  -> "$a + $b = ?" to (a + b)
                "-"  -> "$a - $b = ?" to (a - b)
                else -> "$a × $b = ?" to (a * b)
            }
        }
        3    -> {
            val c = Random.nextInt(2, 10)
            "($a + $b) × $c = ?" to ((a + b) * c)
        }
        else -> {
            val c = Random.nextInt(2, 8)
            val d = Random.nextInt(10, 50)
            "$a × $b + $c × $d = ?" to (a * b + c * d)
        }
    }
}

// ── Shake Challenge ───────────────────────────────────────────────────────────

@Composable
private fun ShakeChallenge(onSolved: () -> Unit, requiredShakes: Int = 10) {
    val context = LocalContext.current
    var shakeCount by remember { mutableStateOf(0) }

    DisposableEffect(Unit) {
        val sensorManager = context.getSystemService(SensorManager::class.java)
        val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        var lastUpdate = 0L
        var lastX = 0f; var lastY = 0f; var lastZ = 0f

        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                val now = System.currentTimeMillis()
                if (now - lastUpdate < 100) return
                val diffTime = now - lastUpdate
                lastUpdate = now
                val x = event.values[0]; val y = event.values[1]; val z = event.values[2]
                val speed = abs(x + y + z - lastX - lastY - lastZ) / diffTime * 10_000
                if (speed > 800) shakeCount++
                lastX = x; lastY = y; lastZ = z
            }
            override fun onAccuracyChanged(s: Sensor, a: Int) {}
        }

        sensorManager.registerListener(listener, accelerometer, SensorManager.SENSOR_DELAY_UI)
        onDispose { sensorManager.unregisterListener(listener) }
    }

    LaunchedEffect(shakeCount) {
        if (shakeCount >= requiredShakes) onSolved()
    }

    val progress = (shakeCount.toFloat() / requiredShakes).coerceIn(0f, 1f)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(32.dp)
    ) {
        Text("📳", fontSize = 64.sp)
        Text("Shake to dismiss!", color = Color.White,
            fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("$shakeCount / $requiredShakes shakes",
            color = Color.White.copy(alpha = 0.7f))
        CircularProgressIndicator(
            progress       = { progress },
            modifier       = Modifier.size(80.dp),
            strokeWidth    = 8.dp,
            color          = Color(0xFF4ECDC4)
        )
    }
}

// ── Typed Phrase Challenge ────────────────────────────────────────────────────

@Composable
private fun TypedPhraseChallenge(phrase: String, onSolved: () -> Unit) {
    var input by remember { mutableStateOf("") }
    val isCorrect = input.trim().equals(phrase.trim(), ignoreCase = false)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp),
        modifier = Modifier.padding(32.dp)
    ) {
        Text("⌨️", fontSize = 48.sp)
        Text("Type this phrase to dismiss:",
            color = Color.White.copy(alpha = 0.7f),
            style = MaterialTheme.typography.labelLarge)
        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A2E))) {
            Text(
                text     = "\"$phrase\"",
                color    = Color(0xFFFFE66D),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp),
                textAlign = TextAlign.Center
            )
        }
        OutlinedTextField(
            value         = input,
            onValueChange = { input = it },
            label         = { Text("Type here…") },
            colors        = OutlinedTextFieldDefaults.colors(
                focusedTextColor   = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = if (isCorrect) Color(0xFF4CAF50)
                                     else MaterialTheme.colorScheme.primary
            )
        )
        Button(
            onClick  = { if (isCorrect) onSolved() },
            enabled  = input.isNotBlank(),
            colors   = ButtonDefaults.buttonColors(
                containerColor = if (isCorrect) Color(0xFF4CAF50) else MaterialTheme.colorScheme.primary
            )
        ) {
            Text(if (isCorrect) "✓ Perfect!" else "Submit")
        }
    }
}

// ── Photo Proof Challenge ─────────────────────────────────────────────────────

@Composable
private fun PhotoProofChallenge(onSolved: () -> Unit) {
    // In a full implementation this would launch CameraX / camera intent
    // For now shows the UI with a mock capture button
    var captured by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(32.dp)
    ) {
        Text("📸", fontSize = 64.sp)
        Text("Take a photo as proof!", color = Color.White,
            fontSize = 22.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Text("Snap a photo showing you completed the task.",
            color = Color.White.copy(alpha = 0.7f),
            textAlign = TextAlign.Center)

        if (!captured) {
            Button(
                onClick = { captured = true },
                colors  = ButtonDefaults.buttonColors(containerColor = Color(0xFF9C27B0))
            ) {
                Text("📷  Open Camera")
            }
        } else {
            // Placeholder "photo taken" state
            Box(
                Modifier
                    .size(200.dp)
                    .background(Color(0xFF1A1A2E), MaterialTheme.shapes.medium),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("✅", fontSize = 48.sp)
                    Text("Photo captured!", color = Color(0xFF4CAF50),
                        fontWeight = FontWeight.Bold)
                }
            }
            Button(onClick = onSolved) {
                Text("Confirm & Dismiss")
            }
        }
    }
}
