package com.example.ui.screens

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CrisisAlert
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.DailyCheckIn
import com.example.data.model.AppLanguage
import com.example.data.model.HabitStats
import com.example.data.model.MonthSummary
import com.example.data.model.TextContent
import com.example.ui.components.CircularStreakProgress
import com.example.ui.theme.EmeraldClean
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate850
import com.example.ui.theme.Slate900
import com.example.ui.theme.Slate950
import com.example.ui.theme.SlipRose
import com.example.ui.theme.UrgeCyan
import com.example.ui.theme.UrgeCyanLight

@Composable
fun HomeScreen(
    stats: HabitStats,
    monthSummary: MonthSummary,
    todayCheckIn: DailyCheckIn?,
    language: AppLanguage,
    isDiscreet: Boolean,
    onOpenUrgeRelief: () -> Unit,
    onOpenRelapseDialog: () -> Unit,
    onOpenCheckInDialog: () -> Unit,
    onNavigateToMonthlyTracker: () -> Unit,
    onToggleLanguage: (AppLanguage) -> Unit,
    onToggleDiscreet: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showLanguageMenu by remember { mutableStateOf(false) }
    var quoteIndex by remember { mutableIntStateOf(0) }
    val quotes = TextContent.quotes
    val currentQuote = quotes[quoteIndex % quotes.size]

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // App Bar / Top Actions
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(GoldPrimary, EmeraldClean)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Shield,
                        contentDescription = "App Icon",
                        tint = Slate900,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = if (isDiscreet) "DISCIPLINE" else "Sankalp",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldPrimary,
                            letterSpacing = 1.sp
                        )
                    )
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "Aadat badlo, Jeevan badlo"
                            AppLanguage.HINDI -> "इंद्रिय संयम व शक्ति संचय"
                            AppLanguage.ENGLISH -> "Master Your Urges"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Top Action buttons (Language switcher, discreet toggle)
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onToggleDiscreet,
                    modifier = Modifier.testTag("discreet_mode_button")
                ) {
                    Icon(
                        imageVector = if (isDiscreet) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = "Toggle Discreet Mode",
                        tint = if (isDiscreet) GoldPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Box {
                    IconButton(
                        onClick = { showLanguageMenu = true },
                        modifier = Modifier.testTag("language_menu_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Language,
                            contentDescription = "Language",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    DropdownMenu(
                        expanded = showLanguageMenu,
                        onDismissRequest = { showLanguageMenu = false },
                        modifier = Modifier.background(Slate900)
                    ) {
                        DropdownMenuItem(
                            text = { Text("Hinglish", color = Color.White) },
                            onClick = {
                                onToggleLanguage(AppLanguage.HINGLISH)
                                showLanguageMenu = false
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("हिन्दी (Hindi)", color = Color.White) },
                            onClick = {
                                onToggleLanguage(AppLanguage.HINDI)
                                showLanguageMenu = false
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("English", color = Color.White) },
                            onClick = {
                                onToggleLanguage(AppLanguage.ENGLISH)
                                showLanguageMenu = false
                            }
                        )
                    }
                }
            }
        }

        // 1. Hero Circular Streak Progress Counter
        CircularStreakProgress(
            stats = stats,
            language = language,
            isDiscreet = isDiscreet
        )

        // 2. Primary Emergency Urge Relief (Sankalp Rakshak) Action Banner
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .clickable(onClick = onOpenUrgeRelief)
                .testTag("emergency_urge_button"),
            shape = RoundedCornerShape(20.dp),
            color = Slate900
        ) {
            Box(
                modifier = Modifier
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                UrgeCyan.copy(alpha = 0.35f),
                                Slate900
                            )
                        )
                    )
                    .padding(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(UrgeCyan.copy(alpha = 0.25f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.CrisisAlert,
                                contentDescription = "Urge Relief",
                                tint = UrgeCyanLight,
                                modifier = Modifier.size(26.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "🚨 Urge Relief (Urge Aane Par)"
                                    AppLanguage.HINDI -> "🚨 संकल्प रक्षक (इच्छा उठने पर)"
                                    AppLanguage.ENGLISH -> "🚨 Emergency Urge Relief"
                                },
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = UrgeCyanLight
                                )
                            )
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Breathing, 15m timer & challenges"
                                    AppLanguage.HINDI -> "4-7-8 प्राणायाम एवं 15 मिनट टाइमर"
                                    AppLanguage.ENGLISH -> "Breathing guide, 15m delay & reset"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = UrgeCyan
                    ) {
                        Text(
                            text = "HELP",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = Slate950
                            ),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        // 3. Quick Action Buttons Row: Log Relapse & Daily Pledge
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Log Relapse Button
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(onClick = onOpenRelapseDialog)
                    .testTag("log_relapse_button"),
                shape = RoundedCornerShape(16.dp),
                color = Slate900
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(SlipRose.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Log Slip",
                            tint = SlipRose,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = when (language) {
                                AppLanguage.HINGLISH -> "Slip Ho Gayi?"
                                AppLanguage.HINDI -> "फिसलन दर्ज करें"
                                AppLanguage.ENGLISH -> "Log Relapse"
                            },
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        Text(
                            text = when (language) {
                                AppLanguage.HINGLISH -> "Reset Timer"
                                AppLanguage.HINDI -> "पुनः शुरुआत"
                                AppLanguage.ENGLISH -> "Track Slip"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            color = SlipRose
                        )
                    }
                }
            }

            // Daily Pledge Button
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(onClick = onOpenCheckInDialog)
                    .testTag("daily_checkin_button"),
                shape = RoundedCornerShape(16.dp),
                color = Slate900
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(EmeraldClean.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.WbSunny,
                            contentDescription = "Daily Pledge",
                            tint = EmeraldClean,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = when (language) {
                                AppLanguage.HINGLISH -> "Daily Pledge"
                                AppLanguage.HINDI -> "दैनिक प्रतिज्ञा"
                                AppLanguage.ENGLISH -> "Daily Pledge"
                            },
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        Text(
                            text = if (todayCheckIn != null) "Done Today ✓" else "Not done yet",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            color = if (todayCheckIn != null) EmeraldClean else GoldPrimary
                        )
                    }
                }
            }
        }

        // 4. Monthly Tracker Quick Snapshot Card (Direct link to monthly analytics)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onNavigateToMonthlyTracker)
                .testTag("home_monthly_card"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Slate900)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.CalendarMonth,
                            contentDescription = "Calendar",
                            tint = GoldPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = when (language) {
                                AppLanguage.HINGLISH -> "Is Mahine Ka Record (${monthSummary.title})"
                                AppLanguage.HINDI -> "इस माह का रिकॉर्ड (${monthSummary.title})"
                                AppLanguage.ENGLISH -> "This Month's Record (${monthSummary.title})"
                            },
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Text(
                        text = "View All →",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = GoldPrimary
                        )
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        color = if (monthSummary.totalRelapses == 0) EmeraldDark.copy(alpha = 0.2f) else SlipRose.copy(alpha = 0.15f)
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Slips"
                                    AppLanguage.HINDI -> "फिसलन"
                                    AppLanguage.ENGLISH -> "Slips"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${monthSummary.totalRelapses} baar",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (monthSummary.totalRelapses == 0) EmeraldClean else SlipRose
                                )
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        color = Slate800
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Clean Din"
                                    AppLanguage.HINDI -> "संयम दिन"
                                    AppLanguage.ENGLISH -> "Clean Days"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${monthSummary.cleanDaysCount} din",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = EmeraldClean
                                )
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        color = GoldPrimary.copy(alpha = 0.15f)
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Success"
                                    AppLanguage.HINDI -> "सफलता दर"
                                    AppLanguage.ENGLISH -> "Clean %"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${monthSummary.cleanPercentage}%",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = GoldPrimary
                                )
                            )
                        }
                    }
                }
            }
        }

        // 5. Total Urges Defeated & Best Streak Badges Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Slate900,
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "Best Streak"
                            AppLanguage.HINDI -> "सर्वश्रेष्ठ संयम"
                            AppLanguage.ENGLISH -> "Best Streak"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${stats.bestStreakDays} Days",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldPrimary
                        )
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Slate900,
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "Urges Defeated"
                            AppLanguage.HINDI -> "इच्छाओं पर विजय"
                            AppLanguage.ENGLISH -> "Urges Won"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${stats.totalUrgesDefeated} Times",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = EmeraldClean
                        )
                    )
                }
            }
        }

        // 6. Today's Wisdom Quote Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Slate900)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.FormatQuote,
                            contentDescription = "Quote",
                            tint = GoldPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = when (language) {
                                AppLanguage.HINGLISH -> "Aaj Ka Sankalp Vichar"
                                AppLanguage.HINDI -> "आज का विचार"
                                AppLanguage.ENGLISH -> "Daily Affirmation"
                            },
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = GoldPrimary
                            )
                        )
                    }

                    IconButton(
                        onClick = { quoteIndex++ },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Change Quote",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> currentQuote.hinglish
                        AppLanguage.HINDI -> currentQuote.hi
                        AppLanguage.ENGLISH -> currentQuote.en
                    },
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "— ${currentQuote.author}",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}
