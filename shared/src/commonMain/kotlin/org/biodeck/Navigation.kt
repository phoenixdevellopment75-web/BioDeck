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

import org.biodeck.ui.Screen
import org.biodeck.ui.SettingsNavItem
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.alarm
import biodeck.shared.generated.resources.alarm_sound
import biodeck.shared.generated.resources.always_on_display
import biodeck.shared.generated.resources.appearance
import biodeck.shared.generated.resources.black_theme
import biodeck.shared.generated.resources.color_scheme
import biodeck.shared.generated.resources.dnd
import biodeck.shared.generated.resources.durations
import biodeck.shared.generated.resources.label
import biodeck.shared.generated.resources.media_volume_for_alarm
import biodeck.shared.generated.resources.palette
import biodeck.shared.generated.resources.sound
import biodeck.shared.generated.resources.theme
import biodeck.shared.generated.resources.timer
import biodeck.shared.generated.resources.timer_filled
import biodeck.shared.generated.resources.topics
import biodeck.shared.generated.resources.vibrate

val settingsScreens = listOf(
    SettingsNavItem(
        Screen.Settings.Timer,
        Res.drawable.timer_filled,
        Res.string.timer,
        listOf(Res.string.durations, Res.string.dnd, Res.string.always_on_display)
    ),
    SettingsNavItem(
        Screen.Settings.Topics,
        Res.drawable.label,
        Res.string.topics,
        null
    ),
    SettingsNavItem(
        Screen.Settings.Alarm,
        Res.drawable.alarm,
        Res.string.alarm,
        listOf(
            Res.string.alarm_sound,
            Res.string.sound,
            Res.string.vibrate,
            Res.string.media_volume_for_alarm
        )
    ),
    SettingsNavItem(
        Screen.Settings.Appearance,
        Res.drawable.palette,
        Res.string.appearance,
        listOf(Res.string.theme, Res.string.color_scheme, Res.string.black_theme)
    )
)
