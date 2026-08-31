package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WavingHand
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.model.TextContent
import com.example.ui.components.BreathingGuideView
import com.example.ui.theme.EmeraldClean
import com.example.ui.theme.EmeraldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate850
import com.example.ui.theme.Slate900
import com.example.ui.theme.Slate950
import com.example.ui.theme.UrgeCyan
import com.example.ui.theme.UrgeCyanLight
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

@Composable
fun UrgePanicScreen(
    language: AppLanguage,
    onClose: () -> Unit,
    onUrgeOvercome: (intensity: Int, strategy: String, notes: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0: Timer, 1: Breathing, 2: Challenges
    var quoteIndex by remember { mutableIntStateOf(0) }

    // 15-minute urge surfing timer
    var timerRunning by remember { mutableStateOf(true) }
    var secondsRemaining by remember { mutableIntStateOf(15 * 60) } // 900 seconds

    LaunchedEffect(timerRunning) {
        while (isActive && timerRunning && secondsRemaining > 0) {
            delay(1000)
            secondsRemaining--
        }
    }

    val minutes = secondsRemaining / 60
    val seconds = secondsRemaining % 60
    val progress = (900 - secondsRemaining).toFloat() / 900f

    val quotes = TextContent.quotes
    val currentQuote = quotes[quoteIndex % quotes.size]

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("urge_panic_screen"),
        containerColor = Slate950
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header with Close
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "🚨 Urge Relief (Sankalp Rakshak)"
                            AppLanguage.HINDI -> "🚨 संकल्प रक्षक (आपातकालीन सहायता)"
                            AppLanguage.ENGLISH -> "🚨 Emergency Urge Relief"
                        },
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = UrgeCyanLight
                        )
                    )
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "Bas 10-15 minute ruko, ye ichha khud gayab ho jayegi!"
                            AppLanguage.HINDI -> "बस 10-15 मिनट रुकें, यह इच्छा स्वतः शांत हो जाएगी!"
                            AppLanguage.ENGLISH -> "Stay strong for 15 minutes. The wave will pass."
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                IconButton(
                    onClick = onClose,
                    modifier = Modifier.testTag("close_urge_screen_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Navigation Tabs (Timer, Breathing, Action Challenges)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Slate900, RoundedCornerShape(16.dp))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                TabButton(
                    selected = selectedTab == 0,
                    label = when (language) {
                        AppLanguage.HINGLISH -> "15m Timer"
                        AppLanguage.HINDI -> "15 मि. टाइमर"
                        AppLanguage.ENGLISH -> "15m Timer"
                    },
                    icon = Icons.Default.Timer,
                    onClick = { selectedTab = 0 },
                    modifier = Modifier.weight(1f)
                )
                TabButton(
                    selected = selectedTab == 1,
                    label = when (language) {
                        AppLanguage.HINGLISH -> "Breathing"
                        AppLanguage.HINDI -> "प्राणायाम"
                        AppLanguage.ENGLISH -> "Breathing"
                    },
                    icon = Icons.Default.SelfImprovement,
                    onClick = { selectedTab = 1 },
                    modifier = Modifier.weight(1f)
                )
                TabButton(
                    selected = selectedTab == 2,
                    label = when (language) {
                        AppLanguage.HINGLISH -> "Challenges"
                        AppLanguage.HINDI -> "चुनौतियां"
                        AppLanguage.ENGLISH -> "Actions"
                    },
                    icon = Icons.Default.FitnessCenter,
                    onClick = { selectedTab = 2 },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tab Content
            when (selectedTab) {
                0 -> {
                    // 15-Minute Urge Delay Timer
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Slate900)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Scientific Urge Surfing Timer"
                                    AppLanguage.HINDI -> "इच्छा सर्फिंग टाइमर (15 मिनट)"
                                    AppLanguage.ENGLISH -> "15-Minute Urge Delay Timer"
                                },
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = UrgeCyanLight
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Neuroscience kehti hai: Urge 15 minute baad peak karke gayab ho jati hai."
                                    AppLanguage.HINDI -> "शोध बताते हैं कि इच्छा 15 मिनट बाद स्वतः समाप्त हो जाती है।"
                                    AppLanguage.ENGLISH -> "Delay gratifications for 15 minutes to rewire dopamine circuits."
                                },
                                style = MaterialTheme.typography.labelSmall,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            // Large Countdown Clock
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = Slate850,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            ) {
                                Text(
                                    text = String.format("%02d:%02d", minutes, seconds),
                                    style = MaterialTheme.typography.displayMedium.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 54.sp,
                                        color = if (secondsRemaining < 60) EmeraldClean else GoldPrimary
                                    ),
                                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = EmeraldClean,
                                trackColor = Slate800
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Button(
                                    onClick = { timerRunning = !timerRunning },
                                    colors = ButtonDefaults.buttonColors(containerColor = Slate800),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(text = if (timerRunning) "Pause Timer" else "Resume Timer")
                                }

                                Button(
                                    onClick = { secondsRemaining = 15 * 60 },
                                    colors = ButtonDefaults.buttonColors(containerColor = Slate800),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(text = "Reset (15m)")
                                }
                            }
                        }
                    }
                }

                1 -> {
                    // 4-7-8 Breathing Guide
                    BreathingGuideView(
                        language = language,
                        onCompletedCycle = {
                            // Can trigger victory prompt
                        }
                    )
                }

                2 -> {
                    // Physical Quick Reset Challenges
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Slate900)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Immediate Action Challenges"
                                    AppLanguage.HINDI -> "तत्काल शारीरिक चुनौतियां"
                                    AppLanguage.ENGLISH -> "Physical State Shift Challenges"
                                },
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = GoldPrimary
                            )
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Dimag se dhyan hatane ke liye inme se koi ek karein:"
                                    AppLanguage.HINDI -> "मस्तिष्क से ध्यान हटाने के लिए इनमें से एक करें:"
                                    AppLanguage.ENGLISH -> "Pick one action right now to immediately break the trance:"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            EmergencyActionItem(
                                icon = Icons.Default.FitnessCenter,
                                title = when (language) {
                                    AppLanguage.HINGLISH -> "15 Rapid Pushups"
                                    AppLanguage.HINDI -> "15 तुरंत पुश-अप्स लगाएं"
                                    AppLanguage.ENGLISH -> "15 Rapid Pushups"
                                },
                                desc = when (language) {
                                    AppLanguage.HINGLISH -> "Blood flow ko muscles me divert karein."
                                    AppLanguage.HINDI -> "रक्त प्रवाह को मांसपेशियों की तरफ मोड़ें।"
                                    AppLanguage.ENGLISH -> "Diverts blood flow to large muscles."
                                },
                                color = GoldPrimary
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            EmergencyActionItem(
                                icon = Icons.Default.WaterDrop,
                                title = when (language) {
                                    AppLanguage.HINGLISH -> "Cold Water Splash"
                                    AppLanguage.HINDI -> "चेहरे और आंखों पर ठंडा पानी"
                                    AppLanguage.ENGLISH -> "Cold Water on Face & Eyes"
                                },
                                desc = when (language) {
                                    AppLanguage.HINGLISH -> "Diver's Reflex activate karke heart rate slow karta hai."
                                    AppLanguage.HINDI -> "डाइवर्स रिफ्लेक्स सक्रिय करके उत्तेजना शांत करता है।"
                                    AppLanguage.ENGLISH -> "Triggers mammalian dive reflex, dropping heart rate."
                                },
                                color = UrgeCyan
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            EmergencyActionItem(
                                icon = Icons.Default.WavingHand,
                                title = when (language) {
                                    AppLanguage.HINGLISH -> "Step Outside Room"
                                    AppLanguage.HINDI -> "कमरे से तुरंत बाहर निकलें"
                                    AppLanguage.ENGLISH -> "Leave The Room Instantly"
                                },
                                desc = when (language) {
                                    AppLanguage.HINGLISH -> "Akele mat rahiye. Drawing room ya balcony me jayein."
                                    AppLanguage.HINDI -> "अकेले न रहें। बालकनी या परिवार के पास जाएं।"
                                    AppLanguage.ENGLISH -> "Never stay alone in the trigger environment."
                                },
                                color = EmeraldClean
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            EmergencyActionItem(
                                icon = Icons.Default.LocalDrink,
                                title = when (language) {
                                    AppLanguage.HINGLISH -> "Drink 500ml Cold Water"
                                    AppLanguage.HINDI -> "एक बड़ा गिलास ठंडा पानी पिएं"
                                    AppLanguage.ENGLISH -> "Drink 500ml Cold Water"
                                },
                                desc = when (language) {
                                    AppLanguage.HINGLISH -> "Body ko instant hydration aur reset milta hai."
                                    AppLanguage.HINDI -> "शरीर को तुरंत शीतलता प्रदान करता है।"
                                    AppLanguage.ENGLISH -> "Gives an immediate physiological reset."
                                },
                                color = UrgeCyanLight
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Wisdom Quote Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Slate900)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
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
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Willpower Prerna"
                                    AppLanguage.HINDI -> "आत्मबल प्रेरणा"
                                    AppLanguage.ENGLISH -> "Willpower Quote"
                                },
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = GoldPrimary
                            )
                        }

                        IconButton(
                            onClick = { quoteIndex++ },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Next Quote",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> currentQuote.hinglish
                            AppLanguage.HINDI -> currentQuote.hi
                            AppLanguage.ENGLISH -> currentQuote.en
                        },
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "— ${currentQuote.author}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.align(Alignment.End)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Big Victory Button (Log Urge Overcome)
            Button(
                onClick = {
                    onUrgeOvercome(
                        4,
                        when (selectedTab) {
                            1 -> "4-7-8 Breathing"
                            2 -> "Physical Challenge"
                            else -> "15-Min Urge Delay"
                        },
                        "Stayed strong and overcame the impulse!"
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .testTag("urge_overcome_button"),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = EmeraldClean
                )
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Victory",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "Maine Jeet Hasil Ki! (Urge Overcome)"
                            AppLanguage.HINDI -> "मैंने जीत हासिल की! (इच्छा परास्त)"
                            AppLanguage.ENGLISH -> "I Overcame This Urge! 🎉"
                        },
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun TabButton(
    selected: Boolean,
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .padding(2.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        color = if (selected) UrgeCyan else Color.Transparent,
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                    fontSize = 11.sp,
                    color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@Composable
fun EmergencyActionItem(
    icon: ImageVector,
    title: String,
    desc: String,
    color: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Slate850, RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = color,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = desc,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
