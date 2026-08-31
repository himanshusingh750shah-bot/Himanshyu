package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.model.HabitStats
import com.example.ui.theme.EmeraldClean
import com.example.ui.theme.EmeraldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate900

@Composable
fun CircularStreakProgress(
    stats: HabitStats,
    language: AppLanguage,
    isDiscreet: Boolean,
    modifier: Modifier = Modifier
) {
    val animatedProgress = remember { Animatable(0f) }

    LaunchedEffect(stats.progressToNextMilestone) {
        animatedProgress.animateTo(
            targetValue = stats.progressToNextMilestone,
            animationSpec = tween(durationMillis = 800, easing = FastOutSlowInEasing)
        )
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("streak_card"),
        shape = RoundedCornerShape(24.dp),
        color = Slate900,
        tonalElevation = 4.dp,
        shadowElevation = 8.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Milestone Badge Pill
            val milestone = stats.currentMilestone
            val badgeTitle = when (language) {
                AppLanguage.HINGLISH -> milestone?.titleHi ?: "Sankalp Shuruwat"
                AppLanguage.HINDI -> milestone?.titleHi ?: "संकल्प शुरुआत"
                AppLanguage.ENGLISH -> milestone?.titleEn ?: "Day 0 - Journey Started"
            }

            val badgeIcon = getMilestoneIcon(milestone?.iconName)

            Row(
                modifier = Modifier
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                GoldPrimary.copy(alpha = 0.2f),
                                EmeraldClean.copy(alpha = 0.2f)
                            )
                        ),
                        shape = RoundedCornerShape(50)
                    )
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = badgeIcon,
                    contentDescription = "Milestone Rank",
                    tint = GoldPrimary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = badgeTitle,
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = GoldPrimary
                    )
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Main Circular Gauge
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(230.dp)
            ) {
                Canvas(modifier = Modifier.size(220.dp)) {
                    val strokeWidth = 14.dp.toPx()
                    val diameter = size.minDimension - strokeWidth
                    val topLeft = Offset(strokeWidth / 2, strokeWidth / 2)
                    val arcSize = Size(diameter, diameter)

                    // Track background
                    drawArc(
                        color = Slate800,
                        startAngle = 135f,
                        sweepAngle = 270f,
                        useCenter = false,
                        topLeft = topLeft,
                        size = arcSize,
                        style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                    )

                    // Active Progress Gradient Arc
                    val sweep = 270f * animatedProgress.value
                    if (sweep > 0) {
                        drawArc(
                            brush = Brush.sweepGradient(
                                0.0f to EmeraldClean,
                                0.7f to EmeraldLight,
                                1.0f to GoldPrimary
                            ),
                            startAngle = 135f,
                            sweepAngle = sweep,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                    }
                }

                // Inner Counter Display
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = if (isDiscreet) "DISCIPLINE" else when (language) {
                            AppLanguage.HINGLISH -> "CLEAN STREAK"
                            AppLanguage.HINDI -> "संयम काल"
                            AppLanguage.ENGLISH -> "CLEAN STREAK"
                        },
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 2.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "${stats.daysClean}",
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 62.sp,
                            color = EmeraldClean
                        )
                    )

                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> if (stats.daysClean == 1L) "DIN CLEAN" else "DINO SE CLEAN"
                            AppLanguage.HINDI -> if (stats.daysClean == 1L) "दिन संयम" else "दिनों से संयम"
                            AppLanguage.ENGLISH -> if (stats.daysClean == 1L) "DAY CLEAN" else "DAYS CLEAN"
                        },
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // Live Timer: Hours : Minutes : Seconds
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Slate800.copy(alpha = 0.8f),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = String.format(
                                "%02d:%02d:%02d",
                                stats.hoursClean,
                                stats.minutesClean,
                                stats.secondsClean
                            ),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Medium,
                                color = EmeraldLight
                            ),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Next Milestone Countdown Target
            stats.nextMilestone?.let { next ->
                val remainingDays = next.targetDays - stats.daysClean
                val nextTitle = when (language) {
                    AppLanguage.HINGLISH -> "${next.titleHi} (${next.targetDays} Din)"
                    AppLanguage.HINDI -> "${next.titleHi} (${next.targetDays} दिन)"
                    AppLanguage.ENGLISH -> "${next.titleEn} (${next.targetDays} Days)"
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate800.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = when (language) {
                                AppLanguage.HINGLISH -> "Agla Lakshya"
                                AppLanguage.HINDI -> "अगला लक्ष्य"
                                AppLanguage.ENGLISH -> "Next Milestone"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = nextTitle,
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = GoldPrimary.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = when (language) {
                                AppLanguage.HINGLISH -> "$remainingDays din bache"
                                AppLanguage.HINDI -> "$remainingDays दिन शेष"
                                AppLanguage.ENGLISH -> "$remainingDays days left"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = GoldPrimary
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

fun getMilestoneIcon(name: String?): ImageVector {
    return when (name) {
        "flag" -> Icons.Default.Flag
        "shield" -> Icons.Default.Shield
        "bolt" -> Icons.Default.Bolt
        "spa" -> Icons.Default.Spa
        "psychology" -> Icons.Default.Psychology
        "military_tech" -> Icons.Default.MilitaryTech
        "diamond" -> Icons.Default.Diamond
        "workspace_premium" -> Icons.Default.WorkspacePremium
        else -> Icons.Default.Shield
    }
}
