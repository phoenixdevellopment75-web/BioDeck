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

package org.biodeck.di

import android.content.Context
import androidx.room3.Room
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.create
import org.koin.plugin.module.dsl.single
import org.koin.plugin.module.dsl.viewModel
import org.biodeck.BuildKonfig
import org.biodeck.data.AndroidBackupRestoreManager
import org.biodeck.data.AppDatabase
import org.biodeck.data.AppTopicRepository
import org.biodeck.data.BackupRestoreManager
import org.biodeck.data.MIGRATION_2_3
import org.biodeck.data.SeedDefaultTopicCallback
import org.biodeck.data.TopicRepository
import org.biodeck.ui.analytics.AnalyticsViewModel
import org.biodeck.ui.learn.LearnViewModel
import org.biodeck.ui.onboarding.OnboardingViewModel
import org.biodeck.ui.practice.PracticeViewModel
import org.biodeck.ui.practice.errorlog.ErrorLogViewModel
import org.biodeck.ui.practice.quiz.QuizActiveViewModel
import org.biodeck.ui.reader.ReaderViewModel
import org.biodeck.ui.settingsScreen.screens.backupRestore.viewModel.BackupRestoreViewModel
import org.biodeck.ui.settingsScreen.viewModel.SettingsViewModel
import org.biodeck.ui.statsScreen.viewModel.StatsViewModel
import org.biodeck.ui.timerScreen.viewModel.TimerViewModel

val dbModule = module {
    single<AppDatabase> { create(::createDatabase) }
    single { get<AppDatabase>().preferenceDao() }
    single { get<AppDatabase>().statDao() }
    single { get<AppDatabase>().topicDao() }
    single { get<AppDatabase>().systemDao() }
}

val viewModels = module {
    viewModel<BackupRestoreViewModel>()
    viewModel<TimerViewModel>()
    viewModel<SettingsViewModel>()
    viewModel<StatsViewModel>()
    viewModel<OnboardingViewModel>()
    viewModel<LearnViewModel>()
    viewModel<ReaderViewModel>()
    viewModel<PracticeViewModel>()
    viewModel<QuizActiveViewModel>()
    viewModel<ErrorLogViewModel>()
    viewModel<AnalyticsViewModel>()
}

val androidModule = module {
    single<AndroidBackupRestoreManager>() bind BackupRestoreManager::class
    single<AppTopicRepository>() bind TopicRepository::class
}

private fun createDatabase(context: Context): AppDatabase {
    return Room
        .databaseBuilder(
            context,
            AppDatabase::class.java,
            BuildKonfig.DATABASE_NAME
        )
        .addMigrations(MIGRATION_2_3)
        .addCallback(SeedDefaultTopicCallback)
        .build()
}
