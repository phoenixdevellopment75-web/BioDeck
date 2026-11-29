/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.data.biology

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import kotlinx.serialization.Serializable
import org.biodeck.data.TopicShape

@Serializable
enum class GradeLevel(
    val id: String,
    val displayName: String,
    val category: String,
    val description: String
) {
    CLASS_9(
        id = "class_9",
        displayName = "Class 9",
        category = "Foundational Life Science",
        description = "Cell Structure & Functions, Tissues, Diversity in Living Organisms"
    ),
    CLASS_10(
        id = "class_10",
        displayName = "Class 10",
        category = "Foundational Life Science",
        description = "Life Processes, Natural Resources, Heredity & Evolution"
    ),
    CLASS_11(
        id = "class_11",
        displayName = "Class 11 / AP Biology",
        category = "Advanced Biology",
        description = "Biomolecules, Plant Physiology, Human Anatomy & Physiology"
    ),
    CLASS_12(
        id = "class_12",
        displayName = "Class 12 / College Prep",
        category = "Advanced Biology",
        description = "Genetics & Molecular Biology, Biotechnology, Ecology & Environment"
    );

    companion object {
        fun fromId(id: String?): GradeLevel {
            return entries.find { it.id == id } ?: CLASS_11
        }
    }
}

@Immutable
@Serializable
data class BiologyUnit(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val orderIndex: Int,
    val colorHex: Long,
    val shape: TopicShape,
    val iconKey: String = "leaf",
    val gradeLevel: GradeLevel = GradeLevel.CLASS_11
) {
    val color: Color
        get() = Color(colorHex)
}

@Immutable
@Serializable
data class BiologyChapter(
    val id: String,
    val unitId: String,
    val title: String,
    val summary: String,
    val estimatedMinutes: Int,
    val orderIndex: Int,
    val sourceUrl: String = "https://openstax.org/k12/science",
    val markdownContent: String,
    val keyTerms: List<String> = emptyList(),
    val gradeLevel: GradeLevel = GradeLevel.CLASS_11
)

@Immutable
@Serializable
data class BiologyQuestion(
    val id: String,
    val unitId: String,
    val chapterId: String,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val difficulty: String = "Medium"
)

enum class QuizMode {
    TUTOR, // Immediate feedback on each question
    EXAM   // Timed with review at the end
}

@Immutable
@Serializable
data class QuizQuestionState(
    val question: BiologyQuestion,
    val selectedOptionIndex: Int? = null,
    val isFlagged: Boolean = false,
    val isAnswered: Boolean = false
) {
    val isCorrect: Boolean
        get() = selectedOptionIndex != null && selectedOptionIndex == question.correctIndex
}

@Immutable
@Serializable
data class QuizResult(
    val id: String,
    val timestamp: Long,
    val mode: QuizMode,
    val unitIds: List<String>,
    val totalQuestions: Int,
    val correctCount: Int,
    val timeSpentSeconds: Int,
    val missedQuestionIds: List<String> = emptyList()
) {
    val scorePercentage: Int
        get() = if (totalQuestions > 0) ((correctCount.toFloat() / totalQuestions) * 100).toInt() else 0
}

@Immutable
@Serializable
data class ErrorLogItem(
    val question: BiologyQuestion,
    val lastChosenIndex: Int,
    val missedTimestamp: Long,
    val attemptCount: Int = 1,
    val isResolved: Boolean = false
)

@Immutable
@Serializable
data class ChapterReadingState(
    val chapterId: String,
    val progressPercent: Float = 0f,
    val isCompleted: Boolean = false,
    val lastReadTimestamp: Long = 0L,
    val bookmarkNote: String? = null,
    val isBookmarked: Boolean = false
)

enum class ReaderTheme {
    LIGHT,
    SEPIA,
    DARK
}

@Immutable
data class ReaderTypography(
    val fontScale: Float = 1.0f,
    val lineSpacingMultiplier: Float = 1.3f
)

@Immutable
@Serializable
data class SyncStatus(
    val isSyncing: Boolean = false,
    val lastSyncedTimestamp: Long = 0L,
    val offlineAvailable: Boolean = true,
    val totalUnitsCount: Int = 0,
    val totalChaptersCount: Int = 0,
    val totalQuestionsCount: Int = 0,
    val message: String = "Synced and ready for offline study",
    val sourceDomain: String = "bio.libretexts.org"
)

@Immutable
data class MasteryUnitBreakdown(
    val unitId: String,
    val unitTitle: String,
    val colorHex: Long,
    val totalQuestionsAnswered: Int,
    val correctCount: Int,
    val masteryScore: Float, // 0.0 to 10.0 scale like in inspiration
    val chaptersCompleted: Int,
    val totalChapters: Int
)

@Immutable
data class MasteryStats(
    val overallHealthScore: Float, // e.g. 8.8 / 10.0
    val totalFocusHours: Float,
    val totalQuizzesTaken: Int,
    val averageAccuracy: Float, // 0 to 100%
    val currentStreakDays: Int,
    val totalChaptersRead: Int,
    val units: List<MasteryUnitBreakdown>
)
