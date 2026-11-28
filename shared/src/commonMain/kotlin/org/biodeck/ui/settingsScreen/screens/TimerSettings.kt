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

package org.biodeck.ui.settingsScreen.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilledTonalIconToggleButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LargeFlexibleTopAppBar
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.motionScheme
import androidx.compose.material3.MaterialTheme.shapes
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SliderState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.rememberSliderState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass.Companion.WIDTH_DP_EXPANDED_LOWER_BOUND
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.biodeck.data.Topic
import org.biodeck.data.Topic.Companion.defaultTopic
import org.biodeck.ui.LocalIsPlus
import org.biodeck.ui.mergePaddingValues
import org.biodeck.ui.performSegmentTick
import org.biodeck.ui.performToggle
import org.biodeck.ui.settingsScreen.SettingsSwitchItem
import org.biodeck.ui.settingsScreen.components.CreateTopicBottomSheet
import org.biodeck.ui.settingsScreen.components.MinuteInputs
import org.biodeck.ui.settingsScreen.components.PlusDivider
import org.biodeck.ui.settingsScreen.components.SliderListItem
import org.biodeck.ui.settingsScreen.components.TopicTimerSettings
import org.biodeck.ui.settingsScreen.viewModel.SettingsAction
import org.biodeck.ui.settingsScreen.viewModel.SettingsState
import org.biodeck.ui.theme.CustomColors.detailPaneTopBarColors
import org.biodeck.ui.theme.CustomColors.listItemColors
import org.biodeck.ui.theme.CustomColors.switchColors
import org.biodeck.ui.theme.CustomColors.topBarColors
import org.biodeck.ui.theme.LocalAppFonts
import org.biodeck.ui.theme.SeededTheme
import org.biodeck.ui.theme.BioDeckShapeDefaults.PANE_MAX_WIDTH
import org.biodeck.ui.theme.BioDeckShapeDefaults.bottomListItemShape
import org.biodeck.ui.theme.BioDeckShapeDefaults.cardShape
import org.biodeck.ui.theme.BioDeckShapeDefaults.middleListItemShape
import org.biodeck.ui.theme.BioDeckShapeDefaults.topListItemShape
import org.biodeck.ui.theme.BioDeckTheme
import org.biodeck.ui.topBarWindowInsets
import org.biodeck.utils.androidSdkVersionAtLeast
import org.biodeck.utils.millisecondsToHoursMinutes
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.add
import biodeck.shared.generated.resources.always_on_display
import biodeck.shared.generated.resources.always_on_display_desc
import biodeck.shared.generated.resources.aod
import biodeck.shared.generated.resources.arrow_back
import biodeck.shared.generated.resources.back
import biodeck.shared.generated.resources.check
import biodeck.shared.generated.resources.clear
import biodeck.shared.generated.resources.create_new_topic
import biodeck.shared.generated.resources.daily_focus_goal
import biodeck.shared.generated.resources.flag
import biodeck.shared.generated.resources.hours_and_minutes_format
import biodeck.shared.generated.resources.info
import biodeck.shared.generated.resources.mobile_lock_portrait
import biodeck.shared.generated.resources.pomodoro_info
import biodeck.shared.generated.resources.secure_aod
import biodeck.shared.generated.resources.secure_aod_desc
import biodeck.shared.generated.resources.session_only_progress
import biodeck.shared.generated.resources.session_only_progress_desc
import biodeck.shared.generated.resources.settings
import biodeck.shared.generated.resources.timer
import biodeck.shared.generated.resources.view_day

@Composable
fun TimerSettings(
    sessionActive: Boolean,
    currentTopicId: Long,
    settingsState: SettingsState,
    contentPadding: PaddingValues,
    minuteInputs: MinuteInputs,
    sessionsSliderState: SliderState,
    topics: List<Topic>,
    editingTopic: Topic,
    onAction: (SettingsAction) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isPlus = LocalIsPlus.current
    val haptic = LocalHapticFeedback.current

    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    SeededTheme(editingTopic.color) {
        val colorScheme = colorScheme
        val topicRunning = sessionActive && editingTopic.id == currentTopicId

        val widthExpanded = currentWindowAdaptiveInfoV2()
            .windowSizeClass
            .isWidthAtLeastBreakpoint(WIDTH_DP_EXPANDED_LOWER_BOUND)

        val switchItems = remember(
            settingsState.aodEnabled,
            settingsState.secureAod,
            isPlus,
            sessionActive
        ) {
            listOf(
                SettingsSwitchItem(
                    checked = settingsState.aodEnabled,
                    enabled = isPlus,
                    icon = Res.drawable.aod,
                    label = Res.string.always_on_display,
                    description = Res.string.always_on_display_desc,
                    onClick = { onAction(SettingsAction.SaveAodEnabled(it)) }
                ),
                SettingsSwitchItem(
                    checked = settingsState.secureAod && isPlus,
                    enabled = isPlus && settingsState.aodEnabled,
                    icon = Res.drawable.mobile_lock_portrait,
                    label = Res.string.secure_aod,
                    description = Res.string.secure_aod_desc,
                    onClick = { onAction(SettingsAction.SaveSecureAod(it)) }
                )
            )
        }

        val barColors = if (widthExpanded) detailPaneTopBarColors
        else topBarColors

        var showCreateTopicSheet by remember { mutableStateOf(false) }

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .background(barColors.containerColor)
        ) {
            Scaffold(
                topBar = {
                    Column {
                        val colors = ToggleButtonDefaults.colors(
                            containerColor = listItemColors.containerColor,
                            checkedContainerColor = colorScheme.secondaryContainer,
                            checkedContentColor = colorScheme.onSecondaryContainer
                        )

                        LargeFlexibleTopAppBar(
                            windowInsets = topBarWindowInsets(),
                            title = {
                                Text(
                                    stringResource(Res.string.timer),
                                    fontFamily = LocalAppFonts.current.topBarTitle
                                )
                            },
                            subtitle = {
                                Text(stringResource(Res.string.settings))
                            },
                            navigationIcon = {
                                if (!widthExpanded)
                                    FilledTonalIconButton(
                                        onClick = onBack,
                                        shapes = IconButtonDefaults.shapes(),
                                        colors = IconButtonDefaults.filledTonalIconButtonColors(
                                            containerColor = listItemColors.containerColor
                                        )
                                    ) {
                                        Icon(
                                            painterResource(Res.drawable.arrow_back),
                                            stringResource(Res.string.back)

                                        )
                                    }
                            },
                            colors = barColors,
                            scrollBehavior = scrollBehavior
                        )

                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            modifier = Modifier
                                .background(topBarColors.containerColor)
                                .padding(bottom = 4.dp)
                                .fillMaxWidth()
                        ) {
                            itemsIndexed(topics, key = { _, item -> item.id }) { index, topic ->
                                ToggleButton(
                                    checked = topic.id == editingTopic.id,
                                    onCheckedChange = {
                                        if (topic.id != editingTopic.id) {
                                            haptic.performSegmentTick()
                                        }
                                        onAction(
                                            SettingsAction.SetEditingTopic(
                                                topic
                                            )
                                        )
                                    },
                                    shapes = when (index) {
                                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                                    },
                                    colors = colors
                                ) { Text(topic.name) }
                            }

                            item {
                                ToggleButton(
                                    checked = false,
                                    onCheckedChange = { showCreateTopicSheet = true },
                                    shapes = ButtonGroupDefaults.connectedTrailingButtonShapes(),
                                    colors = colors
                                ) {
                                    Icon(
                                        painterResource(Res.drawable.add),
                                        stringResource(Res.string.create_new_topic),
                                        Modifier.size(IconButtonDefaults.extraSmallIconSize)
                                    )
                                }
                            }
                        }
                    }
                },
                containerColor = barColors.containerColor,
                modifier = modifier
                    .widthIn(max = PANE_MAX_WIDTH)
                    .nestedScroll(scrollBehavior.nestedScrollConnection)
            ) { innerPadding ->
                val insets = mergePaddingValues(innerPadding, contentPadding)
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                    contentPadding = insets,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                ) {
                    item {
                        Spacer(Modifier.height(8.dp))
                        TopicTimerSettings(
                            topic = editingTopic,
                            topics = topics,
                            topicRunning = topicRunning,
                            minuteInputs = minuteInputs,
                            sessionsSliderState = sessionsSliderState,
                            onAction = onAction
                        )
                        Spacer(Modifier.height(14.dp))
                    }

                    item {
                        val hmf = stringResource(Res.string.hours_and_minutes_format)
                        SliderListItem(
                            value = settingsState.focusGoal.toFloat(),
                            valueRange = 0f..16 * 60 * 60 * 1000f,
                            enabled = true,
                            label = stringResource(Res.string.daily_focus_goal),
                            trailingLabel = { millisecondsToHoursMinutes(it.toLong(), hmf) },
                            icon = { Icon(painterResource(Res.drawable.flag), null) },
                            shape = shapes.large
                        ) {
                            with(it.toLong()) {
                                onAction(SettingsAction.SaveFocusGoal(this - (this % (30 * 60 * 1000))))
                            }
                        }
                    }
                    item { Spacer(Modifier.height(12.dp)) }

                    if (isPlus) {
                        item { Spacer(Modifier.height(12.dp)) }
                        itemsIndexed(switchItems) { index, item ->
                            ListItem(
                                leadingContent = {
                                    Icon(
                                        painterResource(item.icon),
                                        contentDescription = null,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                },
                                headlineContent = { Text(stringResource(item.label)) },
                                supportingContent = { Text(stringResource(item.description)) },
                                trailingContent = {
                                    Switch(
                                        checked = item.checked,
                                        onCheckedChange = {
                                            haptic.performToggle(it)
                                            item.onClick(it)
                                        },
                                        enabled = item.enabled,
                                        thumbContent = {
                                            if (item.checked) {
                                                Icon(
                                                    painter = painterResource(Res.drawable.check),
                                                    contentDescription = null,
                                                    modifier = Modifier.size(SwitchDefaults.IconSize),
                                                )
                                            } else {
                                                Icon(
                                                    painter = painterResource(Res.drawable.clear),
                                                    contentDescription = null,
                                                    modifier = Modifier.size(SwitchDefaults.IconSize),
                                                )
                                            }
                                        },
                                        colors = switchColors
                                    )
                                },
                                colors = listItemColors,
                                modifier = Modifier.clip(
                                    when (index) {
                                        0 -> topListItemShape
                                        switchItems.size - 1 -> bottomListItemShape
                                        else -> middleListItemShape
                                    }
                                )
                            )
                        }
                    }

                    if (androidSdkVersionAtLeast(36)) {
                        item { Spacer(Modifier.height(12.dp)) }
                        item {
                            ListItem(
                                leadingContent = {
                                    Icon(painterResource(Res.drawable.view_day), null)
                                },
                                headlineContent = { Text(stringResource(Res.string.session_only_progress)) },
                                supportingContent = {
                                    var expanded by remember { mutableStateOf(false) }
                                    Text(
                                        stringResource(Res.string.session_only_progress_desc),
                                        maxLines = if (expanded) Int.MAX_VALUE else 2,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier
                                            .clickable { expanded = !expanded }
                                            .animateContentSize(motionScheme.defaultSpatialSpec())
                                    )
                                },
                                trailingContent = {
                                    Switch(
                                        checked = settingsState.singleProgressBar,
                                        enabled = !sessionActive,
                                        onCheckedChange = {
                                            haptic.performToggle(it)
                                            onAction(
                                                SettingsAction.SaveSingleProgressBar(
                                                    it
                                                )
                                            )
                                        },
                                        thumbContent = {
                                            if (settingsState.singleProgressBar) {
                                                Icon(
                                                    painter = painterResource(Res.drawable.check),
                                                    contentDescription = null,
                                                    modifier = Modifier.size(SwitchDefaults.IconSize),
                                                )
                                            } else {
                                                Icon(
                                                    painter = painterResource(Res.drawable.clear),
                                                    contentDescription = null,
                                                    modifier = Modifier.size(SwitchDefaults.IconSize),
                                                )
                                            }
                                        },
                                        colors = switchColors
                                    )
                                },
                                colors = listItemColors,
                                modifier = Modifier.clip(cardShape)
                            )
                        }
                    }

                    if (!isPlus) {
                        item {
                            PlusDivider()
                        }
                        itemsIndexed(switchItems) { index, item ->
                            ListItem(
                                leadingContent = {
                                    Icon(
                                        painterResource(item.icon),
                                        contentDescription = null,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                },
                                headlineContent = { Text(stringResource(item.label)) },
                                supportingContent = { Text(stringResource(item.description)) },
                                trailingContent = {
                                    Switch(
                                        checked = item.checked,
                                        onCheckedChange = {
                                            haptic.performToggle(it)
                                            item.onClick(it)
                                        },
                                        enabled = item.enabled,
                                        thumbContent = {
                                            if (item.checked) {
                                                Icon(
                                                    painter = painterResource(Res.drawable.check),
                                                    contentDescription = null,
                                                    modifier = Modifier.size(SwitchDefaults.IconSize),
                                                )
                                            } else {
                                                Icon(
                                                    painter = painterResource(Res.drawable.clear),
                                                    contentDescription = null,
                                                    modifier = Modifier.size(SwitchDefaults.IconSize),
                                                )
                                            }
                                        },
                                        colors = switchColors
                                    )
                                },
                                colors = listItemColors,
                                modifier = Modifier.clip(
                                    when (index) {
                                        0 -> topListItemShape
                                        switchItems.size - 1 -> bottomListItemShape
                                        else -> middleListItemShape
                                    }
                                )
                            )
                        }
                    }

                    item {
                        var expanded by remember { mutableStateOf(false) }
                        Column(
                            horizontalAlignment = Alignment.End,
                            modifier = Modifier
                                .padding(vertical = 6.dp)
                                .fillMaxWidth()
                        ) {
                            FilledTonalIconToggleButton(
                                checked = expanded,
                                onCheckedChange = { expanded = it },
                                shapes = IconButtonDefaults.toggleableShapes(),
                                modifier = Modifier.width(52.dp)
                            ) {
                                Icon(
                                    painterResource(Res.drawable.info),
                                    null
                                )
                            }
                            AnimatedVisibility(expanded) {
                                Text(
                                    stringResource(Res.string.pomodoro_info),
                                    style = typography.bodyMedium,
                                    color = colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }

                    item { Spacer(Modifier.height(12.dp)) }
                }
            }

            if (showCreateTopicSheet) {
                CreateTopicBottomSheet(
                    topics = topics,
                    setShowSheet = { showCreateTopicSheet = it },
                    onAction = onAction
                )
            }
        }
    }
}

@Preview
@Composable
private fun TimerSettingsPreview() {
    val sessionsSliderState = rememberSliderState(
        value = 4f,
        steps = 8,
        trackRange = 1f..10f,
    )
    BioDeckTheme(dynamicColor = false) {
        Surface(Modifier.fillMaxSize()) {
            TimerSettings(
                sessionActive = false,
                currentTopicId = defaultTopic.id,
                settingsState = remember { SettingsState() },
                contentPadding = PaddingValues(),
                minuteInputs = MinuteInputs("25", "5", "15"),
                sessionsSliderState = sessionsSliderState,
                topics = listOf(
                    defaultTopic,
                    defaultTopic.copy(id = 2, name = "Physics"),
                    defaultTopic.copy(id = 3, name = "Math"),
                    defaultTopic.copy(id = 4, name = "Chemistry")
                ),
                editingTopic = defaultTopic.copy(id = 3, name = "Math"),
                onAction = {},
                onBack = {}
            )
        }
    }
}