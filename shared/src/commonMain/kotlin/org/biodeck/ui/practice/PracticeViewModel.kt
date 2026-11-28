/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.ui.practice

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import org.biodeck.data.biology.BiologyRepository
import org.biodeck.data.biology.BiologyUnit
import org.biodeck.data.biology.ErrorLogItem
import org.biodeck.data.biology.QuizMode
import org.biodeck.data.biology.QuizResult

@Immutable
data class PracticeBuilderUiState(
    val units: List<BiologyUnit> = emptyList(),
    val selectedUnitIds: Set<String> = emptySet(),
    val questionCount: Int = 10,
    val mode: QuizMode = QuizMode.TUTOR,
    val unresolvedErrorCount: Int = 0,
    val recentResults: List<QuizResult> = emptyList()
)

class PracticeViewModel(
    private val repository: BiologyRepository
) : ViewModel() {

    private val _selectedUnitIds = MutableStateFlow<Set<String>>(emptySet())
    private val _questionCount = MutableStateFlow(10)
    private val _mode = MutableStateFlow(QuizMode.TUTOR)

    val uiState: StateFlow<PracticeBuilderUiState> = combine(
        repository.units,
        _selectedUnitIds,
        _questionCount,
        _mode,
        repository.getErrorLog(),
        repository.getQuizHistory()
    ) { args: Array<Any?> ->
        @Suppress("UNCHECKED_CAST")
        val units = args[0] as List<BiologyUnit>
        @Suppress("UNCHECKED_CAST")
        val selectedUnits = args[1] as Set<String>
        val count = args[2] as Int
        val mode = args[3] as QuizMode
        @Suppress("UNCHECKED_CAST")
        val errorLog = args[4] as List<ErrorLogItem>
        @Suppress("UNCHECKED_CAST")
        val history = args[5] as List<QuizResult>

        PracticeBuilderUiState(
            units = units,
            selectedUnitIds = selectedUnits,
            questionCount = count,
            mode = mode,
            unresolvedErrorCount = errorLog.count { !it.isResolved },
            recentResults = history.take(5)
        )
    }.flowOn(Dispatchers.Default).stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        PracticeBuilderUiState()
    )

    fun toggleUnitSelection(unitId: String) {
        _selectedUnitIds.update { current ->
            if (unitId in current) current - unitId
            else current + unitId
        }
    }

    fun selectAllUnits() {
        _selectedUnitIds.value = emptySet()
    }

    fun setQuestionCount(count: Int) {
        _questionCount.value = count
    }

    fun setMode(mode: QuizMode) {
        _mode.value = mode
    }
}
