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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.arrow_back
import biodeck.shared.generated.resources.bookmark
import biodeck.shared.generated.resources.bookmark_filled
import biodeck.shared.generated.resources.check
import biodeck.shared.generated.resources.dark_mode
import biodeck.shared.generated.resources.light_mode
import biodeck.shared.generated.resources.pause
import biodeck.shared.generated.resources.play
import biodeck.shared.generated.resources.school
import biodeck.shared.generated.resources.timer_outlined
import org.biodeck.data.biology.BiologyChapter
import org.biodeck.data.biology.ReaderTheme
import org.biodeck.ui.pressScale
import org.biodeck.ui.timerScreen.viewModel.TimerAction
import org.biodeck.ui.timerScreen.viewModel.TimerViewModel
import org.biodeck.utils.ScientificFormatter
import org.jetbrains.compose.resources.painterResource
import kotlin.math.absoluteValue

sealed class BookPage {
    data class CoverPage(val chapter: BiologyChapter) : BookPage()
    data class ContentPage(
        val sectionTitle: String,
        val sectionIndex: Int,
        val totalSections: Int,
        val paragraphs: List<String>
    ) : BookPage()
    data class SummaryPage(val chapter: BiologyChapter) : BookPage()
}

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

    // Kindle Themes
    val (bgColor, textColor, cardBgColor) = when (state.theme) {
        ReaderTheme.LIGHT -> Triple(Color(0xFFFAF8F5), Color(0xFF1E201A), Color(0xFFF0ECE4))
        ReaderTheme.SEPIA -> Triple(Color(0xFFF4ECE1), Color(0xFF2C241E), Color(0xFFE8DFC8))
        ReaderTheme.DARK -> Triple(Color(0xFF131512), Color(0xFFE2E4DE), Color(0xFF1F221D))
    }

    // Build structured Kindle Book Pages from markdown
    val bookPages = remember(state.chapter) {
        val chapter = state.chapter
        if (chapter == null) {
            emptyList()
        } else {
            val pages = mutableListOf<BookPage>()
            pages.add(BookPage.CoverPage(chapter))

            val rawSections = chapter.markdownContent.split("\n## ")
            val contentSections = rawSections.drop(1) // first part is # Title
            val totalSections = contentSections.size

            contentSections.forEachIndexed { index, sectionText ->
                val lines = sectionText.lines()
                val sectionTitle = lines.firstOrNull()?.trim() ?: "Section ${index + 1}"
                val paragraphs = lines.drop(1).joinToString("\n").split("\n\n").filter { it.isNotBlank() }
                pages.add(
                    BookPage.ContentPage(
                        sectionTitle = sectionTitle,
                        sectionIndex = index + 1,
                        totalSections = totalSections,
                        paragraphs = paragraphs
                    )
                )
            }

            pages.add(BookPage.SummaryPage(chapter))
            pages
        }
    }

    val pageCount = bookPages.size.coerceAtLeast(1)
    val pagerState = rememberPagerState(pageCount = { pageCount })

    // Track read progress as user turns pages
    LaunchedEffect(pagerState.currentPage, pageCount) {
        if (pageCount > 1) {
            val progress = (pagerState.currentPage.toFloat() / (pageCount - 1).toFloat()).coerceIn(0f, 1f)
            viewModel.updateProgress(progress)
        }
    }

    val backInteractionSource = remember { MutableInteractionSource() }
    val bookmarkInteractionSource = remember { MutableInteractionSource() }

    Scaffold(
        containerColor = bgColor,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = ScientificFormatter.format(state.chapter?.title ?: "Reading"),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = textColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Page ${pagerState.currentPage + 1} of $pageCount • OpenStax K-12",
                            style = MaterialTheme.typography.labelSmall,
                            color = textColor.copy(alpha = 0.65f)
                        )
                    }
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
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                // Kindle Page Progress Footer
                val progressPercent = if (pageCount > 1) {
                    ((pagerState.currentPage.toFloat() / (pageCount - 1).toFloat()) * 100).toInt()
                } else 100

                Text(
                    text = "Page ${pagerState.currentPage + 1} of $pageCount • $progressPercent% Completed",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = textColor.copy(alpha = 0.7f),
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                // Floating Integrated Pomodoro Toolbar
                HorizontalFloatingToolbar(
                    expanded = true,
                    colors = FloatingToolbarDefaults.vibrantFloatingToolbarColors(
                        toolbarContainerColor = cardBgColor,
                        toolbarContentColor = textColor
                    ),
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .graphicsLayer { clip = false }
                ) {
                    // Isolated Pomodoro controls
                    ReaderPomodoroControls(
                        timerViewModel = timerViewModel,
                        textColor = textColor
                    )

                    // Theme Cycler: Paper Light -> Sepia -> Dark
                    val themeInteractionSource = remember { MutableInteractionSource() }
                    IconButton(
                        onClick = {
                            val nextTheme = when (state.theme) {
                                ReaderTheme.LIGHT -> ReaderTheme.SEPIA
                                ReaderTheme.SEPIA -> ReaderTheme.DARK
                                ReaderTheme.DARK -> ReaderTheme.LIGHT
                            }
                            viewModel.setTheme(nextTheme)
                        },
                        colors = IconButtonDefaults.iconButtonColors(contentColor = textColor),
                        modifier = Modifier
                            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                            .pressScale(themeInteractionSource)
                    ) {
                        Icon(
                            painter = painterResource(
                                when (state.theme) {
                                    ReaderTheme.DARK -> Res.drawable.light_mode
                                    ReaderTheme.LIGHT -> Res.drawable.dark_mode
                                    ReaderTheme.SEPIA -> Res.drawable.dark_mode
                                }
                            ),
                            contentDescription = "Toggle reader theme"
                        )
                    }

                    // Typography Tt dialog toggle
                    val ttInteractionSource = remember { MutableInteractionSource() }
                    Surface(
                        onClick = { viewModel.toggleSettingsDialog() },
                        shape = RoundedCornerShape(12.dp),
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
            // Horizontal Pager for Kindle-style reading
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { pageIndex ->
                val bookPage = bookPages.getOrNull(pageIndex)

                Box(
                    contentAlignment = Alignment.TopCenter,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            // Realistic Kindle page transition physics
                            val pageOffset = (pagerState.currentPage - pageIndex) + pagerState.currentPageOffsetFraction
                            translationX = pageOffset * size.width * 0.12f
                            alpha = 1f - (pageOffset.absoluteValue * 0.35f).coerceIn(0f, 1f)
                            val scale = 1f - (pageOffset.absoluteValue * 0.04f).coerceIn(0f, 1f)
                            scaleX = scale
                            scaleY = scale
                        }
                        .padding(horizontal = 24.dp)
                ) {
                    when (bookPage) {
                        is BookPage.CoverPage -> {
                            CoverPageView(
                                chapter = bookPage.chapter,
                                textColor = textColor,
                                cardBgColor = cardBgColor,
                                fontScale = state.typography.fontScale
                            )
                        }
                        is BookPage.ContentPage -> {
                            ContentPageView(
                                page = bookPage,
                                textColor = textColor,
                                cardBgColor = cardBgColor,
                                fontScale = state.typography.fontScale
                            )
                        }
                        is BookPage.SummaryPage -> {
                            SummaryPageView(
                                chapter = bookPage.chapter,
                                textColor = textColor,
                                cardBgColor = cardBgColor,
                                onFinish = onBack
                            )
                        }
                        null -> Unit
                    }
                }
            }

            // Typography Dialog
            AnimatedVisibility(
                visible = state.showSettingsDialog,
                enter = fadeIn() + slideInVertically { it },
                exit = fadeOut() + slideOutVertically { it },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 90.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(20.dp),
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
                                    shape = RoundedCornerShape(10.dp),
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = Color.White
                                    ),
                                    modifier = Modifier.defaultMinSize(minHeight = 44.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CoverPageView(
    chapter: BiologyChapter,
    textColor: Color,
    cardBgColor: Color,
    fontScale: Float
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 680.dp)
            .verticalScroll(scrollState)
            .padding(vertical = 24.dp)
    ) {
        Text(
            text = "${chapter.gradeLevel.displayName.uppercase()} • OPENSTAX K-12 SCIENCE",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            letterSpacing = 1.4.sp
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = ScientificFormatter.format(chapter.title),
            style = MaterialTheme.typography.headlineLarge.copy(
                fontSize = (30 * fontScale).sp,
                lineHeight = (38 * fontScale).sp
            ),
            fontWeight = FontWeight.Bold,
            color = textColor
        )

        Spacer(Modifier.height(10.dp))

        Text(
            text = "Estimated read: ${chapter.estimatedMinutes} mins • Source: OpenStax K-12 Science",
            style = MaterialTheme.typography.labelMedium,
            color = textColor.copy(alpha = 0.7f)
        )

        Spacer(Modifier.height(20.dp))

        Text(
            text = ScientificFormatter.format(chapter.summary),
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = (17 * fontScale).sp,
                lineHeight = (28 * fontScale).sp
            ),
            fontFamily = FontFamily.Serif,
            color = textColor
        )

        if (chapter.keyTerms.isNotEmpty()) {
            Spacer(Modifier.height(24.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = cardBgColor),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "CORE CONCEPTS & KEY TERMS",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        letterSpacing = 1.2.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = chapter.keyTerms.joinToString("  •  ") { ScientificFormatter.format(it) },
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = (15 * fontScale).sp,
                            lineHeight = 22.sp
                        ),
                        fontWeight = FontWeight.Medium,
                        color = textColor
                    )
                }
            }
        }

        Spacer(Modifier.height(32.dp))

        Text(
            text = "Swipe horizontally to turn pages →",
            style = MaterialTheme.typography.labelMedium,
            color = textColor.copy(alpha = 0.6f),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(120.dp))
    }
}

@Composable
private fun ContentPageView(
    page: BookPage.ContentPage,
    textColor: Color,
    cardBgColor: Color,
    fontScale: Float
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 680.dp)
            .verticalScroll(scrollState)
            .padding(vertical = 20.dp)
    ) {
        Text(
            text = "SECTION ${page.sectionIndex} OF ${page.totalSections}",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            letterSpacing = 1.2.sp
        )

        Spacer(Modifier.height(6.dp))

        Text(
            text = ScientificFormatter.format(page.sectionTitle),
            style = MaterialTheme.typography.titleLarge.copy(
                fontSize = (22 * fontScale).sp,
                lineHeight = (28 * fontScale).sp
            ),
            fontWeight = FontWeight.Bold,
            color = textColor
        )

        Spacer(Modifier.height(16.dp))

        page.paragraphs.forEach { block ->
            val trimmed = block.trim()
            if (trimmed.startsWith("### ")) {
                Text(
                    text = ScientificFormatter.format(trimmed.removePrefix("### ").trim()),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = (18 * fontScale).sp,
                        lineHeight = (24 * fontScale).sp
                    ),
                    fontWeight = FontWeight.SemiBold,
                    color = textColor,
                    modifier = Modifier.padding(top = 10.dp, bottom = 4.dp)
                )
            } else {
                Text(
                    text = ScientificFormatter.format(trimmed),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = (16.5f * fontScale).sp,
                        lineHeight = (27 * fontScale).sp
                    ),
                    fontFamily = FontFamily.Serif,
                    color = textColor,
                    modifier = Modifier.padding(bottom = 14.dp)
                )
            }
        }

        Spacer(Modifier.height(120.dp))
    }
}

@Composable
private fun SummaryPageView(
    chapter: BiologyChapter,
    textColor: Color,
    cardBgColor: Color,
    onFinish: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 600.dp)
            .padding(24.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(64.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(MaterialTheme.colorScheme.primaryContainer)
        ) {
            Icon(
                painter = painterResource(Res.drawable.check),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(36.dp)
            )
        }

        Spacer(Modifier.height(20.dp))

        Text(
            text = "Chapter Completed!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = textColor,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "You've finished ${ScientificFormatter.format(chapter.title)}. Your reading progress and mastery score have been updated.",
            style = MaterialTheme.typography.bodyMedium,
            color = textColor.copy(alpha = 0.75f),
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(28.dp))

        Button(
            onClick = onFinish,
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(52.dp)
                .pressScale()
        ) {
            Text(
                text = "Back to Study Library",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(100.dp))
    }
}

/**
 * Isolated Pomodoro controls: collects timer state internally so countdown ticks do NOT recompose ReaderScreen.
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
            .clip(RoundedCornerShape(12.dp))
            .clickable(
                interactionSource = countdownInteractionSource,
                indication = null
            ) { timerViewModel.onAction(TimerAction.ToggleTimer) }
            .pressScale(countdownInteractionSource)
            .padding(horizontal = 12.dp, vertical = 8.dp)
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
