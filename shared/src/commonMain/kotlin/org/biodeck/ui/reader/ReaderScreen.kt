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
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    val timerState by timerViewModel.timerState.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

    // Calculate reading progress from scroll position
    LaunchedEffect(scrollState.value, scrollState.maxValue) {
        if (scrollState.maxValue > 0) {
            val progress = scrollState.value.toFloat() / scrollState.maxValue.toFloat()
            viewModel.updateProgress(progress)
        }
    }

    // Colors matching ReaderTheme
    val (bgColor, textColor, cardBgColor) = when (state.theme) {
        ReaderTheme.LIGHT -> Triple(Color(0xFFFAF8F5), Color(0xFF1E201A), Color(0xFFF0ECE4))
        ReaderTheme.SEPIA -> Triple(Color(0xFFF4ECE1), Color(0xFF2C241E), Color(0xFFE8DFC8))
        ReaderTheme.DARK -> Triple(Color(0xFF131512), Color(0xFFE2E4DE), Color(0xFF1F221D))
    }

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
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(Res.drawable.arrow_back),
                            contentDescription = "Back",
                            tint = textColor
                        )
                    }
                },
                actions = {
                    // Bookmark toggle
                    IconButton(onClick = viewModel::toggleBookmark) {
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
            // Floating Integrated Pomodoro Toolbar (Directly matching inspiration)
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
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    // Integrated Focus Countdown
                    val displayTime = timerState.timeStr
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable { timerViewModel.onAction(TimerAction.ToggleTimer) }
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
                            text = displayTime,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = textColor
                        )
                    }

                    // Play / Pause Pomodoro
                    IconButton(
                        onClick = { timerViewModel.onAction(TimerAction.ToggleTimer) },
                        colors = IconButtonDefaults.iconButtonColors(contentColor = textColor)
                    ) {
                        Icon(
                            painter = painterResource(if (timerState.timerRunning) Res.drawable.pause else Res.drawable.play),
                            contentDescription = if (timerState.timerRunning) "Pause focus" else "Start focus"
                        )
                    }

                    // Theme Cycler (Light -> Sepia -> Dark)
                    IconButton(
                        onClick = {
                            val nextTheme = when (state.theme) {
                                ReaderTheme.SEPIA -> ReaderTheme.LIGHT
                                ReaderTheme.LIGHT -> ReaderTheme.DARK
                                ReaderTheme.DARK -> ReaderTheme.SEPIA
                            }
                            viewModel.setTheme(nextTheme)
                        },
                        colors = IconButtonDefaults.iconButtonColors(contentColor = textColor)
                    ) {
                        Icon(
                            painter = painterResource(if (state.theme == ReaderTheme.DARK) Res.drawable.light_mode else Res.drawable.dark_mode),
                            contentDescription = "Toggle theme"
                        )
                    }

                    // Typography Tt dialog toggle
                    Surface(
                        onClick = { viewModel.toggleSettingsDialog() },
                        shape = CircleShape,
                        color = Color.Transparent
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(40.dp)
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
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp)
                    .verticalScroll(scrollState)
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                // Reading progress top bar
                LinearProgressIndicator(
                    progress = { state.progressPercent },
                    strokeCap = StrokeCap.Round,
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = cardBgColor,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                )

                Spacer(Modifier.height(24.dp))

                state.chapter?.let { chapter ->
                    // Chapter Heading
                    Text(
                        text = chapter.title,
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontSize = (30 * state.typography.fontScale).sp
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

                    Spacer(Modifier.height(20.dp))

                    // Key Concepts Card
                    if (chapter.keyTerms.isNotEmpty()) {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = cardBgColor),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "KEY CONCEPTS",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    letterSpacing = 1.sp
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
                        Spacer(Modifier.height(24.dp))
                    }

                    // Main Reading Content with Clean Typography
                    val fontScale = state.typography.fontScale
                    Text(
                        text = chapter.markdownContent,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = (17 * fontScale).sp,
                            lineHeight = (28 * fontScale).sp
                        ),
                        fontFamily = FontFamily.Serif,
                        color = textColor
                    )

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
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    modifier = Modifier.padding(horizontal = 24.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "Text Size",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = textColor
                        )
                        Spacer(Modifier.height(10.dp))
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
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun formatTimeRemaining(millis: Long): String {
    val totalSeconds = (millis / 1000).coerceAtLeast(0)
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return "${minutes.toString().padStart(2, '0')}:${seconds.toString().padStart(2, '0')}"
}
