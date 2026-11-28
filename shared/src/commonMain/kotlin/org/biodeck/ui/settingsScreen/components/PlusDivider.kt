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

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.biodeck.ui.LocalSetShowPaywall
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.biodeck_plus_desc

@Composable
fun PlusDivider(
    modifier: Modifier = Modifier,
    backgroundColor: Color = colorScheme.surfaceContainer
) {
    val setShowPaywall = LocalSetShowPaywall.current

    Box(contentAlignment = Alignment.Center, modifier = modifier.padding(vertical = 14.dp)) {
        HorizontalDivider(modifier = Modifier.clip(CircleShape), thickness = 4.dp)
        Button(
            onClick = { setShowPaywall(true) },
            shapes = ButtonDefaults.shapes(),
            modifier = Modifier
                .background(backgroundColor)
                .padding(horizontal = 8.dp)
        ) {
            Text(stringResource(Res.string.biodeck_plus_desc), style = typography.titleSmall)
        }
    }
}