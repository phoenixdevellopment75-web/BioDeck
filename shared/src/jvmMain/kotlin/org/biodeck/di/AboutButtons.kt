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

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.biodeck.ui.theme.CustomColors.listItemColors
import org.biodeck.ui.theme.BioDeckShapeDefaults.segmentedListItemShapes
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.bmc
import biodeck.shared.generated.resources.bmc_desc
import biodeck.shared.generated.resources.help_with_translation
import biodeck.shared.generated.resources.help_with_translation_desc
import biodeck.shared.generated.resources.open_in_browser
import biodeck.shared.generated.resources.weblate

@Composable
fun TopButton(modifier: Modifier = Modifier) {
    val uriHandler = LocalUriHandler.current
    SegmentedListItem(
        onClick = { uriHandler.openUri("https://github.com/phoenixdevellopment75-web/BioDeck") },
        leadingContent = {
            Icon(
                painterResource(Res.drawable.bmc),
                tint = colorScheme.primary,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        },
        content = { Text(stringResource(Res.string.bmc)) },
        supportingContent = { Text(stringResource(Res.string.bmc_desc)) },
        trailingContent = { Icon(painterResource(Res.drawable.open_in_browser), null) },
        shapes = segmentedListItemShapes(0, 2),
        colors = listItemColors,
        modifier = modifier
    )
}

@Composable
fun BottomButton(modifier: Modifier = Modifier) {
    val uriHandler = LocalUriHandler.current
    SegmentedListItem(
        onClick = { uriHandler.openUri("https://github.com/phoenixdevellopment75-web/BioDeck") },
        leadingContent = {
            Icon(
                painterResource(Res.drawable.weblate),
                tint = colorScheme.secondary,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        },
        content = { Text(stringResource(Res.string.help_with_translation)) },
        supportingContent = { Text(stringResource(Res.string.help_with_translation_desc)) },
        trailingContent = { Icon(painterResource(Res.drawable.open_in_browser), null) },
        shapes = segmentedListItemShapes(1, 2),
        colors = listItemColors,
        modifier = modifier
    )
}