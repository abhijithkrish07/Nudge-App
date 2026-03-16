package com.nudge.app.ui.stats

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nudge.app.data.repository.ReminderRepository
import com.nudge.app.domain.model.Reminder
import com.nudge.app.domain.model.ReminderStatus
import com.nudge.app.domain.model.ReminderType
import com.nudge.app.ui.home.typeColor
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StatsUiState(
    val activeCount: Int    = 0,
    val completedCount: Int = 0,
    val typeBreakdown: Map<ReminderType, Int> = emptyMap(),
    val recentCompleted: List<Reminder> = emptyList()
)

@HiltViewModel
class StatsViewModel @Inject constructor(
    private val repository: ReminderRepository
) : ViewModel() {

    val state: StateFlow<StatsUiState> = combine(
        repository.observeActive(),
        repository.observeCompleted()
    ) { active, completed ->
        StatsUiState(
            activeCount     = active.size,
            completedCount  = completed.size,
            typeBreakdown   = (active + completed)
                                .groupBy { it.type }
                                .mapValues { (_, v) -> v.size },
            recentCompleted = completed.take(5)
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), StatsUiState())
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsScreen(viewModel: StatsViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("📊 Stats", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Overview cards
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("Active", state.activeCount.toString(), "🔔", Modifier.weight(1f))
                StatCard("Completed", state.completedCount.toString(), "✅", Modifier.weight(1f))
                val total = state.activeCount + state.completedCount
                val rate = if (total > 0) (state.completedCount * 100 / total) else 0
                StatCard("Rate", "$rate%", "📈", Modifier.weight(1f))
            }

            // Type breakdown
            if (state.typeBreakdown.isNotEmpty()) {
                Text("By type", style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary)
                Card(colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        val maxCount = state.typeBreakdown.values.maxOrNull() ?: 1
                        state.typeBreakdown.entries
                            .sortedByDescending { it.value }
                            .forEach { (type, count) ->
                                TypeBar(type = type, count = count, max = maxCount)
                            }
                    }
                }
            }

            // Recent completions
            if (state.recentCompleted.isNotEmpty()) {
                Text("Recent completions", style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary)
                state.recentCompleted.forEach { r ->
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(r.emoji, fontSize = 20.sp)
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(r.title, fontWeight = FontWeight.Medium)
                            r.completedAt?.let {
                                Text(
                                    it.format(java.time.format.DateTimeFormatter.ofPattern("d MMM, HH:mm")),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                )
                            }
                        }
                        Text("✅", fontSize = 16.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, icon: String, modifier: Modifier) {
    Card(
        modifier = modifier,
        colors   = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(icon, fontSize = 24.sp)
            Text(value, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Text(label, style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
    }
}

@Composable
private fun TypeBar(type: ReminderType, count: Int, max: Int) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("${type.emoji} ${type.label}",
            Modifier.width(120.dp),
            style = MaterialTheme.typography.bodySmall)
        Box(
            Modifier
                .weight(1f)
                .height(12.dp)
                .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
                    MaterialTheme.shapes.small)
        ) {
            Box(
                Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(count.toFloat() / max)
                    .background(typeColor(type), MaterialTheme.shapes.small)
            )
        }
        Spacer(Modifier.width(8.dp))
        Text("$count",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            color = typeColor(type))
    }
}
