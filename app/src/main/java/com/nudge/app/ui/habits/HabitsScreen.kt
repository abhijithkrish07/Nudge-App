package com.nudge.app.ui.habits

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import com.nudge.app.data.repository.ReminderRepository
import com.nudge.app.domain.model.Reminder
import com.nudge.app.domain.model.ReminderType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

@HiltViewModel
class HabitsViewModel @Inject constructor(
    private val repository: ReminderRepository
) : ViewModel() {
    val habits: StateFlow<List<Reminder>> = repository.observeHabits()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun markDone(id: Long) = viewModelScope.launch {
        repository.recordHabitCompletion(id)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitsScreen(viewModel: HabitsViewModel = hiltViewModel()) {
    val habits by viewModel.habits.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("🏅 Habits", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->
        if (habits.isEmpty()) {
            Box(Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🌱", fontSize = 64.sp)
                    Spacer(Modifier.height(12.dp))
                    Text("No habits yet", style = MaterialTheme.typography.headlineSmall)
                    Text("Add a Habit reminder to start a streak",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
            }
            return@Scaffold
        }
        LazyColumn(
            modifier       = Modifier.padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(habits, key = { it.id }) { habit ->
                HabitCard(habit = habit, onMarkDone = { viewModel.markDone(habit.id) })
            }
        }
    }
}

@Composable
private fun HabitCard(habit: Reminder, onMarkDone: () -> Unit) {
    Card(
        Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(habit.emoji, fontSize = 28.sp)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(habit.title, fontWeight = FontWeight.Bold)
                    Text(habit.repeatRule.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
                Button(
                    onClick = onMarkDone,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                ) { Text("✓ Done") }
            }

            Spacer(Modifier.height(12.dp))

            // Streak display
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                StreakStat("🔥 Current", "${habit.streakCount} days")
                StreakStat("🏆 Best", "${habit.bestStreak} days")
            }

            Spacer(Modifier.height(12.dp))

            // Mini heatmap — last 28 days
            MiniHeatmap(completedDate = habit.lastCompletedDate)
        }
    }
}

@Composable
private fun StreakStat(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.Bold, fontSize = 20.sp,
            color = MaterialTheme.colorScheme.primary)
        Text(label, style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
    }
}

@Composable
private fun MiniHeatmap(completedDate: String?) {
    // Simplified last-7-days dot display
    val today = java.time.LocalDate.now()
    val lastCompleted = completedDate?.let { java.time.LocalDate.parse(it) }

    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        (6 downTo 0).forEach { daysAgo ->
            val date    = today.minusDays(daysAgo.toLong())
            val isDone  = lastCompleted != null && !date.isAfter(lastCompleted)
            val isToday = daysAgo == 0

            Box(
                Modifier
                    .size(28.dp)
                    .background(
                        when {
                            isDone && isToday -> Color(0xFF4CAF50)
                            isDone           -> Color(0xFF4CAF50).copy(alpha = 0.5f)
                            isToday          -> MaterialTheme.colorScheme.surfaceVariant
                            else             -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                        },
                        shape = MaterialTheme.shapes.extraSmall
                    )
            ) {
                if (isToday) {
                    Text("•", Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        fontSize = 18.sp)
                }
            }
        }
    }
}
