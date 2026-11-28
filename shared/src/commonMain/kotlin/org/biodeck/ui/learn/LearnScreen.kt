/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.ui.learn

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.book
import biodeck.shared.generated.resources.check
import biodeck.shared.generated.resources.clear
import biodeck.shared.generated.resources.globe
import biodeck.shared.generated.resources.keyboard_arrow_right
import biodeck.shared.generated.resources.refresh
import biodeck.shared.generated.resources.school
import org.biodeck.data.biology.BiologyChapter
import org.biodeck.data.biology.BiologyUnit
import org.biodeck.data.biology.ChapterReadingState
import org.biodeck.ui.pressScale
import org.jetbrains.compose.resources.painterResource
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LearnScreen(
    viewModel: LearnViewModel,
    onOpenChapter: (String) -> Unit,
    onStartPractice: () -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val colorScheme = MaterialTheme.colorScheme
    val dateFormatted = rememberDateFormatted()

    Scaffold(
        containerColor = colorScheme.surface,
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            contentAlignment = Alignment.TopCenter,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn(
                contentPadding = PaddingValues(
                    start = 20.dp,
                    end = 20.dp,
                    top = 16.dp,
                    bottom = contentPadding.calculateBottomPadding() + 84.dp
                ),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp)
            ) {
                // 1. Personalized Header (Inspired by Botany App & Catch the Wave)
                item(key = "header") {
                    Column {
                        Text(
                            text = dateFormatted.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = colorScheme.primary,
                            letterSpacing = 1.2.sp
                        )
                        Spacer(Modifier.height(4.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = if (state.username.isNotBlank()) "Good morning, ${state.username}." else "Good morning.",
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Bold,
                                color = colorScheme.onSurface
                            )

                            // Expressive avatar badge
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(MaterialShapes.Flower.toShape())
                                    .background(colorScheme.primaryContainer)
                            ) {
                                Text(
                                    text = state.username.firstOrNull()?.uppercase() ?: "B",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                }

                // 2. LibreTexts Sync & Offline Status Banner
                item(key = "sync_banner") {
                    SyncStatusCard(
                        syncStatus = state.syncStatus,
                        onSyncClick = viewModel::triggerSync
                    )
                }

                // 3. Search Bar
                item(key = "search_bar") {
                    OutlinedTextField(
                        value = state.searchQuery,
                        onValueChange = viewModel::onSearchQueryChange,
                        placeholder = { Text("Search units, chapters, terms...") },
                        singleLine = true,
                        trailingIcon = {
                            if (state.searchQuery.isNotEmpty()) {
                                IconButton(onClick = { viewModel.onSearchQueryChange("") }) {
                                    Icon(painterResource(Res.drawable.clear), "Clear search")
                                }
                            }
                        },
                        shape = CircleShape,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = colorScheme.surfaceContainerLow,
                            unfocusedContainerColor = colorScheme.surfaceContainerLow,
                            focusedBorderColor = colorScheme.primary,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 52.dp)
                    )
                }

                // 4. Quick Action Chips (Explore, Practice, Quizzes)
                item(key = "quick_actions") {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        ActionPillButton(
                            title = "Explore",
                            icon = Res.drawable.book,
                            onClick = { viewModel.selectUnit(null) },
                            modifier = Modifier.weight(1f)
                        )
                        ActionPillButton(
                            title = "Practice",
                            icon = Res.drawable.school,
                            onClick = onStartPractice,
                            modifier = Modifier.weight(1f)
                        )
                        ActionPillButton(
                            title = "Sync",
                            icon = Res.drawable.refresh,
                            onClick = viewModel::triggerSync,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // 5. "Continue Learning" Hero Card (from Inspiration)
                item(key = "continue_learning") {
                    val continueChapter = state.chapters.firstOrNull()
                    if (continueChapter != null) {
                        ContinueLearningCard(
                            chapter = continueChapter,
                            progress = state.progressMap[continueChapter.id]?.progressPercent ?: 0.45f,
                            onReadClick = { onOpenChapter(continueChapter.id) }
                        )
                    }
                }

                // 6. Unit Filter Pills
                item(key = "curriculum_units_header") {
                    Column {
                        Text(
                            text = "Curriculum Units",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = colorScheme.onSurface
                        )
                        Spacer(Modifier.height(10.dp))
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            item(key = "unit_all") {
                                val allInteractionSource = remember { MutableInteractionSource() }
                                FilterChip(
                                    selected = state.selectedUnitId == null,
                                    onClick = { viewModel.selectUnit(null) },
                                    label = { Text("All Units") },
                                    shape = CircleShape,
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = colorScheme.primary,
                                        selectedLabelColor = colorScheme.onPrimary
                                    ),
                                    modifier = Modifier
                                        .defaultMinSize(minHeight = 48.dp)
                                        .pressScale(allInteractionSource)
                                )
                            }
                            items(
                                items = state.units,
                                key = { it.id }
                            ) { unit ->
                                val isSelected = state.selectedUnitId == unit.id
                                val unitInteractionSource = remember { MutableInteractionSource() }
                                FilterChip(
                                    selected = isSelected,
                                    onClick = { viewModel.selectUnit(if (isSelected) null else unit.id) },
                                    label = { Text(unit.title) },
                                    shape = CircleShape,
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = unit.color,
                                        selectedLabelColor = Color.White
                                    ),
                                    modifier = Modifier
                                        .defaultMinSize(minHeight = 48.dp)
                                        .pressScale(unitInteractionSource)
                                )
                            }
                        }
                    }
                }

                // 7. Chapters List Header
                item(key = "chapters_list_header") {
                    Text(
                        text = "Study Chapters (${state.chapters.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = colorScheme.onSurface
                    )
                }

                items(
                    items = state.chapters,
                    key = { it.id }
                ) { chapter ->
                    val unit = state.units.find { it.id == chapter.unitId }
                    val progress = state.progressMap[chapter.id]

                    ChapterItemCard(
                        chapter = chapter,
                        unit = unit,
                        progressState = progress,
                        onClick = { onOpenChapter(chapter.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun rememberDateFormatted(): String {
    return try {
        val now = LocalDate.now()
        val formatter = DateTimeFormatter.ofPattern("EEEE, MMM d")
        now.format(formatter)
    } catch (e: Exception) {
        "Today"
    }
}

@Composable
private fun ActionPillButton(
    title: String,
    icon: org.jetbrains.compose.resources.DrawableResource,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme
    val interactionSource = remember { MutableInteractionSource() }

    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = colorScheme.surfaceContainerHigh,
        modifier = modifier
            .defaultMinSize(minHeight = 48.dp)
            .pressScale(interactionSource)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium,
                color = colorScheme.onSurface
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ContinueLearningCard(
    chapter: BiologyChapter,
    progress: Float,
    onReadClick: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val cardInteractionSource = remember { MutableInteractionSource() }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = colorScheme.surfaceContainerHigh),
        modifier = Modifier
            .fillMaxWidth()
            .pressScale(cardInteractionSource)
            .clickable(
                interactionSource = cardInteractionSource,
                indication = null,
                onClick = onReadClick
            )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "CONTINUE STUDYING",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.primary,
                    letterSpacing = 1.2.sp
                )

                // Biology shape icon
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(38.dp)
                        .clip(MaterialShapes.Cookie7Sided.toShape())
                        .background(colorScheme.primaryContainer)
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.book),
                        contentDescription = null,
                        tint = colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = chapter.title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = colorScheme.onSurface
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = chapter.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Reading Progress",
                    style = MaterialTheme.typography.labelMedium,
                    color = colorScheme.onSurfaceVariant
                )
                Text(
                    text = "${(progress * 100).toInt()}%",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.primary
                )
            }

            Spacer(Modifier.height(6.dp))

            LinearProgressIndicator(
                progress = { progress },
                strokeCap = StrokeCap.Round,
                color = colorScheme.primary,
                trackColor = colorScheme.surfaceContainerHighest,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            )

            Spacer(Modifier.height(18.dp))

            val buttonInteractionSource = remember { MutableInteractionSource() }
            Button(
                onClick = onReadClick,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorScheme.primary,
                    contentColor = colorScheme.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 48.dp)
                    .pressScale(buttonInteractionSource)
            ) {
                Text("Resume Reading", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun ChapterItemCard(
    chapter: BiologyChapter,
    unit: BiologyUnit?,
    progressState: ChapterReadingState?,
    onClick: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val isComplete = progressState?.isCompleted == true
    val interactionSource = remember { MutableInteractionSource() }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = colorScheme.surfaceContainerLow),
        modifier = Modifier
            .fillMaxWidth()
            .pressScale(interactionSource)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            // Unit indicator badge
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(unit?.color ?: colorScheme.secondaryContainer)
            ) {
                Icon(
                    painter = painterResource(if (isComplete) Res.drawable.check else Res.drawable.book),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = chapter.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    text = "${chapter.estimatedMinutes} min read • ${chapter.keyTerms.take(2).joinToString(", ")}",
                    style = MaterialTheme.typography.bodySmall,
                    color = colorScheme.onSurfaceVariant
                )
            }

            Spacer(Modifier.width(8.dp))

            Icon(
                painter = painterResource(Res.drawable.keyboard_arrow_right),
                contentDescription = null,
                tint = colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SyncStatusCard(
    syncStatus: org.biodeck.data.biology.SyncStatus,
    onSyncClick: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val syncInteractionSource = remember { MutableInteractionSource() }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = colorScheme.surfaceContainerLowest),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 14.dp)
                .fillMaxWidth()
        ) {
            Icon(
                painter = painterResource(Res.drawable.globe),
                contentDescription = "LibreTexts Sync",
                tint = colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "bio.libretexts.org Synced",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onSurface
                )
                Text(
                    text = if (syncStatus.isSyncing) "Updating biology syllabus..." else "Offline cache verified & active",
                    style = MaterialTheme.typography.bodySmall,
                    color = colorScheme.onSurfaceVariant
                )
            }

            if (syncStatus.isSyncing) {
                CircularProgressIndicator(
                    strokeWidth = 2.dp,
                    modifier = Modifier.size(20.dp)
                )
            } else {
                IconButton(
                    onClick = onSyncClick,
                    modifier = Modifier
                        .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                        .pressScale(syncInteractionSource)
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.refresh),
                        contentDescription = "Refresh sync",
                        tint = colorScheme.primary
                    )
                }
            }
        }
    }
}
