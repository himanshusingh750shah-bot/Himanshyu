package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CrisisAlert
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalLibrary
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.AppLanguage
import com.example.ui.screens.DailyCheckInDialog
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.KnowledgeScreen
import com.example.ui.screens.MilestonesScreen
import com.example.ui.screens.MonthlyTrackerScreen
import com.example.ui.screens.RelapseDialog
import com.example.ui.screens.RelapseEncouragementDialog
import com.example.ui.screens.UrgePanicScreen
import com.example.ui.theme.EmeraldClean
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate900
import com.example.ui.theme.Slate950
import com.example.ui.theme.UrgeCyan
import com.example.ui.viewmodel.HabitViewModel

@Composable
fun MainApp(
    viewModel: HabitViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val habitStats by viewModel.habitStats.collectAsStateWithLifecycle()
    val monthSummary by viewModel.currentMonthSummary.collectAsStateWithLifecycle()
    val monthComparison by viewModel.monthComparison.collectAsStateWithLifecycle()
    val todayCheckIn by viewModel.todayCheckIn.collectAsStateWithLifecycle()
    val language by viewModel.language.collectAsStateWithLifecycle()
    val isDiscreet by viewModel.isDiscreetMode.collectAsStateWithLifecycle()

    val showRelapseDialog by viewModel.showRelapseDialog.collectAsStateWithLifecycle()
    val showUrgeScreen by viewModel.showUrgeScreen.collectAsStateWithLifecycle()
    val showCheckInDialog by viewModel.showCheckInDialog.collectAsStateWithLifecycle()
    val showEncouragement by viewModel.showRelapseEncouragement.collectAsStateWithLifecycle()

    var selectedTab by remember { mutableIntStateOf(0) } // 0: Home, 1: Monthly Track, 2: Milestones, 3: Knowledge
    var customLogTimestamp by remember { mutableLongStateOf(System.currentTimeMillis()) }

    // If Emergency Urge Relief screen is triggered, display it in full view
    if (showUrgeScreen) {
        UrgePanicScreen(
            language = language,
            onClose = { viewModel.closeUrgeScreen() },
            onUrgeOvercome = { intensity, strategy, notes ->
                viewModel.logUrgeDefeated(intensity, strategy, notes)
            }
        )
    } else {
        Scaffold(
            modifier = modifier
                .fillMaxSize()
                .testTag("main_app_scaffold"),
            containerColor = Slate950,
            bottomBar = {
                NavigationBar(
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .testTag("main_bottom_nav"),
                    containerColor = Slate900,
                    tonalElevation = 8.dp
                ) {
                    // Tab 0: Home / Sankalp
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Shield,
                                contentDescription = "Home"
                            )
                        },
                        label = {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Sankalp"
                                    AppLanguage.HINDI -> "संकल्प"
                                    AppLanguage.ENGLISH -> "Streak"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (selectedTab == 0) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 10.sp
                                )
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Slate950,
                            selectedTextColor = GoldPrimary,
                            indicatorColor = GoldPrimary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("nav_home")
                    )

                    // Tab 1: Monthly Tracking (mahina tracking)
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.CalendarMonth,
                                contentDescription = "Monthly Tracker"
                            )
                        },
                        label = {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Mahina Track"
                                    AppLanguage.HINDI -> "मासिक विवरण"
                                    AppLanguage.ENGLISH -> "Monthly"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (selectedTab == 1) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 10.sp
                                )
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Slate950,
                            selectedTextColor = GoldPrimary,
                            indicatorColor = GoldPrimary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("nav_monthly")
                    )

                    // Tab 2: Milestones
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.EmojiEvents,
                                contentDescription = "Milestones"
                            )
                        },
                        label = {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Milestones"
                                    AppLanguage.HINDI -> "उपलब्धियां"
                                    AppLanguage.ENGLISH -> "Ranks"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (selectedTab == 2) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 10.sp
                                )
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Slate950,
                            selectedTextColor = GoldPrimary,
                            indicatorColor = GoldPrimary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("nav_milestones")
                    )

                    // Tab 3: Knowledge & Tips
                    NavigationBarItem(
                        selected = selectedTab == 3,
                        onClick = { selectedTab = 3 },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.LocalLibrary,
                                contentDescription = "Knowledge"
                            )
                        },
                        label = {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Gyan"
                                    AppLanguage.HINDI -> "ज्ञान"
                                    AppLanguage.ENGLISH -> "Knowledge"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (selectedTab == 3) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 10.sp
                                )
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Slate950,
                            selectedTextColor = GoldPrimary,
                            indicatorColor = GoldPrimary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("nav_knowledge")
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (selectedTab) {
                    0 -> HomeScreen(
                        stats = habitStats,
                        monthSummary = monthSummary,
                        todayCheckIn = todayCheckIn,
                        language = language,
                        isDiscreet = isDiscreet,
                        onOpenUrgeRelief = { viewModel.openUrgeScreen() },
                        onOpenRelapseDialog = {
                            customLogTimestamp = System.currentTimeMillis()
                            viewModel.openRelapseDialog()
                        },
                        onOpenCheckInDialog = { viewModel.openCheckInDialog() },
                        onNavigateToMonthlyTracker = { selectedTab = 1 },
                        onToggleLanguage = { lang -> viewModel.setLanguage(lang) },
                        onToggleDiscreet = { viewModel.toggleDiscreetMode() }
                    )

                    1 -> MonthlyTrackerScreen(
                        monthSummary = monthSummary,
                        monthComparison = monthComparison,
                        language = language,
                        onPreviousMonth = { viewModel.goToPreviousMonth() },
                        onNextMonth = { viewModel.goToNextMonth() },
                        onCurrentMonth = { viewModel.goToCurrentMonth() },
                        onLogRelapseForDate = { dateTs ->
                            customLogTimestamp = dateTs
                            viewModel.openRelapseDialog()
                        },
                        onDeleteRelapse = { id -> viewModel.deleteRelapse(id) }
                    )

                    2 -> MilestonesScreen(
                        stats = habitStats,
                        language = language
                    )

                    3 -> KnowledgeScreen(
                        language = language
                    )
                }
            }
        }
    }

    // Relapse Logger Dialog
    if (showRelapseDialog) {
        RelapseDialog(
            language = language,
            initialTimestamp = customLogTimestamp,
            onDismiss = { viewModel.closeRelapseDialog() },
            onConfirm = { timestamp, trigger, location, mood, notes ->
                viewModel.logRelapse(timestamp, trigger, location, mood, notes)
            }
        )
    }

    // Post-Relapse Encouragement Dialog
    if (showEncouragement) {
        RelapseEncouragementDialog(
            language = language,
            onDismiss = { viewModel.closeRelapseEncouragement() }
        )
    }

    // Daily Pledge / Check-In Dialog
    if (showCheckInDialog) {
        DailyCheckInDialog(
            language = language,
            onDismiss = { viewModel.closeCheckInDialog() },
            onSubmit = { pledge, urge, mood, note ->
                viewModel.submitDailyCheckIn(pledge, urge, mood, note)
            }
        )
    }
}
