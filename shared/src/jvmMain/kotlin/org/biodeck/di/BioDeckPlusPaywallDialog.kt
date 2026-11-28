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

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.biodeck.ui.theme.LocalAppFonts
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.bmc
import biodeck.shared.generated.resources.biodeck_foss
import biodeck.shared.generated.resources.biodeck_foss_desc

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BioDeckPlusPaywallDialog(
    isPlus: Boolean,
    onDismiss: () -> Unit
) {
    val uriHandler = LocalUriHandler.current

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberBottomSheetState(
            initialValue = SheetValue.Hidden,
            enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded)
        )
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    painterResource(Res.drawable.bmc),
                    null,
                    tint = colorScheme.onSurface
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    stringResource(Res.string.biodeck_foss),
                    style = typography.headlineSmall,
                    fontFamily = LocalAppFonts.current.topBarTitle,
                    color = colorScheme.onSurface
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    stringResource(Res.string.biodeck_foss_desc, "BuyMeACoffee"),
                    textAlign = TextAlign.Center,
                    color = colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = { uriHandler.openUri("https://github.com/phoenixdevellopment75-web/BioDeck") },
                    shapes = ButtonDefaults.shapes()
                ) {
                    Text(stringResource(Res.string.bmc))
                }
            }
        }
    }
}