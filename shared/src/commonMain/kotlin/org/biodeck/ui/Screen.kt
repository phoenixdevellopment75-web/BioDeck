/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.ui

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import org.biodeck.data.biology.QuizMode
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource

sealed class Screen : NavKey {
    @Serializable
    object Onboarding : Screen()

    @Serializable
    object Learn : Screen()

    @Serializable
    data class Reader(val chapterId: String) : Screen()

    @Serializable
    object Practice : Screen()

    @Serializable
    data class QuizActive(
        val mode: QuizMode,
        val unitIds: List<String> = emptyList(),
        val chapterIds: List<String> = emptyList(),
        val questionCount: Int = 10
    ) : Screen()

    @Serializable
    data class QuizResultScreen(val resultId: String) : Screen()

    @Serializable
    object ErrorLog : Screen()

    @Serializable
    object Analytics : Screen()

    @Serializable
    object Timer : Screen()

    @Serializable
    object AOD : Screen()

    @Serializable
    sealed class Settings : Screen() {
        @Serializable
        object Main : Settings()

        @Serializable
        object About : Settings()

        @Serializable
        object Alarm : Settings()

        @Serializable
        object Appearance : Settings()

        @Serializable
        object Backup : Settings()

        @Serializable
        object Timer : Settings()

        @Serializable
        object Topics : Settings()
    }

    @Serializable
    sealed class Stats : Screen() {
        @Serializable
        object Main : Stats()

        @Serializable
        object LastWeek : Stats()

        @Serializable
        object LastMonth : Stats()

        @Serializable
        object LastYear : Stats()
    }
}

data class NavItem(
    val route: Screen,
    val unselectedIcon: DrawableResource,
    val selectedIcon: DrawableResource,
    val label: StringResource,
    val onNavigateHome: () -> Unit
)

data class SettingsNavItem(
    val route: Screen.Settings,
    val icon: DrawableResource,
    val label: StringResource,
    val innerSettings: List<StringResource>?
)
