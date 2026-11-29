/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.ui.practice.quiz

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.biodeck.data.biology.BiologyQuestion
import org.biodeck.data.biology.BiologyRepository
import org.biodeck.data.biology.QuizMode
import org.biodeck.data.biology.QuizQuestionState
import org.biodeck.data.biology.QuizResult

@Immutable
data class QuizActiveUiState(
    val mode: QuizMode = QuizMode.TUTOR,
    val questions: List<QuizQuestionState> = emptyList(),
    val currentIndex: Int = 0,
    val isSubmitted: Boolean = false,
    val completedResult: QuizResult? = null
) {
    val currentQuestionState: QuizQuestionState?
        get() = questions.getOrNull(currentIndex)

    val totalQuestions: Int
        get() = questions.size

    val answeredCount: Int
        get() = questions.count { it.isAnswered }

    val correctCount: Int
        get() = questions.count { it.isCorrect }
}

class QuizActiveViewModel(
    private val repository: BiologyRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizActiveUiState())
    val uiState: StateFlow<QuizActiveUiState> = _uiState.asStateFlow()

    // Isolated high-frequency countdown ticker to prevent recomposition of questions
    private val _secondsTicker = MutableStateFlow(0)
    val secondsTicker: StateFlow<Int> = _secondsTicker.asStateFlow()

    private var totalExamSeconds: Int = 0
    private var timerJob: Job? = null

    fun initializeQuiz(
        mode: QuizMode,
        unitIds: List<String>?,
        chapterIds: List<String>?,
        count: Int
    ) {
        viewModelScope.launch {
            val fetched = withContext(Dispatchers.Default) {
                repository.getQuestions(unitIds, chapterIds, if (count > 0) count else null)
            }
            val initialStates = fetched.map { QuizQuestionState(question = it) }
            val effectiveCount = if (count > 0) count else fetched.size.coerceAtLeast(1)
            totalExamSeconds = effectiveCount * 75 // 75 seconds per question in exam mode

            _secondsTicker.value = if (mode == QuizMode.EXAM) totalExamSeconds else 0

            _uiState.value = QuizActiveUiState(
                mode = mode,
                questions = initialStates,
                currentIndex = 0,
                isSubmitted = false,
                completedResult = null
            )

            startTimer(mode)
        }
    }

    private fun startTimer(mode: QuizMode) {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000)
                if (_uiState.value.isSubmitted) break

                if (mode == QuizMode.EXAM) {
                    val remaining = _secondsTicker.value - 1
                    if (remaining <= 0) {
                        _secondsTicker.value = 0
                        submitQuiz()
                        break
                    } else {
                        _secondsTicker.value = remaining
                    }
                } else {
                    _secondsTicker.value = _secondsTicker.value + 1
                }
            }
        }
    }

    fun selectOption(optionIndex: Int) {
        val currentIdx = _uiState.value.currentIndex
        val current = _uiState.value.currentQuestionState ?: return

        // In Tutor mode, once answered, don't change selection
        if (_uiState.value.mode == QuizMode.TUTOR && current.isAnswered) return

        _uiState.update { state ->
            val updatedQuestions = state.questions.toMutableList()
            updatedQuestions[currentIdx] = current.copy(
                selectedOptionIndex = optionIndex,
                isAnswered = true
            )
            state.copy(questions = updatedQuestions)
        }
    }

    fun toggleFlagCurrentQuestion() {
        val currentIdx = _uiState.value.currentIndex
        val current = _uiState.value.currentQuestionState ?: return

        _uiState.update { state ->
            val updatedList = state.questions.toMutableList()
            updatedList[currentIdx] = current.copy(isFlagged = !current.isFlagged)
            state.copy(questions = updatedList)
        }
    }

    fun navigateNext() {
        _uiState.update { current ->
            if (current.currentIndex < current.totalQuestions - 1) {
                current.copy(currentIndex = current.currentIndex + 1)
            } else current
        }
    }

    fun navigatePrevious() {
        _uiState.update { current ->
            if (current.currentIndex > 0) {
                current.copy(currentIndex = current.currentIndex - 1)
            } else current
        }
    }

    fun jumpToQuestion(index: Int) {
        if (index in 0 until _uiState.value.totalQuestions) {
            _uiState.update { it.copy(currentIndex = index) }
        }
    }

    fun submitQuiz() {
        timerJob?.cancel()
        val state = _uiState.value
        val missed = state.questions.filter { !it.isCorrect }.map { it.question.id }
        val timeSpent = if (state.mode == QuizMode.EXAM) {
            (totalExamSeconds - _secondsTicker.value).coerceAtLeast(1)
        } else {
            _secondsTicker.value.coerceAtLeast(1)
        }

        viewModelScope.launch(Dispatchers.IO) {
            state.questions.filter { !it.isCorrect }.forEach { qState ->
                repository.recordError(
                    qState.question,
                    qState.selectedOptionIndex ?: -1
                )
            }
            state.questions.filter { it.isCorrect }.forEach { qState ->
                repository.resolveError(qState.question.id)
            }

            val result = QuizResult(
                id = "quiz_${System.currentTimeMillis()}",
                timestamp = System.currentTimeMillis(),
                mode = state.mode,
                unitIds = state.questions.map { it.question.unitId }.distinct(),
                totalQuestions = state.totalQuestions,
                correctCount = state.correctCount,
                timeSpentSeconds = timeSpent,
                missedQuestionIds = missed
            )

            repository.recordQuizResult(result)
            _uiState.update { it.copy(isSubmitted = true, completedResult = result) }
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
