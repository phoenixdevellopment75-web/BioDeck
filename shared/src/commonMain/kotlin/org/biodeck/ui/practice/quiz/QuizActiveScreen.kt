/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.ui.practice.quiz

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.arrow_back
import biodeck.shared.generated.resources.check
import biodeck.shared.generated.resources.flag
import biodeck.shared.generated.resources.info
import biodeck.shared.generated.resources.timer_outlined
import org.biodeck.data.biology.QuizMode
import org.biodeck.data.biology.QuizResult
import org.biodeck.ui.pressScale
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun QuizActiveScreen(
    mode: QuizMode,
    unitIds: List<String>?,
    chapterIds: List<String>?,
    count: Int,
    viewModel: QuizActiveViewModel,
    onQuizCompleted: (QuizResult) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(Unit) {
        viewModel.initializeQuiz(mode, unitIds, chapterIds, count)
    }

    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val colorScheme = MaterialTheme.colorScheme

    LaunchedEffect(state.isSubmitted, state.completedResult) {
        if (state.isSubmitted && state.completedResult != null) {
            onQuizCompleted(state.completedResult!!)
        }
    }

    val currentQ = state.currentQuestionState
    val scrollState = rememberScrollState()

    val backInteractionSource = remember { MutableInteractionSource() }
    val flagInteractionSource = remember { MutableInteractionSource() }

    Scaffold(
        containerColor = colorScheme.surface,
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Question ${state.currentIndex + 1} of ${state.totalQuestions}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.width(8.dp))
                        Surface(
                            shape = CircleShape,
                            color = colorScheme.secondaryContainer
                        ) {
                            Text(
                                text = state.mode.name,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                            .pressScale(backInteractionSource)
                    ) {
                        Icon(painterResource(Res.drawable.arrow_back), "Exit")
                    }
                },
                actions = {
                    // Isolated countdown pill: ticker does NOT recompose questions/options
                    QuizTimerPill(viewModel = viewModel, mode = state.mode)

                    // Flag button
                    IconButton(
                        onClick = viewModel::toggleFlagCurrentQuestion,
                        modifier = Modifier
                            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                            .pressScale(flagInteractionSource)
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.flag),
                            contentDescription = "Flag question",
                            tint = if (currentQ?.isFlagged == true) colorScheme.error else colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = colorScheme.surface)
            )
        },
        bottomBar = {
            Surface(
                color = colorScheme.surfaceContainerLow,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                ) {
                    val prevInteractionSource = remember { MutableInteractionSource() }
                    OutlinedButton(
                        onClick = viewModel::navigatePrevious,
                        enabled = state.currentIndex > 0,
                        shape = CircleShape,
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .pressScale(prevInteractionSource)
                    ) {
                        Text("Previous")
                    }

                    val nextInteractionSource = remember { MutableInteractionSource() }
                    if (state.currentIndex == state.totalQuestions - 1) {
                        Button(
                            onClick = viewModel::submitQuiz,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(containerColor = colorScheme.primary),
                            modifier = Modifier
                                .defaultMinSize(minHeight = 48.dp)
                                .pressScale(nextInteractionSource)
                        ) {
                            Text("Submit Test", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Button(
                            onClick = viewModel::navigateNext,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(containerColor = colorScheme.primary),
                            modifier = Modifier
                                .defaultMinSize(minHeight = 48.dp)
                                .pressScale(nextInteractionSource)
                        ) {
                            Text("Next")
                        }
                    }
                }
            }
        },
        modifier = modifier.fillMaxSize()
    ) { paddingValues ->
        Box(
            contentAlignment = Alignment.TopCenter,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp)
                    .verticalScroll(scrollState)
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                // Progress Bar
                LinearProgressIndicator(
                    progress = {
                        if (state.totalQuestions > 0) {
                            (state.currentIndex + 1).toFloat() / state.totalQuestions.toFloat()
                        } else 0f
                    },
                    strokeCap = StrokeCap.Round,
                    color = colorScheme.primary,
                    trackColor = colorScheme.surfaceContainerHighest,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                )

                Spacer(Modifier.height(20.dp))

                currentQ?.let { qState ->
                    // Question Card
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = colorScheme.surfaceContainerHigh),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "QUESTION ${state.currentIndex + 1}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = colorScheme.primary,
                                    letterSpacing = 1.2.sp
                                )

                                Surface(
                                    shape = CircleShape,
                                    color = colorScheme.surfaceContainerHighest
                                ) {
                                    Text(
                                        text = qState.question.difficulty,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }

                            Spacer(Modifier.height(12.dp))

                            Text(
                                text = org.biodeck.utils.ScientificFormatter.format(qState.question.prompt),
                                style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp),
                                fontWeight = FontWeight.SemiBold,
                                lineHeight = 26.sp,
                                color = colorScheme.onSurface
                            )
                        }
                    }

                    Spacer(Modifier.height(20.dp))

                    // Options List
                    Text(
                        text = "Choose the correct answer:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Medium,
                        color = colorScheme.onSurfaceVariant
                    )

                    Spacer(Modifier.height(12.dp))

                    qState.question.options.forEachIndexed { optIndex, optionText ->
                        OptionRowItem(
                            index = optIndex,
                            text = org.biodeck.utils.ScientificFormatter.format(optionText),
                            isSelected = qState.selectedOptionIndex == optIndex,
                            isAnswered = qState.isAnswered,
                            isCorrectOption = optIndex == qState.question.correctIndex,
                            mode = state.mode,
                            onSelect = { viewModel.selectOption(optIndex) }
                        )
                        Spacer(Modifier.height(10.dp))
                    }

                    // Solution Explanation Card (in Tutor mode when answered)
                    AnimatedVisibility(
                        visible = qState.isAnswered && state.mode == QuizMode.TUTOR,
                        enter = fadeIn() + androidx.compose.animation.expandVertically(),
                        exit = fadeOut() + androidx.compose.animation.shrinkVertically()
                    ) {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (qState.isCorrect)
                                    colorScheme.secondaryContainer
                                else
                                    colorScheme.errorContainer.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 16.dp)
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        painter = painterResource(if (qState.isCorrect) Res.drawable.check else Res.drawable.info),
                                        contentDescription = null,
                                        tint = if (qState.isCorrect) colorScheme.primary else colorScheme.error,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = if (qState.isCorrect) "Correct! Explanation:" else "Incorrect. Solution Explanation:",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (qState.isCorrect) colorScheme.onSecondaryContainer else colorScheme.onErrorContainer
                                    )
                                }

                                Spacer(Modifier.height(8.dp))

                                Text(
                                    text = org.biodeck.utils.ScientificFormatter.format(qState.question.explanation),
                                    style = MaterialTheme.typography.bodyMedium,
                                    lineHeight = 22.sp,
                                    color = colorScheme.onSurface
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(30.dp))
                }
            }
        }
    }
}

/**
 * Isolated timer pill that observes the high-frequency second ticker without triggering screen recompositions.
 */
@Composable
private fun QuizTimerPill(
    viewModel: QuizActiveViewModel,
    mode: QuizMode
) {
    val colorScheme = MaterialTheme.colorScheme
    val seconds by viewModel.secondsTicker.collectAsStateWithLifecycle()

    Surface(
        shape = CircleShape,
        color = colorScheme.surfaceContainerHigh,
        modifier = Modifier.padding(end = 4.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Icon(
                painter = painterResource(Res.drawable.timer_outlined),
                contentDescription = null,
                tint = colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = formatQuizSeconds(seconds),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun OptionRowItem(
    index: Int,
    text: String,
    isSelected: Boolean,
    isAnswered: Boolean,
    isCorrectOption: Boolean,
    mode: QuizMode,
    onSelect: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val optionLetters = listOf("A", "B", "C", "D")
    val letter = optionLetters.getOrElse(index) { "${index + 1}" }

    // Color feedback logic
    val (targetContainerColor, targetBorderColor, targetContentColor) = when {
        mode == QuizMode.TUTOR && isAnswered -> {
            when {
                isCorrectOption -> Triple(colorScheme.primaryContainer, colorScheme.primary, colorScheme.onPrimaryContainer)
                isSelected -> Triple(colorScheme.errorContainer, colorScheme.error, colorScheme.onErrorContainer)
                else -> Triple(colorScheme.surfaceContainerLow, Color.Transparent, colorScheme.onSurface)
            }
        }
        isSelected -> Triple(colorScheme.primaryContainer, colorScheme.primary, colorScheme.onPrimaryContainer)
        else -> Triple(colorScheme.surfaceContainerLow, Color.Transparent, colorScheme.onSurface)
    }

    // Material Expressive animated color transition
    val containerColor by animateColorAsState(
        targetValue = targetContainerColor,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "containerColor"
    )
    val borderColor by animateColorAsState(
        targetValue = targetBorderColor,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "borderColor"
    )

    val interactionSource = remember { MutableInteractionSource() }

    Surface(
        onClick = onSelect,
        shape = RoundedCornerShape(16.dp),
        color = containerColor,
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 52.dp)
            .border(1.dp, borderColor, RoundedCornerShape(16.dp))
            .pressScale(interactionSource, targetScale = 0.98f)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            // Letter badge
            Surface(
                shape = CircleShape,
                color = if (isSelected) colorScheme.primary else colorScheme.surfaceContainerHighest,
                modifier = Modifier.size(32.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = letter,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) colorScheme.onPrimary else colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(Modifier.width(14.dp))

            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                color = targetContentColor,
                modifier = Modifier.weight(1f)
            )

            if (mode == QuizMode.TUTOR && isAnswered && isCorrectOption) {
                Spacer(Modifier.width(8.dp))
                Icon(
                    painter = painterResource(Res.drawable.check),
                    contentDescription = "Correct",
                    tint = colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

private fun formatQuizSeconds(seconds: Int): String {
    val m = seconds / 60
    val s = seconds % 60
    return "${m.toString().padStart(2, '0')}:${s.toString().padStart(2, '0')}"
}
