package com.nudge.app.ui.home

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import com.nudge.app.domain.model.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onAddReminder: () -> Unit,
    onEditReminder: (Long) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Nudge", fontWeight = FontWeight.Bold, fontSize = 24.sp)
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick     = onAddReminder,
                icon        = { Icon(Icons.Default.Add, "Add") },
                text        = { Text("New Reminder") },
                containerColor = MaterialTheme.colorScheme.primary
            )
        }
    ) { padding ->
        if (state.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        val allEmpty = state.today.isEmpty() && state.tomorrow.isEmpty() && state.upcoming.isEmpty()
        if (allEmpty) {
            EmptyState(Modifier.padding(padding))
            return@Scaffold
        }

        LazyColumn(
            modifier            = Modifier.padding(padding),
            contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            reminderSection("Today ☀️", state.today, viewModel, onEditReminder)
            reminderSection("Tomorrow 🌅", state.tomorrow, viewModel, onEditReminder)
            reminderSection("Upcoming 📅", state.upcoming, viewModel, onEditReminder)
        }
    }
}

private fun LazyListScope.reminderSection(
    title: String,
    reminders: List<Reminder>,
    viewModel: HomeViewModel,
    onEdit: (Long) -> Unit
) {
    if (reminders.isEmpty()) return
    item {
        Text(
            text  = title,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(vertical = 6.dp)
        )
    }
    items(reminders, key = { it.id }) { reminder ->
        ReminderCard(
            reminder  = reminder,
            onDone    = { viewModel.markDone(reminder) },
            onSnooze  = { mins -> viewModel.snooze(reminder, mins) },
            onEdit    = { onEdit(reminder.id) },
            onDelete  = { viewModel.delete(reminder) }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReminderCard(
    reminder: Reminder,
    onDone: () -> Unit,
    onSnooze: (Int) -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var showSnoozeMenu by remember { mutableStateOf(false) }
    val typeColor = typeColor(reminder.type)

    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = MaterialTheme.shapes.medium,
        colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border    = BorderStroke(1.dp, typeColor.copy(alpha = 0.4f))
    ) {
        Row(
            modifier        = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left accent bar
            Box(
                Modifier
                    .width(4.dp)
                    .height(56.dp)
                    .background(typeColor, MaterialTheme.shapes.small)
            )
            Spacer(Modifier.width(12.dp))

            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(reminder.emoji, fontSize = 20.sp)
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text       = reminder.title,
                        fontWeight = FontWeight.SemiBold,
                        maxLines   = 1,
                        overflow   = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.weight(1f))
                    // Priority badge
                    Text(reminder.priority.emoji, fontSize = 14.sp)
                }
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text  = "${reminder.type.emoji} ${reminder.type.label}",
                        style = MaterialTheme.typography.labelSmall,
                        color = typeColor
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text  = "⏱ ${reminder.timeUntilLabel()}",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (reminder.isOverdue())
                                    MaterialTheme.colorScheme.error
                                else
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    if (reminder.type == ReminderType.HABIT && reminder.streakCount > 0) {
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text  = "🔥 ${reminder.streakCount}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFFF6B35)
                        )
                    }
                }
                if (reminder.challenge != DismissChallenge.NONE) {
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text  = "${reminder.challenge.emoji} ${reminder.challenge.label} to dismiss",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            }

            Spacer(Modifier.width(8.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(onClick = onDone) {
                    Icon(Icons.Default.CheckCircle, "Done", tint = MaterialTheme.colorScheme.secondary)
                }
                Box {
                    IconButton(onClick = { showSnoozeMenu = true }) {
                        Icon(Icons.Default.Snooze, "Snooze", tint = MaterialTheme.colorScheme.tertiary)
                    }
                    DropdownMenu(
                        expanded         = showSnoozeMenu,
                        onDismissRequest = { showSnoozeMenu = false }
                    ) {
                        listOf(5, 10, 15, 30, 60).forEach { mins ->
                            DropdownMenuItem(
                                text    = { Text("$mins min") },
                                onClick = { onSnooze(mins); showSnoozeMenu = false }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyState(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("🎉", fontSize = 64.sp)
            Spacer(Modifier.height(16.dp))
            Text("All clear!", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            Text(
                "Tap + to add a reminder",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}

fun typeColor(type: ReminderType) = when (type) {
    ReminderType.ALARM       -> Color(0xFFFF6B6B)
    ReminderType.ESCALATING  -> Color(0xFFFF8C42)
    ReminderType.POMODORO    -> Color(0xFFFF6347)
    ReminderType.HABIT       -> Color(0xFF4CAF50)
    ReminderType.FUZZY       -> Color(0xFF9C27B0)
    ReminderType.WHISPER     -> Color(0xFF607D8B)
    ReminderType.NOTIFICATION -> Color(0xFF2196F3)
}
