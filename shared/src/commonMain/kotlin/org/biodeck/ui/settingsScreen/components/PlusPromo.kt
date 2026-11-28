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

package org.biodeck.ui.settingsScreen.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.biodeck.ui.LocalIsPlus
import org.biodeck.ui.LocalSetShowPaywall
import org.biodeck.ui.theme.CustomColors.listItemColors
import org.biodeck.ui.theme.BioDeckShapeDefaults.segmentedListItemShapes
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.app_name_plus
import biodeck.shared.generated.resources.arrow_forward_big
import biodeck.shared.generated.resources.get_plus
import biodeck.shared.generated.resources.biodeck_logo_notification

@Composable
fun PlusPromo(modifier: Modifier = Modifier) {
    val isPlus = LocalIsPlus.current
    val setShowPaywall = LocalSetShowPaywall.current

    SegmentedListItem(
        onClick = { setShowPaywall(true) },
        leadingContent = {
            Icon(
                painterResource(Res.drawable.biodeck_logo_notification),
                null,
                modifier = Modifier.size(24.dp)
            )
        },
        content = {
            Text(
                if (!isPlus) stringResource(Res.string.get_plus)
                else stringResource(Res.string.app_name_plus)
            )
        },
        trailingContent = {
            Icon(
                painterResource(Res.drawable.arrow_forward_big),
                null
            )
        },
        selected = !isPlus,
        shapes = segmentedListItemShapes(0, 1),
        colors = listItemColors,
        modifier = modifier
    )
}