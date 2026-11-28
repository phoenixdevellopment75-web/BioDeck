/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.ui.reader

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.HorizontalFloatingToolbar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.arrow_back
import biodeck.shared.generated.resources.bookmark
import biodeck.shared.generated.resources.bookmark_filled
import biodeck.shared.generated.resources.dark_mode
import biodeck.shared.generated.resources.light_mode
import biodeck.shared.generated.resources.pause
import biodeck.shared.generated.resources.play
import biodeck.shared.generated.resources.timer_outlined
import org.biodeck.data.biology.ReaderTheme
import org.biodeck.ui.pressScale
import org.biodeck.ui.timerScreen.viewModel.TimerAction
import org.biodeck.ui.timerScreen.viewModel.TimerViewModel
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ReaderScreen(
    chapterId: String,
    viewModel: ReaderViewModel,
    timerViewModel: TimerViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(chapterId) {
        viewModel.loadChapter(chapterId)
    }

    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val lazyListState = rememberLazyListState()

    // Save reading progress on screen dispose without triggering recompositions on every scroll pixel
    DisposableEffect(chapterId) {
        onDispose {
            val total = lazyListState.layoutInfo.totalItemsCount
            if (total > 0) {
                val lastVisible = lazyListState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
                val progress = (lastVisible.toFloat() / (total - 1).coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
                viewModel.updateProgress(progress)
            }
        }
    }

    // Colors matching ReaderTheme
    val (bgColor, textColor, cardBgColor) = when (state.theme) {
        ReaderTheme.LIGHT -> Triple(Color(0xFFFAF8F5), Color(0xFF1E201A), Color(0xFFF0ECE4))
        ReaderTheme.SEPIA -> Triple(Color(0xFFF4ECE1), Color(0xFF2C241E), Color(0xFFE8DFC8))
        ReaderTheme.DARK -> Triple(Color(0xFF131512), Color(0xFFE2E4DE), Color(0xFF1F221D))
    }

    // Split markdown into structured paragraphs on background
    val contentBlocks = remember(state.chapter?.markdownContent) {
        val raw = state.chapter?.markdownContent ?: ""
        raw.split("\n\n").filter { it.isNotBlank() }
    }

    val backInteractionSource = remember { MutableInteractionSource() }
    val bookmarkInteractionSource = remember { MutableInteractionSource() }

    Scaffold(
        containerColor = bgColor,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = state.chapter?.title ?: "Reading",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = textColor,
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                            .pressScale(backInteractionSource)
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.arrow_back),
                            contentDescription = "Back",
                            tint = textColor
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = viewModel::toggleBookmark,
                        modifier = Modifier
                            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                            .pressScale(bookmarkInteractionSource)
                    ) {
                        Icon(
                            painter = painterResource(if (state.isBookmarked) Res.drawable.bookmark_filled else Res.drawable.bookmark),
                            contentDescription = "Bookmark",
                            tint = if (state.isBookmarked) MaterialTheme.colorScheme.primary else textColor
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = bgColor)
            )
        },
        bottomBar = {
            // Floating Integrated Pomodoro Toolbar with isolated state consumption
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            ) {
                HorizontalFloatingToolbar(
                    expanded = true,
                    colors = FloatingToolbarDefaults.vibrantFloatingToolbarColors(
                        toolbarContainerColor = cardBgColor,
                        toolbarContentColor = textColor
                    ),
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    // Isolated Pomodoro controls - ticks only recompose this internal section!
                    ReaderPomodoroControls(
                        timerViewModel = timerViewModel,
                        textColor = textColor
                    )

                    // Theme Cycler (Light -> Sepia -> Dark)
                    val themeInteractionSource = remember { MutableInteractionSource() }
                    IconButton(
                        onClick = {
                            val nextTheme = when (state.theme) {
                                ReaderTheme.SEPIA -> ReaderTheme.LIGHT
                                ReaderTheme.LIGHT -> ReaderTheme.DARK
                                ReaderTheme.DARK -> ReaderTheme.SEPIA
                            }
                            viewModel.setTheme(nextTheme)
                        },
                        colors = IconButtonDefaults.iconButtonColors(contentColor = textColor),
                        modifier = Modifier
                            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                            .pressScale(themeInteractionSource)
                    ) {
                        Icon(
                            painter = painterResource(if (state.theme == ReaderTheme.DARK) Res.drawable.light_mode else Res.drawable.dark_mode),
                            contentDescription = "Toggle theme"
                        )
                    }

                    // Typography Tt dialog toggle
                    val ttInteractionSource = remember { MutableInteractionSource() }
                    Surface(
                        onClick = { viewModel.toggleSettingsDialog() },
                        shape = CircleShape,
                        color = Color.Transparent,
                        modifier = Modifier
                            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                            .pressScale(ttInteractionSource)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Text(
                                text = "Tt",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = textColor
                            )
                        }
                    }
                }
            }
        },
        modifier = modifier.fillMaxSize()
    ) { contentPadding ->
        Box(
            contentAlignment = Alignment.TopCenter,
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
        ) {
            LazyColumn(
                state = lazyListState,
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp)
            ) {
                // Top Reading progress indicator
                item(key = "progress_bar") {
                    val progressLambda by remember {
                        derivedStateOf {
                            val total = lazyListState.layoutInfo.totalItemsCount
                            if (total > 0) {
                                val last = lazyListState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
                                (last.toFloat() / (total - 1).coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
                            } else state.progressPercent
                        }
                    }

                    LinearProgressIndicator(
                        progress = { progressLambda },
                        strokeCap = StrokeCap.Round,
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = cardBgColor,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                    )
                }

                // Chapter Header
                item(key = "chapter_header") {
                    state.chapter?.let { chapter ->
                        Column {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = chapter.title,
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontSize = (28 * state.typography.fontScale).sp,
                                    lineHeight = (36 * state.typography.fontScale).sp
                                ),
                                fontWeight = FontWeight.Bold,
                                color = textColor
                            )

                            Spacer(Modifier.height(8.dp))

                            Text(
                                text = "Estimated read: ${chapter.estimatedMinutes} mins • Source: bio.libretexts.org",
                                style = MaterialTheme.typography.labelMedium,
                                color = textColor.copy(alpha = 0.7f)
                            )
                        }
                    }
                }

                // Key Concepts Card
                state.chapter?.let { chapter ->
                    if (chapter.keyTerms.isNotEmpty()) {
                        item(key = "key_concepts") {
                            Card(
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(containerColor = cardBgColor),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(20.dp)) {
                                    Text(
                                        text = "KEY CONCEPTS",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary,
                                        letterSpacing = 1.2.sp
                                    )
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        text = chapter.keyTerms.joinToString(" • "),
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontSize = (15 * state.typography.fontScale).sp
                                        ),
                                        fontWeight = FontWeight.Medium,
                                        color = textColor
                                    )
                                }
                            }
                        }
                    }
                }

                // Structured Prose Paragraphs (Lazy loaded for 60/120 FPS performance)
                items(
                    items = contentBlocks,
                    key = { it.hashCode() }
                ) { block ->
                    val fontScale = state.typography.fontScale
                    val trimmed = block.trim()

                    if (trimmed.startsWith("## ")) {
                        Text(
                            text = trimmed.removePrefix("## ").trim(),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontSize = (22 * fontScale).sp,
                                lineHeight = (28 * fontScale).sp
                            ),
                            fontWeight = FontWeight.Bold,
                            color = textColor,
                            modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)
                        )
                    } else if (trimmed.startsWith("### ")) {
                        Text(
                            text = trimmed.removePrefix("### ").trim(),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontSize = (18 * fontScale).sp,
                                lineHeight = (24 * fontScale).sp
                            ),
                            fontWeight = FontWeight.SemiBold,
                            color = textColor,
                            modifier = Modifier.padding(top = 8.dp, bottom = 2.dp)
                        )
                    } else {
                        Text(
                            text = trimmed,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontSize = (16.5f * fontScale).sp,
                                lineHeight = (27 * fontScale).sp
                            ),
                            fontFamily = FontFamily.Serif,
                            color = textColor
                        )
                    }
                }

                // Bottom spacer for floating toolbar
                item(key = "bottom_spacer") {
                    Spacer(Modifier.height(100.dp))
                }
            }

            // Typography Dialog / Bottom Sheet
            AnimatedVisibility(
                visible = state.showSettingsDialog,
                enter = fadeIn() + slideInVertically { it },
                exit = fadeOut() + slideOutVertically { it },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 90.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = cardBgColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "Reading Text Size",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = textColor
                        )
                        Spacer(Modifier.height(12.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val scales = listOf(0.85f to "Small", 1.0f to "Medium", 1.15f to "Large", 1.3f to "XL")
                            scales.forEach { (scale, label) ->
                                val isSelected = (state.typography.fontScale - scale) in -0.05f..0.05f
                                FilterChip(
                                    selected = isSelected,
                                    onClick = { viewModel.setFontScale(scale) },
                                    label = { Text(label) },
                                    shape = CircleShape,
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = Color.White
                                    ),
                                    modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Isolated Pomodoro controls: collects timer state internally so ticking countdown does NOT recompose ReaderScreen.
 */
@Composable
private fun ReaderPomodoroControls(
    timerViewModel: TimerViewModel,
    textColor: Color
) {
    val timerState by timerViewModel.timerState.collectAsStateWithLifecycle()
    val playPauseInteractionSource = remember { MutableInteractionSource() }
    val countdownInteractionSource = remember { MutableInteractionSource() }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(CircleShape)
            .clickable(
                interactionSource = countdownInteractionSource,
                indication = null
            ) { timerViewModel.onAction(TimerAction.ToggleTimer) }
            .pressScale(countdownInteractionSource)
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Icon(
            painter = painterResource(Res.drawable.timer_outlined),
            contentDescription = "Focus Timer",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = timerState.timeStr,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
    }

    IconButton(
        onClick = { timerViewModel.onAction(TimerAction.ToggleTimer) },
        colors = IconButtonDefaults.iconButtonColors(contentColor = textColor),
        modifier = Modifier
            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
            .pressScale(playPauseInteractionSource)
    ) {
        Icon(
            painter = painterResource(if (timerState.timerRunning) Res.drawable.pause else Res.drawable.play),
            contentDescription = if (timerState.timerRunning) "Pause focus" else "Start focus"
        )
    }
}
