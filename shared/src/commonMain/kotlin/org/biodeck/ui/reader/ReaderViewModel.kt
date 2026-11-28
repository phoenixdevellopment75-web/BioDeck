/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.ui.reader

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.biodeck.data.biology.BiologyChapter
import org.biodeck.data.biology.BiologyRepository
import org.biodeck.data.biology.ChapterReadingState
import org.biodeck.data.biology.ReaderTheme
import org.biodeck.data.biology.ReaderTypography

@Immutable
data class ReaderUiState(
    val chapter: BiologyChapter? = null,
    val progressPercent: Float = 0f,
    val isBookmarked: Boolean = false,
    val isCompleted: Boolean = false,
    val theme: ReaderTheme = ReaderTheme.SEPIA,
    val typography: ReaderTypography = ReaderTypography(),
    val showSettingsDialog: Boolean = false,
    val isPomodoroRunning: Boolean = false
)

class ReaderViewModel(
    private val repository: BiologyRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReaderUiState())
    val uiState: StateFlow<ReaderUiState> = _uiState.asStateFlow()

    fun loadChapter(chapterId: String) {
        viewModelScope.launch {
            val chapter = withContext(Dispatchers.Default) {
                repository.getChapter(chapterId)
            }
            _uiState.update { it.copy(chapter = chapter) }

            repository.getChapterProgress(chapterId).collect { state ->
                if (state != null) {
                    _uiState.update {
                        it.copy(
                            progressPercent = state.progressPercent,
                            isBookmarked = state.isBookmarked,
                            isCompleted = state.isCompleted
                        )
                    }
                }
            }
        }
    }

    fun updateProgress(progress: Float) {
        val clamped = progress.coerceIn(0f, 1f)
        _uiState.update { it.copy(progressPercent = clamped) }
        val chapter = _uiState.value.chapter ?: return

        viewModelScope.launch {
            repository.saveChapterProgress(
                chapterId = chapter.id,
                progressPercent = clamped,
                isCompleted = clamped >= 0.95f
            )
        }
    }

    fun toggleBookmark() {
        val chapter = _uiState.value.chapter ?: return
        val newBookmarked = !_uiState.value.isBookmarked
        _uiState.update { it.copy(isBookmarked = newBookmarked) }

        viewModelScope.launch {
            repository.saveChapterProgress(
                chapterId = chapter.id,
                progressPercent = _uiState.value.progressPercent,
                isCompleted = _uiState.value.isCompleted,
                isBookmarked = newBookmarked
            )
        }
    }

    fun setTheme(theme: ReaderTheme) {
        _uiState.update { it.copy(theme = theme) }
    }

    fun setFontScale(scale: Float) {
        _uiState.update {
            it.copy(typography = it.typography.copy(fontScale = scale.coerceIn(0.85f, 1.4f)))
        }
    }

    fun toggleSettingsDialog(show: Boolean? = null) {
        _uiState.update {
            it.copy(showSettingsDialog = show ?: !it.showSettingsDialog)
        }
    }
}
