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

package org.biodeck.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.FloatingToolbarDefaults.ScreenOffset
import androidx.compose.material3.FloatingToolbarExitDirection
import androidx.compose.material3.HorizontalFloatingToolbar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.motionScheme
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.material3.ToggleButtonShapes
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.rememberTooltipState
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.fastForEach
import androidx.compose.ui.zIndex
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import androidx.window.core.layout.WindowSizeClass
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import org.biodeck.di.FlavorUI
import org.biodeck.ui.settingsScreen.SettingsScreenRoot
import org.biodeck.ui.settingsScreen.components.CreateTopicBottomSheet
import org.biodeck.ui.settingsScreen.viewModel.SettingsViewModel
import org.biodeck.ui.statsScreen.StatsScreenRoot
import org.biodeck.ui.statsScreen.viewModel.StatsViewModel
import org.biodeck.ui.theme.SeededTheme
import org.biodeck.ui.timerScreen.AlarmDialog
import org.biodeck.ui.timerScreen.TimerScreen
import org.biodeck.ui.timerScreen.viewModel.TimerAction
import org.biodeck.ui.timerScreen.viewModel.TimerMode
import org.biodeck.ui.timerScreen.viewModel.TimerViewModel
import org.biodeck.utils.onBack
import androidx.compose.runtime.LaunchedEffect
import biodeck.shared.generated.resources.Res
import biodeck.shared.generated.resources.book
import biodeck.shared.generated.resources.book_filled
import biodeck.shared.generated.resources.ic_launcher_monochrome
import biodeck.shared.generated.resources.learn
import biodeck.shared.generated.resources.monitoring
import biodeck.shared.generated.resources.monitoring_filled
import biodeck.shared.generated.resources.practice
import biodeck.shared.generated.resources.school
import biodeck.shared.generated.resources.school_filled
import biodeck.shared.generated.resources.settings
import biodeck.shared.generated.resources.settings_filled
import biodeck.shared.generated.resources.stats
import biodeck.shared.generated.resources.timer
import biodeck.shared.generated.resources.timer_filled
import biodeck.shared.generated.resources.timer_outlined
import org.biodeck.data.biology.BiologyRepository
import org.biodeck.data.biology.QuizMode
import org.biodeck.data.biology.QuizResult
import org.biodeck.ui.analytics.AnalyticsScreen
import org.biodeck.ui.analytics.AnalyticsViewModel
import org.biodeck.ui.learn.LearnScreen
import org.biodeck.ui.learn.LearnViewModel
import org.biodeck.ui.onboarding.OnboardingScreen
import org.biodeck.ui.onboarding.OnboardingViewModel
import org.biodeck.ui.practice.PracticeScreen
import org.biodeck.ui.practice.PracticeViewModel
import org.biodeck.ui.practice.errorlog.ErrorLogScreen
import org.biodeck.ui.practice.errorlog.ErrorLogViewModel
import org.biodeck.ui.practice.quiz.QuizActiveScreen
import org.biodeck.ui.practice.quiz.QuizActiveViewModel
import org.biodeck.ui.practice.quiz.QuizResultScreen
import org.biodeck.ui.reader.ReaderScreen
import org.biodeck.ui.reader.ReaderViewModel
import org.biodeck.ui.pressScale

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun AppScreen(
    isAODEnabled: Boolean,
    modifier: Modifier = Modifier,
    flavorUI: FlavorUI = koinInject(),
    timerViewModel: TimerViewModel = koinViewModel(),
    settingsViewModel: SettingsViewModel = koinViewModel(),
    statsViewModel: StatsViewModel = koinViewModel(),
    biologyRepository: BiologyRepository = koinInject()
) {
    val timerMode by timerViewModel.timerMode.collectAsStateWithLifecycle()
    val isAlarmRinging by timerViewModel.isAlarmRinging.collectAsStateWithLifecycle()
    val settingsState by settingsViewModel.settingsState.collectAsStateWithLifecycle()
    val currentTopic by timerViewModel.currentTopic.collectAsStateWithLifecycle()
    val isPlus by settingsViewModel.isPlus.collectAsStateWithLifecycle()
    val onboardingCompleted by biologyRepository.isOnboardingCompleted().collectAsStateWithLifecycle(initialValue = null)

    val layoutDirection = LocalLayoutDirection.current
    val motionScheme = motionScheme
    val windowSizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val systemBarsInsets = WindowInsets.systemBars.asPaddingValues()
    val cutoutInsets = WindowInsets.displayCutout.asPaddingValues()

    val backStack = timerViewModel.rootBackstack
    val toolbarScrollBehavior = FloatingToolbarDefaults.exitAlwaysScrollBehavior(
        FloatingToolbarExitDirection.Bottom
    )

    if (onboardingCompleted == null) {
        val splashColorScheme = colorScheme
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .background(splashColorScheme.surface)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(88.dp)
                    .clip(MaterialShapes.Sunny.toShape())
                    .background(splashColorScheme.primaryContainer)
            ) {
                Icon(
                    painter = painterResource(Res.drawable.ic_launcher_monochrome),
                    contentDescription = "BioDeck Logo",
                    tint = splashColorScheme.onPrimaryContainer,
                    modifier = Modifier.size(52.dp)
                )
            }
        }
        return
    }

    if (onboardingCompleted == false) {
        val onboardingVm: OnboardingViewModel = koinViewModel()
        OnboardingScreen(
            viewModel = onboardingVm,
            onComplete = {
                backStack.clear()
                backStack.add(Screen.Learn)
            }
        )
        return
    }

    val mainScreens = remember {
        listOf(
            NavItem(
                Screen.Learn,
                Res.drawable.book,
                Res.drawable.book_filled,
                Res.string.learn
            ) {},
            NavItem(
                Screen.Practice,
                Res.drawable.school,
                Res.drawable.school_filled,
                Res.string.practice
            ) {},
            NavItem(
                Screen.Timer,
                Res.drawable.timer_outlined,
                Res.drawable.timer_filled,
                Res.string.timer
            ) {},
            NavItem(
                Screen.Analytics,
                Res.drawable.monitoring,
                Res.drawable.monitoring_filled,
                Res.string.stats
            ) {},
            NavItem(
                Screen.Settings.Main,
                Res.drawable.settings,
                Res.drawable.settings_filled,
                Res.string.settings
            ) { settingsViewModel.backStack.removeRange(1, settingsViewModel.backStack.size) }
        )
    }

    var showPaywall by remember { mutableStateOf(false) }
    val setShowPaywall = remember { { show: Boolean -> showPaywall = show } }

    CompositionLocalProvider(
        LocalIsPlus provides isPlus,
        LocalSetShowPaywall provides setShowPaywall
    ) {
        Scaffold(
            contentWindowInsets = LocalContentWindowInsets.current(),
            bottomBar = {
                val currentScreen = backStack.lastOrNull()
                val hideBottomBar = currentScreen is Screen.AOD ||
                        currentScreen is Screen.Onboarding ||
                        currentScreen is Screen.Reader ||
                        currentScreen is Screen.QuizActive

                AnimatedVisibility(
                    visible = !hideBottomBar,
                    enter = slideInVertically(
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessLow
                        )
                    ) { it } + fadeIn(
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioNoBouncy,
                            stiffness = Spring.StiffnessLow
                        )
                    ),
                    exit = slideOutVertically(
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioNoBouncy,
                            stiffness = Spring.StiffnessMediumLow
                        )
                    ) { it } + fadeOut(
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioNoBouncy,
                            stiffness = Spring.StiffnessMediumLow
                        )
                    )
                ) {
                    val wide = remember {
                        windowSizeClass.isWidthAtLeastBreakpoint(
                            WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND
                        )
                    }

                    SeededTheme(currentTopic.color) {
                        val colorScheme = colorScheme
                        val focusFraction by animateFloatAsState(
                            if (timerMode == TimerMode.FOCUS) 0f else 1f
                        )
                        val primary = lerp(colorScheme.primary, colorScheme.tertiary, focusFraction)
                        val onPrimary =
                            lerp(colorScheme.onPrimary, colorScheme.onTertiary, focusFraction)
                        val primaryContainer =
                            lerp(
                                colorScheme.primaryContainer,
                                colorScheme.tertiaryContainer,
                                focusFraction
                            )
                        val onPrimaryContainer =
                            lerp(
                                colorScheme.onPrimaryContainer,
                                colorScheme.onTertiaryContainer,
                                focusFraction
                            )

                        Box(
                            Modifier
                                .fillMaxWidth()
                                .padding(
                                    start = cutoutInsets.calculateStartPadding(layoutDirection),
                                    end = cutoutInsets.calculateEndPadding(layoutDirection)
                                ),
                            Alignment.Center
                        ) {
                            HorizontalFloatingToolbar(
                                expanded = true,
                                scrollBehavior = toolbarScrollBehavior,
                                colors = FloatingToolbarDefaults.vibrantFloatingToolbarColors(
                                    toolbarContainerColor = primaryContainer,
                                    toolbarContentColor = onPrimaryContainer
                                ),
                                modifier = Modifier
                                    .padding(
                                        top = ScreenOffset,
                                        bottom = systemBarsInsets.calculateBottomPadding()
                                                + ScreenOffset
                                    )
                                    .zIndex(1f)
                                    .graphicsLayer { clip = false }
                            ) {
                                mainScreens.fastForEach { item ->
                                    val selected by remember {
                                        derivedStateOf {
                                            val current = backStack.lastOrNull()
                                            when (item.route) {
                                                Screen.Learn -> current is Screen.Learn || current is Screen.Reader
                                                Screen.Practice -> current is Screen.Practice || current is Screen.QuizActive || current is Screen.QuizResultScreen || current is Screen.ErrorLog
                                                Screen.Timer -> current is Screen.Timer
                                                Screen.Analytics -> current is Screen.Analytics
                                                Screen.Settings.Main -> current is Screen.Settings
                                                else -> current == item.route
                                            }
                                        }
                                    }
                                    TooltipBox(
                                        positionProvider =
                                            TooltipDefaults.rememberTooltipPositionProvider(
                                                TooltipAnchorPosition.Above
                                            ),
                                        tooltip = { PlainTooltip { Text(stringResource(item.label)) } },
                                        state = rememberTooltipState()
                                    ) {
                                        ToggleButton(
                                            checked = selected,
                                            onCheckedChange = if (!selected) {
                                                {
                                                    while (backStack.size > 1) {
                                                        backStack.removeLast()
                                                    }
                                                    if (item.route == Screen.Learn) {
                                                        if (backStack.isEmpty()) backStack.add(Screen.Learn)
                                                        else backStack[0] = Screen.Learn
                                                    } else {
                                                        backStack[0] = Screen.Learn
                                                        backStack.add(item.route)
                                                    }
                                                }
                                            } else {
                                                { item.onNavigateHome() }
                                            },
                                            colors = ToggleButtonDefaults.colors(
                                                containerColor = primaryContainer,
                                                contentColor = onPrimaryContainer,
                                                checkedContainerColor = primary,
                                                checkedContentColor = onPrimary
                                            ),
                                            shapes = ToggleButtonShapes(
                                                CircleShape,
                                                CircleShape,
                                                CircleShape
                                            ),
                                            modifier = Modifier
                                                .height(56.dp)
                                                .pressScale()
                                        ) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Icon(
                                                    painterResource(if (selected) item.selectedIcon else item.unselectedIcon),
                                                    stringResource(item.label)
                                                )
                                                AnimatedVisibility(
                                                    visible = selected || wide,
                                                    enter = expandHorizontally(
                                                        animationSpec = spring(
                                                            dampingRatio = Spring.DampingRatioMediumBouncy,
                                                            stiffness = Spring.StiffnessLow
                                                        )
                                                    ) + fadeIn(
                                                        animationSpec = spring(
                                                            dampingRatio = Spring.DampingRatioNoBouncy,
                                                            stiffness = Spring.StiffnessLow
                                                        )
                                                    ),
                                                    exit = shrinkHorizontally(
                                                        animationSpec = spring(
                                                            dampingRatio = Spring.DampingRatioNoBouncy,
                                                            stiffness = Spring.StiffnessMediumLow
                                                        )
                                                    ) + fadeOut(
                                                        animationSpec = spring(
                                                            dampingRatio = Spring.DampingRatioNoBouncy,
                                                            stiffness = Spring.StiffnessMediumLow
                                                        )
                                                    )
                                                ) {
                                                    Text(
                                                        text = stringResource(item.label),
                                                        fontSize = 16.sp,
                                                        lineHeight = 24.sp,
                                                        maxLines = 1,
                                                        softWrap = false,
                                                        overflow = TextOverflow.Clip,
                                                        modifier = Modifier.padding(start = ButtonDefaults.IconSpacing)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            },
            modifier = modifier
        ) { contentPadding ->
            val aodInteractionSource = remember { MutableInteractionSource() }
            SharedTransitionLayout {
                NavDisplay(
                    backStack = backStack,
                    onBack = backStack::onBack,
                    transitionSpec = {
                        fadeIn(motionScheme.defaultEffectsSpec())
                            .togetherWith(fadeOut(motionScheme.defaultEffectsSpec()))
                    },
                    popTransitionSpec = {
                        fadeIn(motionScheme.defaultEffectsSpec())
                            .togetherWith(fadeOut(motionScheme.defaultEffectsSpec()))
                    },
                    predictivePopTransitionSpec = {
                        fadeIn(motionScheme.defaultEffectsSpec())
                            .togetherWith(fadeOut(motionScheme.defaultEffectsSpec()))
                    },
                    entryProvider = entryProvider {
                        entry<Screen.Onboarding> {
                            val onboardingVm: OnboardingViewModel = koinViewModel()
                            OnboardingScreen(
                                viewModel = onboardingVm,
                                onComplete = {
                                    backStack.clear()
                                    backStack.add(Screen.Learn)
                                }
                            )
                        }

                        entry<Screen.Learn> {
                            val learnVm: LearnViewModel = koinViewModel()
                            LearnScreen(
                                viewModel = learnVm,
                                onOpenChapter = { chapterId ->
                                    backStack.add(Screen.Reader(chapterId))
                                },
                                onStartPractice = {
                                    while (backStack.size > 1) backStack.removeLast()
                                    backStack[0] = Screen.Learn
                                    backStack.add(Screen.Practice)
                                },
                                contentPadding = contentPadding
                            )
                        }

                        entry<Screen.Reader> { key ->
                            val readerVm: ReaderViewModel = koinViewModel()
                            ReaderScreen(
                                chapterId = key.chapterId,
                                viewModel = readerVm,
                                timerViewModel = timerViewModel,
                                onBack = {
                                    if (backStack.size > 1) backStack.removeLastOrNull()
                                }
                            )
                        }

                        entry<Screen.Practice> {
                            val practiceVm: PracticeViewModel = koinViewModel()
                            PracticeScreen(
                                viewModel = practiceVm,
                                onStartQuiz = { mode, unitIds, count ->
                                    backStack.add(
                                        Screen.QuizActive(
                                            mode = mode,
                                            unitIds = unitIds,
                                            questionCount = count
                                        )
                                    )
                                },
                                onOpenErrorLog = {
                                    backStack.add(Screen.ErrorLog)
                                },
                                contentPadding = contentPadding
                            )
                        }

                        entry<Screen.QuizActive> { key ->
                            val quizVm: QuizActiveViewModel = koinViewModel()
                            QuizActiveScreen(
                                mode = key.mode,
                                unitIds = key.unitIds.ifEmpty { null },
                                chapterIds = key.chapterIds.ifEmpty { null },
                                count = key.questionCount,
                                viewModel = quizVm,
                                onQuizCompleted = { result ->
                                    biologyRepository.latestQuizResult = result
                                    if (backStack.size > 1) backStack.removeLastOrNull()
                                    backStack.add(Screen.QuizResultScreen(result.id))
                                },
                                onBack = {
                                    if (backStack.size > 1) backStack.removeLastOrNull()
                                }
                            )
                        }

                        entry<Screen.QuizResultScreen> { key ->
                            val result = biologyRepository.latestQuizResult ?: QuizResult(
                                id = key.resultId,
                                timestamp = System.currentTimeMillis(),
                                mode = QuizMode.EXAM,
                                unitIds = emptyList(),
                                totalQuestions = 0,
                                correctCount = 0,
                                timeSpentSeconds = 0
                            )
                            QuizResultScreen(
                                result = result,
                                onReviewErrors = {
                                    if (backStack.size > 1) backStack.removeLastOrNull()
                                    backStack.add(Screen.ErrorLog)
                                },
                                onRetake = {
                                    if (backStack.size > 1) backStack.removeLastOrNull()
                                    backStack.add(Screen.Practice)
                                },
                                onDone = {
                                    while (backStack.size > 1) {
                                        backStack.removeLast()
                                    }
                                }
                            )
                        }

                        entry<Screen.ErrorLog> {
                            val errorLogVm: ErrorLogViewModel = koinViewModel()
                            ErrorLogScreen(
                                viewModel = errorLogVm,
                                onPracticeErrors = { mode, count ->
                                    backStack.add(Screen.QuizActive(mode = mode, questionCount = count))
                                },
                                onBack = {
                                    if (backStack.size > 1) backStack.removeLastOrNull()
                                }
                            )
                        }

                        entry<Screen.Analytics> {
                            val analyticsVm: AnalyticsViewModel = koinViewModel()
                            AnalyticsScreen(
                                viewModel = analyticsVm,
                                contentPadding = contentPadding
                            )
                        }

                        entry<Screen.Timer> {
                            val topics by settingsViewModel.allTopics.collectAsStateWithLifecycle()
                            var showCreateTopicSheet by remember { mutableStateOf(false) }

                            if (showCreateTopicSheet) {
                                CreateTopicBottomSheet(
                                    topics = topics,
                                    setShowSheet = { showCreateTopicSheet = it },
                                    onAction = settingsViewModel::onAction,
                                    setAsCurrent = true
                                )
                            }

                            val timerState by timerViewModel.timerState.collectAsStateWithLifecycle()
                            val progress by timerViewModel.progress.collectAsStateWithLifecycle()

                            TimerScreen(
                                timerState = timerState,
                                topics = topics,
                                currentTopic = currentTopic,
                                contentPadding = contentPadding,
                                progress = { progress },
                                onAction = timerViewModel::onAction,
                                onAddTopic = { showCreateTopicSheet = true },
                                onOpenTopicSettings = {
                                    if (backStack.size < 2) backStack.add(Screen.Settings.Main)
                                    else backStack[1] = Screen.Settings.Main
                                    settingsViewModel.backStack.clear()
                                    settingsViewModel.backStack.add(Screen.Settings.Main)
                                    settingsViewModel.backStack.add(Screen.Settings.Topics)
                                },
                                modifier = if (isAODEnabled) Modifier
                                    .clickable(
                                        interactionSource = aodInteractionSource,
                                        onClick = {
                                            if (!timerState.timerRunning)
                                                timerViewModel.onAction(TimerAction.ToggleTimer)
                                            if (backStack.size < 2)
                                                backStack.add(Screen.AOD)
                                        }
                                    )
                                else Modifier
                            )
                        }

                        entry<Screen.AOD> {
                            val timerState by timerViewModel.timerState.collectAsStateWithLifecycle()
                            val progress by timerViewModel.progress.collectAsStateWithLifecycle()

                            AlwaysOnDisplay(
                                timerState = timerState,
                                secureAod = settingsState.secureAod,
                                progress = { progress },
                                modifier = if (isAODEnabled) Modifier
                                    .clickable(
                                        interactionSource = aodInteractionSource,
                                        indication = null,
                                        onClick = { if (backStack.size > 1) backStack.removeLastOrNull() }
                                    )
                                    .hideCursor()
                                else Modifier
                            )
                        }

                        entry<Screen.Settings.Main> {
                            SettingsScreenRoot(contentPadding = contentPadding)
                        }

                        entry<Screen.Stats.Main> {
                            StatsScreenRoot(
                                contentPadding = contentPadding,
                                focusGoal = settingsState.focusGoal
                            )
                        }
                    }
                )
            }
        }

        AnimatedVisibility(
            visible = isAlarmRinging,
            enter = fadeIn(motionScheme.defaultEffectsSpec()) + slideInVertically(motionScheme.slowSpatialSpec()) { -it },
            exit = fadeOut(motionScheme.defaultEffectsSpec()) + slideOutVertically(motionScheme.slowSpatialSpec()) { -it }
        ) {
            AlarmDialog {
                timerViewModel.onAction(TimerAction.StopAlarm)
            }
        }

        AnimatedVisibility(
            showPaywall,
            enter = slideInVertically { it },
            exit = slideOutVertically { it }
        ) {
            flavorUI.bioDeckPlusPaywallDialog(isPlus) { showPaywall = false }
        }
    }
}

val LocalContentWindowInsets = compositionLocalOf {
    @Composable { ScaffoldDefaults.contentWindowInsets }
}

@Composable
fun topBarWindowInsets(): WindowInsets =
    LocalContentWindowInsets
        .current()
        .only(WindowInsetsSides.Horizontal + WindowInsetsSides.Top)
