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

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LargeFlexibleTopAppBar
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEach
import androidx.window.core.layout.WindowSizeClass.Companion.WIDTH_DP_EXPANDED_LOWER_BOUND
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.biodeck.BuildKonfig
import org.biodeck.di.FlavorUI
import org.biodeck.ui.LocalIsPlus
import org.biodeck.ui.mergePaddingValues
import org.biodeck.ui.settingsScreen.components.LicenseBottomSheet
import org.biodeck.ui.theme.CustomColors.detailPaneTopBarColors
import org.biodeck.ui.theme.CustomColors.listItemColors
import org.biodeck.ui.theme.CustomColors.topBarColors
import org.biodeck.ui.theme.LocalAppFonts
import org.biodeck.ui.theme.BioDeckShapeDefaults.PANE_MAX_WIDTH
import org.biodeck.ui.theme.BioDeckShapeDefaults.bottomListItemShape
import org.biodeck.ui.theme.BioDeckShapeDefaults.segmentedListItemShapes
import org.biodeck.ui.theme.BioDeckShapeDefaults.topListItemShape
import org.biodeck.ui.theme.BioDeckTheme
import org.biodeck.ui.topBarWindowInsets
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.about
import biodeck.shared.generated.resources.app_name
import biodeck.shared.generated.resources.app_name_plus
import biodeck.shared.generated.resources.arrow_back
import biodeck.shared.generated.resources.back
import biodeck.shared.generated.resources.discord
import biodeck.shared.generated.resources.email
import biodeck.shared.generated.resources.gavel
import biodeck.shared.generated.resources.github
import biodeck.shared.generated.resources.globe
import biodeck.shared.generated.resources.ic_launcher_monochrome
import biodeck.shared.generated.resources.license
import biodeck.shared.generated.resources.pfp
import biodeck.shared.generated.resources.school
import biodeck.shared.generated.resources.x

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun AboutScreen(
    contentPadding: PaddingValues,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    flavorUI: FlavorUI = koinInject()
) {
    val isPlus = LocalIsPlus.current

    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    val uriHandler = LocalUriHandler.current

    val widthExpanded = currentWindowAdaptiveInfoV2()
        .windowSizeClass
        .isWidthAtLeastBreakpoint(WIDTH_DP_EXPANDED_LOWER_BOUND)

    val socialLinks = remember {
        listOf(
            SocialLink(Res.drawable.github, "https://github.com/phoenixdevellopment75-web/BioDeck"),
            SocialLink(Res.drawable.globe, "https://openstax.org/k12/science"),
            SocialLink(Res.drawable.email, "mailto:support@biodeck.org")
        )
    }

    var showLicense by rememberSaveable { mutableStateOf(false) }

    val barColors = if (widthExpanded) detailPaneTopBarColors
    else topBarColors

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(barColors.containerColor)
    ) {
        Scaffold(
            topBar = {
                LargeFlexibleTopAppBar(
                    windowInsets = topBarWindowInsets(),
                    title = {
                        Text(
                            stringResource(Res.string.about),
                            fontFamily = LocalAppFonts.current.topBarTitle
                        )
                    },
                    subtitle = {
                        Text(stringResource(Res.string.app_name))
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
                    Box(Modifier.background(listItemColors.containerColor, topListItemShape)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Icon(
                                painterResource(Res.drawable.ic_launcher_monochrome),
                                tint = colorScheme.onPrimaryContainer,
                                contentDescription = null,
                                modifier = Modifier
                                    .size(64.dp)
                                    .background(
                                        colorScheme.primaryContainer,
                                        MaterialShapes.Cookie12Sided.toShape()
                                    )
                            )
                            Spacer(Modifier.width(16.dp))
                            Column {
                                Text(
                                    if (!isPlus) stringResource(Res.string.app_name)
                                    else stringResource(Res.string.app_name_plus),
                                    color = colorScheme.onSurface,
                                    style = typography.titleLarge,
                                    fontFamily = typography.bodyLarge.fontFamily
                                )
                                Text(
                                    text = "${BuildKonfig.VERSION_NAME} (${BuildKonfig.VERSION_CODE})",
                                    style = typography.labelLarge,
                                    color = colorScheme.primary
                                )
                            }
                            Spacer(Modifier.weight(1f))
                            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                FilledTonalIconButton(
                                    onClick = { uriHandler.openUri("https://github.com/phoenixdevellopment75-web/BioDeck") },
                                    shapes = IconButtonDefaults.shapes()
                                ) {
                                    Icon(
                                        painterResource(Res.drawable.github),
                                        contentDescription = "GitHub",
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        }
                    }
                }
                item {
                    Box(Modifier.background(listItemColors.containerColor, bottomListItemShape)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    painterResource(Res.drawable.pfp),
                                    tint = colorScheme.onSecondaryContainer,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(64.dp)
                                        .background(
                                            colorScheme.secondaryContainer,
                                            MaterialShapes.Square.toShape()
                                        )
                                        .padding(8.dp)
                                )
                                Spacer(Modifier.width(16.dp))
                                Column {
                                    Text(
                                        "Phoenix",
                                        style = typography.titleLarge,
                                        color = colorScheme.onSurface,
                                        fontFamily = typography.bodyLarge.fontFamily
                                    )
                                    Text(
                                        "Lead Developer & Maintainer (@phoenixdevellopment75-web)",
                                        style = typography.labelMedium,
                                        color = colorScheme.secondary
                                    )
                                }
                                Spacer(Modifier.weight(1f))
                            }
                            Spacer(Modifier.height(8.dp))
                            Row {
                                Spacer(Modifier.width((64 + 16).dp))
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    socialLinks.fastForEach {
                                        FilledTonalIconButton(
                                            onClick = { uriHandler.openUri(it.url) },
                                            shapes = IconButtonDefaults.shapes(),
                                            modifier = Modifier.width(52.dp)
                                        ) {
                                            Icon(
                                                painterResource(it.icon),
                                                null,
                                                modifier = Modifier.size(ButtonDefaults.SmallIconSize)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(12.dp)) }

                item { flavorUI.topButton(Modifier) }
                item { flavorUI.bottomButton(Modifier) }

                item { Spacer(Modifier.height(12.dp)) }

                item {
                    SegmentedListItem(
                        onClick = { uriHandler.openUri("https://openstax.org/k12/science") },
                        leadingContent = { Icon(painterResource(Res.drawable.school), null) },
                        content = { Text("OpenStax K-12 Science") },
                        supportingContent = { Text("Curriculum & educational resources licensed under CC BY 4.0") },
                        selected = false,
                        shapes = segmentedListItemShapes(0, 2),
                        colors = listItemColors
                    )
                }

                item {
                    SegmentedListItem(
                        onClick = { showLicense = true },
                        leadingContent = { Icon(painterResource(Res.drawable.gavel), null) },
                        content = { Text(stringResource(Res.string.license)) },
                        supportingContent = { Text("GNU General Public License Version 3") },
                        selected = showLicense,
                        shapes = segmentedListItemShapes(1, 2),
                        colors = listItemColors
                    )
                }
            }
        }
    }

    if (showLicense) {
        LicenseBottomSheet({ showLicense = false })
    }
}

@Preview
@Composable
private fun AboutScreenPreview() {
    BioDeckTheme(dynamicColor = false) {
        CompositionLocalProvider(LocalIsPlus provides true) {
            AboutScreen(
                contentPadding = PaddingValues(),
                onBack = {}
            )
        }
    }
}

data class SocialLink(
    val icon: DrawableResource,
    val url: String
)
