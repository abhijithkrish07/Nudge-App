package com.nudge.app.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nudge.app.data.repository.ReminderRepository
import com.nudge.app.domain.model.Reminder
import com.nudge.app.domain.model.ReminderStatus
import com.nudge.app.scheduler.ReminderScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalDateTime
import javax.inject.Inject

data class HomeUiState(
    val today: List<Reminder>     = emptyList(),
    val tomorrow: List<Reminder>  = emptyList(),
    val upcoming: List<Reminder>  = emptyList(),
    val isLoading: Boolean        = true
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: ReminderRepository,
    private val scheduler: ReminderScheduler
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = repository.observeActive()
        .map { reminders -> bucketReminders(reminders) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    fun markDone(reminder: Reminder) = viewModelScope.launch {
        scheduler.cancel(reminder.id)
        repository.markDone(reminder.id)
    }

    fun snooze(reminder: Reminder, minutes: Int) = viewModelScope.launch {
        repository.snooze(reminder.id, minutes)
        val updated = repository.getById(reminder.id) ?: return@launch
        scheduler.schedule(updated)
    }

    fun delete(reminder: Reminder) = viewModelScope.launch {
        scheduler.cancel(reminder.id)
        repository.delete(reminder.id)
    }

    private fun bucketReminders(reminders: List<Reminder>): HomeUiState {
        val today    = LocalDate.now()
        val tomorrow = today.plusDays(1)

        return HomeUiState(
            today    = reminders.filter { it.triggerTime.toLocalDate() == today },
            tomorrow = reminders.filter { it.triggerTime.toLocalDate() == tomorrow },
            upcoming = reminders.filter { it.triggerTime.toLocalDate().isAfter(tomorrow) },
            isLoading = false
        )
    }
}
