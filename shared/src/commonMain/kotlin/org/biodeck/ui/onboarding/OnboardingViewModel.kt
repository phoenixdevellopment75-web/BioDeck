/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.ui.onboarding

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.biodeck.data.biology.BiologyRepository
import org.biodeck.data.biology.GradeLevel
import org.biodeck.data.biology.QuizMode

@Immutable
data class OnboardingUiState(
    val username: String = "",
    val selectedGrade: GradeLevel = GradeLevel.CLASS_11,
    val dailyGoalHours: Float = 2.0f,
    val preferredMode: QuizMode = QuizMode.TUTOR,
    val hasError: Boolean = false,
    val errorMessage: String? = null,
    val isComplete: Boolean = false
)

class OnboardingViewModel(
    private val repository: BiologyRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    fun onUsernameChange(name: String) {
        _uiState.update {
            it.copy(
                username = name,
                hasError = false,
                errorMessage = null
            )
        }
    }

    fun onGradeChange(grade: GradeLevel) {
        _uiState.update { it.copy(selectedGrade = grade) }
    }

    fun onDailyGoalChange(hours: Float) {
        _uiState.update { it.copy(dailyGoalHours = hours) }
    }

    fun onPreferredModeChange(mode: QuizMode) {
        _uiState.update { it.copy(preferredMode = mode) }
    }

    fun submit(onSuccess: () -> Unit) {
        val trimmed = _uiState.value.username.trim()
        if (trimmed.isEmpty()) {
            _uiState.update {
                it.copy(
                    hasError = true,
                    errorMessage = "Please enter your name to personalize your study dashboard."
                )
            }
            return
        }

        viewModelScope.launch {
            repository.saveUserName(trimmed)
            repository.setSelectedGrade(_uiState.value.selectedGrade)
            repository.setDailyGoalHours(_uiState.value.dailyGoalHours)
            repository.setOnboardingCompleted(true)
            _uiState.update { it.copy(isComplete = true) }
            onSuccess()
        }
    }
}
