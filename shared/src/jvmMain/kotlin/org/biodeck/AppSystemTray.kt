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

package org.biodeck

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.window.ApplicationScope
import androidx.compose.ui.window.Tray
import kotlinx.coroutines.flow.update
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import org.biodeck.data.StateRepository
import org.biodeck.ui.timerScreen.viewModel.TimerAction
import org.biodeck.ui.timerScreen.viewModel.TimerMode
import org.biodeck.ui.timerScreen.viewModel.TimerViewModel
import org.biodeck.utils.OS
import org.biodeck.utils.currentOS
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.app_name
import biodeck.shared.generated.resources.focus
import biodeck.shared.generated.resources.infinite
import biodeck.shared.generated.resources.logo
import biodeck.shared.generated.resources.long_break
import biodeck.shared.generated.resources.min_remaining_notification
import biodeck.shared.generated.resources.open_biodeck
import biodeck.shared.generated.resources.paused
import biodeck.shared.generated.resources.quit_biodeck
import biodeck.shared.generated.resources.restart
import biodeck.shared.generated.resources.short_break
import biodeck.shared.generated.resources.skip
import biodeck.shared.generated.resources.start
import biodeck.shared.generated.resources.stop
import biodeck.shared.generated.resources.stop_alarm
import biodeck.shared.generated.resources.biodeck_logo_notification
import kotlin.text.Typography.middleDot

@Composable
fun ApplicationScope.AppSystemTray(
    timerViewModel: TimerViewModel = koinViewModel(),
    stateRepository: StateRepository = koinInject()
) {
    val timerState by timerViewModel.timerState.collectAsState()

    val openBioDeck = stringResource(Res.string.open_biodeck)
    val quitBioDeck = stringResource(Res.string.quit_biodeck)
    val infiniteString = stringResource(Res.string.infinite)
    val pausedString = stringResource(Res.string.paused)
    val stopString = stringResource(Res.string.stop)
    val startString = stringResource(Res.string.start)
    val restartString = stringResource(Res.string.restart)
    val skipString = stringResource(Res.string.skip)
    val stopAlarmString = stringResource(Res.string.stop_alarm)

    val timerModeStr = when (timerState.timerMode) {
        TimerMode.SHORT_BREAK -> stringResource(Res.string.short_break)
        TimerMode.LONG_BREAK -> stringResource(Res.string.long_break)
        else -> stringResource(Res.string.focus)
    }

    val remainingTime by stateRepository.time.collectAsState()
    val remainingTimeS by remember {
        derivedStateOf {
            if ((remainingTime.toFloat() / 60000f) < 1.0f) "< 1"
            else (remainingTime.toFloat() / 60000f).toInt()
        }
    }
    val remainingTimeStr = stringResource(Res.string.min_remaining_notification, remainingTimeS)

    val trayIcon = painterResource(
        if (currentOS == OS.WINDOWS) Res.drawable.logo
        else Res.drawable.biodeck_logo_notification
    )

    Tray(
        icon = trayIcon,
        tooltip = stringResource(Res.string.app_name),
        onAction = { stateRepository.windowVisible.update { true } }
    ) {
        if (!timerState.alarmRinging) {
            Menu(
                "$timerModeStr $middleDot ${
                    if (timerState.timerMode == TimerMode.FOCUS && timerState.infiniteFocus) infiniteString
                    else remainingTimeStr
                }" + if (!timerState.timerRunning) " $middleDot $pausedString" else ""
            ) {
                Item(if (timerState.timerRunning) stopString else startString) {
                    timerViewModel.onAction(
                        TimerAction.ToggleTimer
                    )
                }
                Item(restartString) { timerViewModel.onAction(TimerAction.ResetTimer) }
                Item(skipString) { timerViewModel.onAction(TimerAction.SkipTimer(true)) }
            }
        } else {
            Item(stopAlarmString) { timerViewModel.onAction(TimerAction.StopAlarm) }
        }
        Separator()
        Item(openBioDeck) { stateRepository.windowVisible.update { true } }
        Item(quitBioDeck, onClick = ::exitApplication)
    }
}