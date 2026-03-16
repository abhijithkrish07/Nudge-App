package com.nudge.app.ui.add

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import com.nudge.app.domain.model.*
import com.nudge.app.ui.home.typeColor
import java.time.format.DateTimeFormatter
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.platform.LocalDensity
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddReminderScreen(
    reminderId: Long = -1L,
    onSaved: () -> Unit,
    onBack: () -> Unit,
    viewModel: AddReminderViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(reminderId) { viewModel.loadExisting(reminderId) }

    val steps = listOf("What", "When", "How", "Challenge", "Confirm")

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(steps[state.currentStep], fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = {
                        if (state.currentStep > 0) viewModel.update { copy(currentStep = currentStep - 1) }
                        else onBack()
                    }) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        },
        bottomBar = {
            Column(Modifier.navigationBarsPadding().padding(16.dp)) {
                // Step indicator
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    steps.forEachIndexed { i, _ ->
                        Box(
                            Modifier
                                .size(if (i == state.currentStep) 10.dp else 6.dp)
                                .background(
                                    if (i <= state.currentStep) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.outline,
                                    shape = MaterialTheme.shapes.small
                                )
                        )
                        if (i < steps.size - 1) Spacer(Modifier.width(6.dp))
                    }
                }
                Spacer(Modifier.height(12.dp))
                Button(
                    modifier  = Modifier.fillMaxWidth(),
                    enabled   = if (state.currentStep == 0) viewModel.isValid else true,
                    onClick   = {
                        if (state.currentStep < steps.size - 1) {
                            viewModel.update { copy(currentStep = currentStep + 1) }
                        } else {
                            viewModel.save { onSaved() }
                        }
                    }
                ) {
                    Text(if (state.currentStep == steps.size - 1) "Save Reminder ✨" else "Next →")
                }
            }
        }
    ) { padding ->
        AnimatedContent(
            targetState     = state.currentStep,
            transitionSpec  = {
                slideInHorizontally { it } + fadeIn() togetherWith
                slideOutHorizontally { -it } + fadeOut()
            },
            modifier        = Modifier.padding(padding)
        ) { step ->
            when (step) {
                0 -> StepWhat(state, viewModel)
                1 -> StepWhen(state, viewModel)
                2 -> StepHow(state, viewModel)
                3 -> StepChallenge(state, viewModel)
                4 -> StepConfirm(state)
            }
        }
    }
}

@Composable
private fun StepWhat(state: AddReminderState, vm: AddReminderViewModel) {
    val emojiOrder by vm.emojiOrder.collectAsState()

    val emojiSuggestions = mapOf(
        "🔔" to "Daily reminder",
        "📅" to "Schedule appointment",
        "💊" to "Take medication",
        "💧" to "Drink water",
        "🏃" to "Go for a run",
        "📚" to "Read a book",
        "🧘" to "Meditate",
        "🛒" to "Go grocery shopping",
        "💪" to "Work out",
        "🎯" to "Work on my goal",
        "🍅" to "Pomodoro session",
        "🌿" to "Take a break",
        "☕" to "Coffee break",
        "🎸" to "Practice guitar",
        "✉️" to "Reply to emails",
        "💡" to "Review ideas",
        "🤝" to "Attend meeting",
        "🌙" to "Wind down for bed"
    )
    val titlePlaceholder = emojiSuggestions[state.emoji] ?: "e.g. Take medication 💊"

    // Drag-to-reorder state
    var draggingEmoji by remember { mutableStateOf<String?>(null) }
    var dragOffset    by remember { mutableStateOf(Offset.Zero) }
    var itemSizePx    by remember { mutableStateOf(0) }
    val itemWindowPos  = remember { HashMap<String, Offset>() }
    var containerWindowPos by remember { mutableStateOf(Offset.Zero) }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState(), enabled = draggingEmoji == null)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("What do you want to be reminded of?",
            style = MaterialTheme.typography.titleMedium)

        // Emoji picker header
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text("Pick an emoji", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary)
            Text("Long-press to reorder", style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .onGloballyPositioned { containerWindowPos = it.positionInWindow() }
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(6),
                modifier = Modifier.fillMaxSize(),
                userScrollEnabled = false
            ) {
                items(emojiOrder, key = { it }) { emoji ->
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .aspectRatio(1f)
                            .onGloballyPositioned { coords ->
                                itemWindowPos[emoji] = coords.positionInWindow()
                                if (itemSizePx == 0) itemSizePx = coords.size.width
                            }
                            .pointerInput(emoji) {
                                detectDragGesturesAfterLongPress(
                                    onDragStart = {
                                        draggingEmoji = emoji
                                        dragOffset = Offset.Zero
                                    },
                                    onDrag = { change, amount ->
                                        change.consume()
                                        dragOffset += amount
                                    },
                                    onDragEnd = {
                                        val dragging = draggingEmoji
                                        if (dragging != null && itemSizePx > 0) {
                                            val startPos = itemWindowPos[dragging]
                                            if (startPos != null) {
                                                val centerPos = startPos + dragOffset +
                                                    Offset(itemSizePx / 2f, itemSizePx / 2f)
                                                val targetEmoji = itemWindowPos.entries
                                                    .minByOrNull { (_, pos) ->
                                                        val cx = pos.x + itemSizePx / 2f
                                                        val cy = pos.y + itemSizePx / 2f
                                                        (cx - centerPos.x) * (cx - centerPos.x) +
                                                            (cy - centerPos.y) * (cy - centerPos.y)
                                                    }?.key
                                                val currentOrder = vm.emojiOrder.value
                                                val fromIdx = currentOrder.indexOf(dragging)
                                                val toIdx   = targetEmoji
                                                    ?.let { currentOrder.indexOf(it) }
                                                    ?: fromIdx
                                                if (fromIdx >= 0 && toIdx >= 0 && fromIdx != toIdx) {
                                                    vm.reorderEmoji(fromIdx, toIdx)
                                                }
                                            }
                                        }
                                        draggingEmoji = null
                                        dragOffset = Offset.Zero
                                    },
                                    onDragCancel = {
                                        draggingEmoji = null
                                        dragOffset = Offset.Zero
                                    }
                                )
                            }
                            .clickable { vm.update { copy(emoji = emoji) } }
                            .alpha(if (draggingEmoji == emoji) 0.3f else 1f)
                            .background(
                                if (state.emoji == emoji) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                                else Color.Transparent,
                                MaterialTheme.shapes.small
                            )
                    ) {
                        Text(emoji, fontSize = 22.sp)
                    }
                }
            }

            // Floating ghost that follows the finger
            val dragging  = draggingEmoji
            val startPos  = if (dragging != null) itemWindowPos[dragging] else null
            if (dragging != null && startPos != null && itemSizePx > 0) {
                val localPos = startPos - containerWindowPos + dragOffset
                val sizeDp   = with(LocalDensity.current) { itemSizePx.toDp() }
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .offset { IntOffset(localPos.x.roundToInt(), localPos.y.roundToInt()) }
                        .size(sizeDp)
                        .shadow(8.dp, MaterialTheme.shapes.small)
                        .background(MaterialTheme.colorScheme.primaryContainer, MaterialTheme.shapes.small)
                ) {
                    Text(dragging, fontSize = 26.sp)
                }
            }
        }

        OutlinedTextField(
            value         = state.title,
            onValueChange = { vm.update { copy(title = it) } },
            label         = { Text("Title *") },
            placeholder   = { Text("e.g. $titlePlaceholder") },
            modifier      = Modifier.fillMaxWidth(),
            singleLine    = true,
            leadingIcon   = { Text(state.emoji, fontSize = 20.sp) }
        )

        OutlinedTextField(
            value         = state.description,
            onValueChange = { vm.update { copy(description = it) } },
            label         = { Text("Note (optional)") },
            placeholder   = { Text("Add context or details…") },
            modifier      = Modifier.fillMaxWidth(),
            minLines      = 2,
            maxLines      = 4
        )

        OutlinedTextField(
            value         = state.tags,
            onValueChange = { vm.update { copy(tags = it) } },
            label         = { Text("Tags (optional, comma-separated)") },
            placeholder   = { Text("health, daily, work") },
            modifier      = Modifier.fillMaxWidth(),
            singleLine    = true,
            leadingIcon   = { Icon(Icons.Default.Label, null) }
        )
    }
}

@Composable
private fun StepWhen(state: AddReminderState, vm: AddReminderViewModel) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("When should it fire?", style = MaterialTheme.typography.titleMedium)

        // Time display (simplified — in production use DatePickerDialog + TimePickerDialog)
        val fmt = DateTimeFormatter.ofPattern("EEE, d MMM  HH:mm")
        Card(
            Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Row(
                Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Schedule, null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(12.dp))
                Text(state.triggerTime.format(fmt), fontWeight = FontWeight.Medium)
            }
        }

        // Quick presets
        Text("Quick presets", style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary)
        val now = java.time.LocalDateTime.now()
        val presets = listOf(
            "In 15 min"  to now.plusMinutes(15),
            "In 1 hour"  to now.plusHours(1),
            "Tonight 8pm" to now.withHour(20).withMinute(0),
            "Tomorrow 9am" to now.plusDays(1).withHour(9).withMinute(0)
        )
        presets.chunked(2).forEach { row ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { (label, time) ->
                    FilterChip(
                        selected  = state.triggerTime == time,
                        onClick   = { vm.update { copy(triggerTime = time) } },
                        label     = { Text(label) },
                        modifier  = Modifier.weight(1f)
                    )
                }
            }
        }

        // Repeat rule
        Text("Repeat", style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary)
        RepeatRule.values().forEach { rule ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .clickable { vm.update { copy(repeatRule = rule) } }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = state.repeatRule == rule,
                    onClick  = { vm.update { copy(repeatRule = rule) } }
                )
                Spacer(Modifier.width(8.dp))
                Text(rule.label)
            }
        }

        // Fuzzy window (only if type == FUZZY)
        if (state.type == ReminderType.FUZZY) {
            HorizontalDivider()
            Text("🎲 Random window", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Column(Modifier.weight(1f)) {
                    Text("From (hour)", style = MaterialTheme.typography.labelSmall)
                    Slider(
                        value         = state.fuzzyStartHour.toFloat(),
                        onValueChange = { vm.update { copy(fuzzyStartHour = it.toInt()) } },
                        valueRange    = 6f..22f, steps = 15
                    )
                    Text("${state.fuzzyStartHour}:00",
                        style = MaterialTheme.typography.bodySmall)
                }
                Column(Modifier.weight(1f)) {
                    Text("Until (hour)", style = MaterialTheme.typography.labelSmall)
                    Slider(
                        value         = state.fuzzyEndHour.toFloat(),
                        onValueChange = { vm.update { copy(fuzzyEndHour = it.toInt()) } },
                        valueRange    = 6f..23f, steps = 16
                    )
                    Text("${state.fuzzyEndHour}:00",
                        style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun StepHow(state: AddReminderState, vm: AddReminderViewModel) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("How should it arrive?", style = MaterialTheme.typography.titleMedium)

        ReminderType.values().forEach { type ->
            val selected = state.type == type
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { vm.update { copy(type = type) } },
                colors = CardDefaults.cardColors(
                    containerColor = if (selected)
                        typeColor(type).copy(alpha = 0.15f)
                    else
                        MaterialTheme.colorScheme.surface
                ),
                border = if (selected) BorderStroke(2.dp, typeColor(type)) else null
            ) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(type.emoji, fontSize = 28.sp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(type.label, fontWeight = FontWeight.SemiBold)
                        Text(type.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                    }
                    if (selected) Icon(Icons.Default.CheckCircle, null,
                        tint = typeColor(type))
                }
            }
        }

        HorizontalDivider()
        Text("Priority", style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Priority.values().forEach { p ->
                FilterChip(
                    selected  = state.priority == p,
                    onClick   = { vm.update { copy(priority = p) } },
                    label     = { Text("${p.emoji} ${p.label}") },
                    modifier  = Modifier.weight(1f)
                )
            }
        }

        // Escalation config
        if (state.type == ReminderType.ESCALATING) {
            Text("Escalation interval", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Slider(
                    value         = state.escalationInterval.toFloat(),
                    onValueChange = { vm.update { copy(escalationInterval = it.toInt()) } },
                    valueRange    = 1f..30f,
                    modifier      = Modifier.weight(1f)
                )
                Spacer(Modifier.width(12.dp))
                Text("${state.escalationInterval}m",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold)
            }
        }

        // Pomodoro config
        if (state.type == ReminderType.POMODORO) {
            Text("🍅 Pomodoro settings", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary)
            listOf(
                "Work minutes" to state.pomodoroWork,
                "Break minutes" to state.pomodoroBreak,
                "Cycles" to state.pomodoroCycles
            ).forEachIndexed { i, (label, value) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(label, Modifier.width(130.dp), style = MaterialTheme.typography.bodySmall)
                    Slider(
                        value         = value.toFloat(),
                        onValueChange = { v ->
                            vm.update {
                                when (i) {
                                    0    -> copy(pomodoroWork = v.toInt())
                                    1    -> copy(pomodoroBreak = v.toInt())
                                    else -> copy(pomodoroCycles = v.toInt())
                                }
                            }
                        },
                        valueRange = if (i == 2) 1f..8f else 5f..60f,
                        modifier   = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("$value", fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun StepChallenge(state: AddReminderState, vm: AddReminderViewModel) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("How do you dismiss it?", style = MaterialTheme.typography.titleMedium)
        Text("Make it hard to ignore (or easy — your call 😏)",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))

        DismissChallenge.values().forEach { ch ->
            val selected = state.challenge == ch
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { vm.update { copy(challenge = ch) } },
                colors   = CardDefaults.cardColors(
                    containerColor = if (selected)
                        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.15f)
                    else
                        MaterialTheme.colorScheme.surface
                ),
                border = if (selected) BorderStroke(2.dp, MaterialTheme.colorScheme.tertiary) else null
            ) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(ch.emoji, fontSize = 26.sp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(ch.label, fontWeight = FontWeight.SemiBold)
                        Text(ch.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                    }
                    if (selected) Icon(Icons.Default.CheckCircle, null,
                        tint = MaterialTheme.colorScheme.tertiary)
                }
            }
        }

        if (state.challenge == DismissChallenge.TYPED_PHRASE) {
            OutlinedTextField(
                value         = state.customPhrase,
                onValueChange = { vm.update { copy(customPhrase = it) } },
                label         = { Text("Phrase to type") },
                placeholder   = { Text("I will not eat junk food today") },
                modifier      = Modifier.fillMaxWidth()
            )
        }

        HorizontalDivider()
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text("Bypass Focus Mode", fontWeight = FontWeight.Medium)
                Text("Fire even during quiet hours",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            }
            Switch(
                checked         = state.bypassFocusMode,
                onCheckedChange = { vm.update { copy(bypassFocusMode = it) } }
            )
        }
    }
}

@Composable
private fun StepConfirm(state: AddReminderState) {
    val fmt = DateTimeFormatter.ofPattern("EEE, d MMM yyyy  •  HH:mm")
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Looks good?", style = MaterialTheme.typography.titleMedium)

        Card(
            Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row {
                    Text(state.emoji, fontSize = 32.sp)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(state.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        if (state.description.isNotBlank())
                            Text(state.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                ConfirmRow("🕐 When", state.triggerTime.format(fmt))
                ConfirmRow("🔁 Repeat", state.repeatRule.label)
                ConfirmRow("${state.type.emoji} Type", state.type.label)
                ConfirmRow("${state.priority.emoji} Priority", state.priority.label)
                ConfirmRow("${state.challenge.emoji} Dismiss", state.challenge.label)
                if (state.bypassFocusMode)
                    ConfirmRow("🔕 Focus mode", "Bypassed")
                if (state.tags.isNotBlank())
                    ConfirmRow("🏷 Tags", state.tags)
            }
        }
    }
}

@Composable
private fun ConfirmRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth()) {
        Text(label,
            Modifier.width(140.dp),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        Text(value,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium)
    }
}
