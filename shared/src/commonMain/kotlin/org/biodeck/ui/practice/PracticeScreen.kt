/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.ui.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.book
import biodeck.shared.generated.resources.check
import biodeck.shared.generated.resources.flag
import biodeck.shared.generated.resources.keyboard_arrow_right
import biodeck.shared.generated.resources.school
import org.biodeck.data.biology.QuizMode
import org.biodeck.data.biology.QuizResult
import org.biodeck.ui.pressScale
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun PracticeScreen(
    viewModel: PracticeViewModel,
    onStartQuiz: (mode: QuizMode, unitIds: List<String>, count: Int) -> Unit,
    onOpenErrorLog: () -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val colorScheme = MaterialTheme.colorScheme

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
                    top = 20.dp,
                    bottom = contentPadding.calculateBottomPadding() + 80.dp
                ),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp)
            ) {
                // Header
                item {
                    Column {
                        Text(
                            text = "PRACTICE & QUIZZES",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = colorScheme.primary,
                            letterSpacing = 1.sp
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Custom Practice Builder",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold,
                            color = colorScheme.onSurface
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Configure custom tests by topic, question volume, and feedback mode.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Error Log Shortcut Banner
                item {
                    ErrorLogCard(
                        unresolvedCount = state.unresolvedErrorCount,
                        onClick = onOpenErrorLog
                    )
                }

                // Quiz Configuration Builder Card
                item {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = colorScheme.surfaceContainerHigh),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {
                            // Section 1: Topics / Units Filter
                            Text(
                                text = "1. Select Biology Units",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = colorScheme.onSurface
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Pick specific topics or leave unselected to practice across all units.",
                                style = MaterialTheme.typography.bodySmall,
                                color = colorScheme.onSurfaceVariant
                            )

                            Spacer(Modifier.height(12.dp))

                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                item {
                                    val isAllSelected = state.selectedUnitIds.isEmpty()
                                    FilterChip(
                                        selected = isAllSelected,
                                        onClick = { viewModel.selectAllUnits() },
                                        label = { Text("All Units") },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = colorScheme.primary,
                                            selectedLabelColor = colorScheme.onPrimary
                                        ),
                                        modifier = Modifier.heightIn(min = 48.dp).pressScale()
                                    )
                                }
                                items(state.units, key = { it.id }) { unit ->
                                    val isSelected = unit.id in state.selectedUnitIds
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = { viewModel.toggleUnitSelection(unit.id) },
                                        label = { Text(org.biodeck.utils.ScientificFormatter.format(unit.title)) },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = unit.color,
                                            selectedLabelColor = Color.White
                                        ),
                                        modifier = Modifier.heightIn(min = 48.dp).pressScale()
                                    )
                                }
                            }

                            Spacer(Modifier.height(24.dp))

                            // Section 2: Question Count
                            Text(
                                text = "2. Question Count",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = colorScheme.onSurface
                            )
                            Spacer(Modifier.height(12.dp))

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                val counts = listOf(
                                    5 to "5Q",
                                    10 to "10Q",
                                    15 to "15Q",
                                    20 to "20Q",
                                    0 to "All"
                                )
                                counts.forEach { (count, label) ->
                                    val isSelected = state.questionCount == count
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = { viewModel.setQuestionCount(count) },
                                        label = {
                                            Text(
                                                text = label,
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold
                                            )
                                        },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = colorScheme.primary,
                                            selectedLabelColor = colorScheme.onPrimary
                                        ),
                                        modifier = Modifier.weight(1f).heightIn(min = 48.dp).pressScale()
                                    )
                                }
                            }

                            Spacer(Modifier.height(24.dp))

                            // Section 3: Mode (Tutor vs Timed Exam)
                            Text(
                                text = "3. Feedback Mode",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = colorScheme.onSurface
                            )
                            Spacer(Modifier.height(12.dp))

                            SingleChoiceSegmentedButtonRow(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                SegmentedButton(
                                    selected = state.mode == QuizMode.TUTOR,
                                    onClick = { viewModel.setMode(QuizMode.TUTOR) },
                                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                                    icon = { Icon(painterResource(Res.drawable.school), null, Modifier.size(18.dp)) },
                                    modifier = Modifier.heightIn(min = 48.dp).pressScale()
                                ) {
                                    Text("Tutor Mode")
                                }

                                SegmentedButton(
                                    selected = state.mode == QuizMode.EXAM,
                                    onClick = { viewModel.setMode(QuizMode.EXAM) },
                                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                                    icon = { Icon(painterResource(Res.drawable.book), null, Modifier.size(18.dp)) },
                                    modifier = Modifier.heightIn(min = 48.dp).pressScale()
                                ) {
                                    Text("Timed Exam")
                                }
                            }

                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = if (state.mode == QuizMode.TUTOR)
                                    "Tutor Mode provides immediate answer validation and detailed explanations on each question."
                                else
                                    "Timed Exam Mode tests you under realistic countdown conditions with review at the end.",
                                style = MaterialTheme.typography.bodySmall,
                                color = colorScheme.onSurfaceVariant
                            )

                            Spacer(Modifier.height(28.dp))

                            // Launch Button
                            Button(
                                onClick = {
                                    onStartQuiz(
                                        state.mode,
                                        state.selectedUnitIds.toList(),
                                        state.questionCount
                                    )
                                },
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = colorScheme.primary,
                                    contentColor = colorScheme.onPrimary
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .pressScale()
                            ) {
                                Icon(
                                    painter = painterResource(Res.drawable.school),
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "Start Practice Session",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Recent Quiz History Section
                if (state.recentResults.isNotEmpty()) {
                    item {
                        Text(
                            text = "Recent Test Sessions",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = colorScheme.onSurface
                        )
                    }

                    items(state.recentResults, key = { it.id }) { result ->
                        RecentResultItem(result = result)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ErrorLogCard(
    unresolvedCount: Int,
    onClick: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (unresolvedCount > 0) colorScheme.errorContainer else colorScheme.surfaceContainerLow
        ),
        modifier = Modifier
            .fillMaxWidth()
            .pressScale()
            .clickable(onClick = onClick)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(20.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(48.dp)
                    .clip(MaterialShapes.Cookie4Sided.toShape())
                    .background(if (unresolvedCount > 0) colorScheme.error else colorScheme.primary)
            ) {
                Icon(
                    painter = painterResource(Res.drawable.flag),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Error Log & Review",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (unresolvedCount > 0) colorScheme.onErrorContainer else colorScheme.onSurface
                )
                Text(
                    text = if (unresolvedCount > 0) "$unresolvedCount missed question${if (unresolvedCount > 1) "s" else ""} to review" else "All missed questions resolved! Great job.",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (unresolvedCount > 0) colorScheme.onErrorContainer.copy(alpha = 0.8f) else colorScheme.onSurfaceVariant
                )
            }

            Icon(
                painter = painterResource(Res.drawable.keyboard_arrow_right),
                contentDescription = null,
                tint = if (unresolvedCount > 0) colorScheme.onErrorContainer else colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun RecentResultItem(result: QuizResult) {
    val colorScheme = MaterialTheme.colorScheme

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = colorScheme.surfaceContainerLow),
        modifier = Modifier
            .fillMaxWidth()
            .pressScale()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(18.dp)
        ) {
            // Score Pill
            Surface(
                shape = CircleShape,
                color = if (result.scorePercentage >= 80) colorScheme.primaryContainer else colorScheme.tertiaryContainer,
                modifier = Modifier.size(52.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "${result.scorePercentage}%",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (result.scorePercentage >= 80) colorScheme.onPrimaryContainer else colorScheme.onTertiaryContainer
                    )
                }
            }

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${result.correctCount} of ${result.totalQuestions} Correct (${result.mode.name.lowercase().replaceFirstChar { it.uppercase() }})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onSurface
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "Time spent: ${result.timeSpentSeconds / 60}m ${result.timeSpentSeconds % 60}s",
                    style = MaterialTheme.typography.bodySmall,
                    color = colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
