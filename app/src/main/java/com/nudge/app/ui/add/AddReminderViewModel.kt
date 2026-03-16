package com.nudge.app.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nudge.app.data.repository.ReminderRepository
import com.nudge.app.domain.model.*
import com.nudge.app.scheduler.ReminderScheduler
import android.content.Context
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class AddReminderViewModel @Inject constructor(
    private val repository: ReminderRepository,
    private val scheduler: ReminderScheduler,
    @ApplicationContext context: Context
) : ViewModel() {

    private val prefs = context.getSharedPreferences("nudge_prefs", Context.MODE_PRIVATE)

    companion object {
        val DEFAULT_EMOJI_ORDER = listOf(
            "🔔","📅","💊","💧","🏃","📚","🧘","🛒","💪","🎯","🍅","🌿","☕","🎸","✉️","💡","🤝","🌙"
        )
        private const val PREF_EMOJI_ORDER = "emoji_order"
    }

    private fun loadEmojiOrder(): List<String> {
        val saved = prefs.getString(PREF_EMOJI_ORDER, null)
        return if (saved != null) {
            val list = saved.split(",").filter { it.isNotBlank() }
            if (list.size == DEFAULT_EMOJI_ORDER.size) list else DEFAULT_EMOJI_ORDER
        } else DEFAULT_EMOJI_ORDER
    }

    private val _emojiOrder = MutableStateFlow(loadEmojiOrder())
    val emojiOrder = _emojiOrder.asStateFlow()

    fun reorderEmoji(from: Int, to: Int) {
        if (from == to || from < 0 || to < 0) return
        val current = _emojiOrder.value.toMutableList()
        if (from >= current.size || to >= current.size) return
        val item = current.removeAt(from)
        current.add(to, item)
        _emojiOrder.value = current
        prefs.edit().putString(PREF_EMOJI_ORDER, current.joinToString(",")).apply()
    }

    private val _state = MutableStateFlow(AddReminderState())
    val state = _state.asStateFlow()

    fun loadExisting(id: Long) = viewModelScope.launch {
        if (id == -1L) return@launch
        val reminder = repository.getById(id) ?: return@launch
        _state.value = AddReminderState(
            id          = reminder.id,
            title       = reminder.title,
            description = reminder.description,
            emoji       = reminder.emoji,
            triggerTime = reminder.triggerTime,
            repeatRule  = reminder.repeatRule,
            type        = reminder.type,
            priority    = reminder.priority,
            challenge   = reminder.challenge,
            customPhrase = reminder.customPhrase,
            fuzzyStartHour = reminder.fuzzyWindowStartHour,
            fuzzyEndHour   = reminder.fuzzyWindowEndHour,
            escalationInterval = reminder.escalationIntervalMinutes,
            pomodoroWork   = reminder.pomodoroWorkMinutes,
            pomodoroBreak  = reminder.pomodoroBreakMinutes,
            pomodoroCycles = reminder.pomodoroCycles,
            tags           = reminder.tags.joinToString(", "),
            bypassFocusMode = reminder.bypassFocusMode
        )
    }

    fun update(transform: AddReminderState.() -> AddReminderState) {
        _state.value = _state.value.transform()
    }

    fun save(onSaved: (Long) -> Unit) = viewModelScope.launch {
        val s = _state.value
        val reminder = Reminder(
            id          = s.id,
            title       = s.title.trim(),
            description = s.description.trim(),
            emoji       = s.emoji,
            triggerTime = s.triggerTime,
            repeatRule  = s.repeatRule,
            type        = s.type,
            priority    = s.priority,
            challenge   = s.challenge,
            customPhrase = s.customPhrase,
            fuzzyWindowStartHour = s.fuzzyStartHour,
            fuzzyWindowEndHour   = s.fuzzyEndHour,
            escalationIntervalMinutes = s.escalationInterval,
            pomodoroWorkMinutes  = s.pomodoroWork,
            pomodoroBreakMinutes = s.pomodoroBreak,
            pomodoroCycles       = s.pomodoroCycles,
            bypassFocusMode      = s.bypassFocusMode,
            tags = s.tags.split(",").map { it.trim() }.filter { it.isNotBlank() }
        )
        val savedId = repository.save(reminder)
        scheduler.schedule(reminder.copy(id = savedId))
        onSaved(savedId)
    }

    val isValid: Boolean get() = _state.value.title.isNotBlank()
}

data class AddReminderState(
    val id: Long         = 0,
    val title: String    = "",
    val description: String = "",
    val emoji: String    = "🔔",
    val triggerTime: LocalDateTime = LocalDateTime.now().plusHours(1),
    val repeatRule: RepeatRule  = RepeatRule.NONE,
    val type: ReminderType      = ReminderType.NOTIFICATION,
    val priority: Priority      = Priority.MEDIUM,
    val challenge: DismissChallenge = DismissChallenge.NONE,
    val customPhrase: String    = "",
    val fuzzyStartHour: Int     = 14,
    val fuzzyEndHour: Int       = 18,
    val escalationInterval: Int = 5,
    val pomodoroWork: Int       = 25,
    val pomodoroBreak: Int      = 5,
    val pomodoroCycles: Int     = 4,
    val bypassFocusMode: Boolean = false,
    val tags: String            = "",
    val currentStep: Int        = 0   // Wizard step 0-4
)
