/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * BioDeck is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 * the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General
 * Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along with BioDeck.
 * If not, see <https://www.gnu.org/licenses/>.
 */

package org.biodeck.ui.timerScreen.viewModel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.biodeck.data.Stat
import org.biodeck.data.StatRepository
import org.biodeck.data.StateRepository
import org.biodeck.data.TopicRepository
import org.biodeck.service.TimerHelper
import org.biodeck.ui.Screen
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import kotlin.time.Duration.Companion.milliseconds

@OptIn(FlowPreview::class)
class TimerViewModel(
    private val timerHelper: TimerHelper,
    private val stateRepository: StateRepository,
    private val statRepository: StatRepository,
    private val topicRepository: TopicRepository
) : ViewModel() {
    val rootBackstack = mutableStateListOf<Screen>(Screen.Learn)

    private val _time: MutableStateFlow<Long> = stateRepository.time
    val timerState: StateFlow<TimerState> = stateRepository.timerState.asStateFlow()

    val timerMode: StateFlow<TimerMode> = stateRepository.timerState
        .map { it.timerMode }
        .distinctUntilChanged()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), TimerMode.FOCUS)

    val isAlarmRinging: StateFlow<Boolean> = stateRepository.timerState
        .map { it.alarmRinging }
        .distinctUntilChanged()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val currentTopic = stateRepository.currentTopic

    val progress = _time.combine(stateRepository.timerState) { remainingTime, uiState ->
        (uiState.totalTime.toFloat() - remainingTime) / uiState.totalTime
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0f)

    init {
        viewModelScope.launch(Dispatchers.IO) {
            val topicIds = topicRepository.getTopicIds()
            var lastDate = statRepository.getLastDate()
            val today = LocalDate.now()

            // Fills dates between today and lastDate with 0s to ensure continuous history
            if (lastDate != null) {
                while (ChronoUnit.DAYS.between(lastDate, today) > 0) {
                    lastDate = lastDate?.plusDays(1)
                    topicIds.forEach { topicId ->
                        statRepository.insertStat(Stat(lastDate!!, topicId, 0, 0, 0, 0, 0))
                    }
                }
            } else {
                topicIds.forEach { topicId ->
                    statRepository.insertStat(Stat(today, topicId, 0, 0, 0, 0, 0))
                }
            }

            delay(1500.milliseconds)

            stateRepository.timerState.update { currentState ->
                currentState.copy(showBrandTitle = false)
            }
        }
    }

    fun onAction(action: TimerAction) {
        when (action) {
            is TimerAction.SetInfiniteFocus -> {
                stateRepository.timerState.update {
                    it.copy(
                        infiniteFocus = action.value
                    )
                }
                onAction(TimerAction.ResetTimer)
            }

            is TimerAction.SetTopic -> {
                if (!timerState.value.sessionActive) {
                    viewModelScope.launch {
                        stateRepository.setTopic(action.topic)
                        onAction(TimerAction.ResetTimer)
                    }
                }
            }

            else -> timerHelper.onAction(action)
        }
    }
}