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

import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowState
import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import io.github.vinceglb.filekit.FileKit
import io.github.vinceglb.filekit.databasesDir
import io.github.vinceglb.filekit.path
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.create
import org.koin.plugin.module.dsl.single
import org.koin.plugin.module.dsl.viewModel
import org.biodeck.BuildKonfig
import org.biodeck.billing.BillingManager
import org.biodeck.data.AppDatabase
import org.biodeck.data.AppPreferenceRepository
import org.biodeck.data.AppStatRepository
import org.biodeck.data.AppTopicRepository
import org.biodeck.data.BackupRestoreManager
import org.biodeck.data.DesktopBackupRestoreManager
import org.biodeck.data.MIGRATION_2_3
import org.biodeck.data.PreferenceRepository
import org.biodeck.data.SeedDefaultTopicCallback
import org.biodeck.data.StatRepository
import org.biodeck.data.StateRepository
import org.biodeck.data.TopicRepository
import org.biodeck.data.biology.AppBiologyRepository
import org.biodeck.data.biology.BiologyRepository
import org.biodeck.service.TimerHelper
import org.biodeck.service.TimerManager
import org.biodeck.timer.DesktopTimerHelper
import org.biodeck.ui.analytics.AnalyticsViewModel
import org.biodeck.ui.learn.LearnViewModel
import org.biodeck.ui.onboarding.OnboardingViewModel
import org.biodeck.ui.practice.PracticeViewModel
import org.biodeck.ui.practice.errorlog.ErrorLogViewModel
import org.biodeck.ui.practice.quiz.QuizActiveViewModel
import org.biodeck.ui.reader.ReaderViewModel
import org.biodeck.ui.settingsScreen.screens.PlatformSettingsViewModel
import org.biodeck.ui.settingsScreen.screens.backupRestore.viewModel.BackupRestoreViewModel
import org.biodeck.ui.settingsScreen.viewModel.SettingsViewModel
import org.biodeck.ui.statsScreen.viewModel.StatsViewModel
import org.biodeck.ui.timerScreen.viewModel.TimerViewModel
import java.io.File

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
    viewModel<PlatformSettingsViewModel>()
    viewModel<OnboardingViewModel>()
    viewModel<LearnViewModel>()
    viewModel<ReaderViewModel>()
    viewModel<PracticeViewModel>()
    viewModel<QuizActiveViewModel>()
    viewModel<ErrorLogViewModel>()
    viewModel<AnalyticsViewModel>()
}

val desktopModule = module {
    single<DesktopBackupRestoreManager>() bind BackupRestoreManager::class
    single<WindowState> { create(::createWindowState) }
}

val servicesModule = module {
    single<CoroutineDispatcher> { Dispatchers.IO }

    single<AppInfo> { create(::createAppInfo) }
    single<AppStatRepository>() bind StatRepository::class
    single<AppTopicRepository>() bind TopicRepository::class
    single<AppPreferenceRepository>() bind PreferenceRepository::class
    single<AppBiologyRepository>() bind BiologyRepository::class
    single<StateRepository>()
    single<DesktopTimerHelper>() bind TimerHelper::class
    single<TimerManager> { TimerManager(get(), get(), { System.nanoTime() / 1_000_000L }) }

    single<ActivityCallbacks>()
}

val flavorModule = module {
    single<BillingManager> { FossBillingManager() }
}

val flavorUiModule = module {
    single {
        FlavorUI(
            bioDeckPlusPaywallDialog = ::BioDeckPlusPaywallDialog,
            topButton = ::TopButton,
            bottomButton = ::BottomButton
        )
    }
}

private fun createDatabase(): AppDatabase {
    val dbFile = File(FileKit.databasesDir.path, BuildKonfig.DATABASE_NAME)
    return Room
        .databaseBuilder<AppDatabase>(name = dbFile.absolutePath)
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
        .addMigrations(MIGRATION_2_3)
        .addCallback(SeedDefaultTopicCallback)
        .build()
}

private fun createAppInfo(): AppInfo {
    return AppInfo(BuildKonfig.DEBUG)
}

private fun createWindowState(): WindowState {
    return WindowState(
        position = WindowPosition.Aligned(alignment = Alignment.Center),
        size = DpSize(1000.dp, 650.dp)
    )
}
