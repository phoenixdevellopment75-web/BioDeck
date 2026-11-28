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

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.check
import biodeck.shared.generated.resources.clear
import biodeck.shared.generated.resources.flag
import biodeck.shared.generated.resources.school
import org.biodeck.data.biology.QuizResult
import org.biodeck.ui.pressScale
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun QuizResultScreen(
    result: QuizResult,
    onReviewErrors: () -> Unit,
    onRetake: () -> Unit,
    onDone: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = colorScheme.surface,
        topBar = {
            TopAppBar(
                title = { Text("Test Results", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = colorScheme.surface)
            )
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
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 600.dp)
                    .verticalScroll(scrollState)
                    .padding(20.dp)
            ) {
                Spacer(Modifier.height(10.dp))

                // Score Badge Dial (inspired by plan check up.jpg)
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(140.dp)
                        .clip(MaterialShapes.Cookie12Sided.toShape())
                        .background(
                            if (result.scorePercentage >= 80) colorScheme.primaryContainer
                            else if (result.scorePercentage >= 60) colorScheme.secondaryContainer
                            else colorScheme.errorContainer
                        )
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${result.scorePercentage}%",
                            style = MaterialTheme.typography.displayMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (result.scorePercentage >= 80) colorScheme.onPrimaryContainer
                                    else if (result.scorePercentage >= 60) colorScheme.onSecondaryContainer
                                    else colorScheme.onErrorContainer
                        )
                        Text(
                            text = "ACCURACY",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp,
                            color = colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                Text(
                    text = if (result.scorePercentage >= 80) "Exceptional Performance!"
                           else if (result.scorePercentage >= 60) "Good Effort, Keep Practicing!"
                           else "Needs Review and Revision",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onSurface
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = "Mode: ${result.mode.name} • Time Spent: ${result.timeSpentSeconds / 60}m ${result.timeSpentSeconds % 60}s",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorScheme.onSurfaceVariant
                )

                Spacer(Modifier.height(24.dp))

                // Score Breakdown Cards
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    MetricResultCard(
                        title = "Correct",
                        value = "${result.correctCount}",
                        icon = Res.drawable.check,
                        containerColor = colorScheme.primaryContainer,
                        contentColor = colorScheme.onPrimaryContainer,
                        modifier = Modifier.weight(1f)
                    )

                    val missedCount = result.totalQuestions - result.correctCount
                    MetricResultCard(
                        title = "Incorrect",
                        value = "$missedCount",
                        icon = Res.drawable.clear,
                        containerColor = if (missedCount > 0) colorScheme.errorContainer else colorScheme.surfaceContainerHigh,
                        contentColor = if (missedCount > 0) colorScheme.onErrorContainer else colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(Modifier.height(32.dp))

                // Actions
                if (result.missedQuestionIds.isNotEmpty()) {
                    Button(
                        onClick = onReviewErrors,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = colorScheme.error),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .pressScale()
                    ) {
                        Icon(painterResource(Res.drawable.flag), null, Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Review Missed Questions in Error Log",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(12.dp))
                }

                Button(
                    onClick = onRetake,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = colorScheme.primary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .pressScale()
                ) {
                    Icon(painterResource(Res.drawable.school), null, Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Practice Again",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(Modifier.height(12.dp))

                OutlinedButton(
                    onClick = onDone,
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .pressScale()
                ) {
                    Text("Done")
                }
            }
        }
    }
}

@Composable
private fun MetricResultCard(
    title: String,
    value: String,
    icon: org.jetbrains.compose.resources.DrawableResource,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        modifier = modifier.pressScale()
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = contentColor
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = contentColor.copy(alpha = 0.8f)
            )
        }
    }
}
