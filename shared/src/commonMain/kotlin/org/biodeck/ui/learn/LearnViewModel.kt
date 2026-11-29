/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.ui.learn

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.biodeck.data.biology.BiologyChapter
import org.biodeck.data.biology.BiologyRepository
import org.biodeck.data.biology.BiologyUnit
import org.biodeck.data.biology.ChapterReadingState
import org.biodeck.data.biology.GradeLevel
import org.biodeck.data.biology.SyncStatus

@Immutable
data class LearnUiState(
    val username: String = "",
    val selectedGrade: GradeLevel = GradeLevel.CLASS_11,
    val units: List<BiologyUnit> = emptyList(),
    val selectedUnitId: String? = null,
    val chapters: List<BiologyChapter> = emptyList(),
    val progressMap: Map<String, ChapterReadingState> = emptyMap(),
    val searchQuery: String = "",
    val syncStatus: SyncStatus = SyncStatus()
)

class LearnViewModel(
    private val repository: BiologyRepository
) : ViewModel() {

    private val _selectedUnitId = MutableStateFlow<String?>(null)
    private val _searchQuery = MutableStateFlow("")

    init {
        // Silently sync latest curriculum in background without interrupting UI
        viewModelScope.launch(Dispatchers.Default) {
            repository.syncWithLibreTexts(forceRefresh = false)
        }
    }

    val uiState: StateFlow<LearnUiState> = combine(
        repository.getUserName(),
        repository.getSelectedGrade(),
        repository.units,
        _selectedUnitId,
        _searchQuery,
        repository.getAllChapterProgress(),
        repository.syncStatus
    ) { args: Array<Any?> ->
        val username = args[0] as String
        val selectedGrade = args[1] as GradeLevel
        @Suppress("UNCHECKED_CAST")
        val units = args[2] as List<BiologyUnit>
        val selectedUnit = args[3] as String?
        val query = args[4] as String
        @Suppress("UNCHECKED_CAST")
        val progress = args[5] as Map<String, ChapterReadingState>
        val syncStatus = args[6] as SyncStatus

        val allChapters = repository.getChapters(selectedUnit, selectedGrade)
        val filteredChapters = if (query.isBlank()) {
            allChapters
        } else {
            allChapters.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.summary.contains(query, ignoreCase = true) ||
                it.keyTerms.any { term -> term.contains(query, ignoreCase = true) }
            }
        }

        LearnUiState(
            username = username,
            selectedGrade = selectedGrade,
            units = units,
            selectedUnitId = selectedUnit,
            chapters = filteredChapters,
            progressMap = progress,
            searchQuery = query,
            syncStatus = syncStatus
        )
    }.flowOn(Dispatchers.Default)
    .stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        LearnUiState()
    )

    fun selectGrade(grade: GradeLevel) {
        viewModelScope.launch {
            _selectedUnitId.value = null
            repository.setSelectedGrade(grade)
        }
    }

    fun selectUnit(unitId: String?) {
        _selectedUnitId.value = unitId
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun triggerSync() {
        viewModelScope.launch {
            repository.syncWithLibreTexts(forceRefresh = true)
        }
    }
}
