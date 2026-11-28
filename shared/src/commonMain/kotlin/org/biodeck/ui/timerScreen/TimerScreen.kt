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

package org.biodeck.ui.timerScreen

import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.Surface
import androidx.compose.material3.VerticalDragHandle
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.AdaptStrategy
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.SupportingPaneScaffold
import androidx.compose.material3.adaptive.layout.SupportingPaneScaffoldDefaults
import androidx.compose.material3.adaptive.layout.rememberPaneExpansionState
import androidx.compose.material3.adaptive.navigation.rememberSupportingPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import org.biodeck.data.Topic
import org.biodeck.ui.LocalIsPlus
import org.biodeck.ui.androidSystemGestureExclusion
import org.biodeck.ui.settingsScreen.screens.sampleTopics
import org.biodeck.ui.theme.SeededTheme
import org.biodeck.ui.theme.BioDeckTheme
import org.biodeck.ui.timerScreen.viewModel.TimerAction
import org.biodeck.ui.timerScreen.viewModel.TimerMode
import org.biodeck.ui.timerScreen.viewModel.TimerState

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun SharedTransitionScope.TimerScreen(
    timerState: TimerState,
    topics: List<Topic>,
    currentTopic: Topic,
    contentPadding: PaddingValues,
    progress: () -> Float,
    onAction: (TimerAction) -> Unit,
    onAddTopic: () -> Unit,
    onOpenTopicSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val navigator = rememberSupportingPaneScaffoldNavigator(
        adaptStrategies = SupportingPaneScaffoldDefaults.adaptStrategies(supportingPaneAdaptStrategy = AdaptStrategy.Hide)
    )
    val expansionState = rememberPaneExpansionState()

    SeededTheme(seedColor = currentTopic.color) {
        SupportingPaneScaffold(
            directive = navigator.scaffoldDirective,
            scaffoldState = navigator.scaffoldState,
            mainPane = {
                AnimatedPane {
                    TimerMainPane(
                        timerState = timerState,
                        currentTopic = currentTopic,
                        topics = topics,
                        contentPadding = contentPadding,
                        progress = progress,
                        onAction = onAction,
                        onAddTopic = onAddTopic,
                        onOpenTopicSettings = onOpenTopicSettings,
                        modifier = modifier
                    )
                }
            },
            supportingPane = {
                AnimatedPane {
                    TimerSupportingPane(
                        timerState = timerState,
                        currentTopic = currentTopic,
                        contentPadding = contentPadding
                    )
                }
            },
            paneExpansionDragHandle = {
                val interactionSource =
                    remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
                VerticalDragHandle(
                    modifier = Modifier
                        .paneExpansionDraggable(
                            expansionState,
                            LocalMinimumInteractiveComponentSize.current,
                            interactionSource
                        )
                        .androidSystemGestureExclusion()
                )
            },
            paneExpansionState = expansionState
        )
    }
}

@Preview(
    showSystemUi = true,
    device = Devices.PIXEL_9_PRO
)
@Composable
fun TimerScreenPreview() {
    val timerState = TimerState(
        timeStr = "03:34", nextTimeStr = "5:00", timerMode = TimerMode.FOCUS, timerRunning = true
    )
    BioDeckTheme {
        Surface {
            SharedTransitionLayout {
                CompositionLocalProvider(LocalIsPlus provides true) {
                    TimerScreen(
                        timerState = timerState,
                        topics = sampleTopics,
                        currentTopic = sampleTopics[5],
                        contentPadding = PaddingValues(),
                        { 0.3f },
                        onAction = {},
                        onAddTopic = {},
                        onOpenTopicSettings = {}
                    )
                }
            }
        }
    }
}
