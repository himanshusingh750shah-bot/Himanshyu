package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.model.HabitStats
import com.example.data.model.Milestone
import com.example.data.model.MilestoneData
import com.example.ui.components.getMilestoneIcon
import com.example.ui.theme.EmeraldClean
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate850
import com.example.ui.theme.Slate900
import com.example.ui.theme.Slate950

@Composable
fun MilestonesScreen(
    stats: HabitStats,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val milestones = MilestoneData.allMilestones

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        Column {
            Text(
                text = when (language) {
                    AppLanguage.HINGLISH -> "Milestones & Biological Timeline"
                    AppLanguage.HINDI -> "उपलब्धियां एवं मस्तिष्क सुधार कालक्रम"
                    AppLanguage.ENGLISH -> "Milestones & Recovery Timeline"
                },
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = GoldPrimary
                )
            )
            Text(
                text = when (language) {
                    AppLanguage.HINGLISH -> "Clean rehne par sharir aur dimaag me aane wale badlav"
                    AppLanguage.HINDI -> "संयम काल के दौरान शरीर और मस्तिष्क में होने वाले लाभ"
                    AppLanguage.ENGLISH -> "Scientific timeline of brain rewiring & vitality restoration"
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Current Rank Banner
        Card(
            modifier = Modifier.fillMaxWidth().testTag("milestone_banner"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Slate900)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(GoldPrimary.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = getMilestoneIcon(stats.currentMilestone?.iconName),
                        contentDescription = "Rank",
                        tint = GoldPrimary,
                        modifier = Modifier.size(30.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "Aapka Current Rank:"
                            AppLanguage.HINDI -> "आपकी वर्तमान उपाधि:"
                            AppLanguage.ENGLISH -> "Current Rank:"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = stats.currentMilestone?.let {
                            if (language == AppLanguage.ENGLISH) it.titleEn else it.titleHi
                        } ?: "Day 0 - Foundation",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldPrimary
                        )
                    )
                    Text(
                        text = "${stats.daysClean} Days Clean Streak",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = EmeraldClean
                    )
                }
            }
        }

        // Milestone Cards List
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            milestones.forEach { milestone ->
                val isUnlocked = stats.daysClean >= milestone.targetDays
                val isCurrent = stats.currentMilestone?.id == milestone.id
                val isNext = stats.nextMilestone?.id == milestone.id

                MilestoneCardItem(
                    milestone = milestone,
                    isUnlocked = isUnlocked,
                    isCurrent = isCurrent,
                    isNext = isNext,
                    currentDaysClean = stats.daysClean,
                    language = language
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun MilestoneCardItem(
    milestone: Milestone,
    isUnlocked: Boolean,
    isCurrent: Boolean,
    isNext: Boolean,
    currentDaysClean: Long,
    language: AppLanguage
) {
    val cardColor = when {
        isCurrent -> Slate850
        isUnlocked -> Slate900
        else -> Slate950
    }

    val iconColor = if (isUnlocked) Color(milestone.colorHex) else Slate700

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(if (isUnlocked) iconColor.copy(alpha = 0.2f) else Slate800),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isUnlocked) getMilestoneIcon(milestone.iconName) else Icons.Default.Lock,
                            contentDescription = milestone.titleEn,
                            tint = iconColor,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = if (language == AppLanguage.ENGLISH) milestone.titleEn else milestone.titleHi,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (isUnlocked) MaterialTheme.colorScheme.onSurface else Slate700
                        )
                        Text(
                            text = "${milestone.targetDays} ${if (milestone.targetDays == 1) "Day" else "Days"} Target",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isUnlocked) GoldPrimary else Slate700
                        )
                    }
                }

                if (isUnlocked) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = EmeraldClean.copy(alpha = 0.2f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Unlocked",
                                tint = EmeraldClean,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Unlocked",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = EmeraldClean
                                )
                            )
                        }
                    }
                } else if (isNext) {
                    val daysLeft = milestone.targetDays - currentDaysClean
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = GoldPrimary.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = "$daysLeft days left",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = GoldPrimary
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (language == AppLanguage.ENGLISH) milestone.descEn else milestone.descHi,
                style = MaterialTheme.typography.bodySmall,
                color = if (isUnlocked) MaterialTheme.colorScheme.onSurfaceVariant else Slate700
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Biological Benefit highlight
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (isUnlocked) Slate800 else Slate900,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "🧬 Benefit: ${if (language == AppLanguage.ENGLISH) milestone.benefitEn else milestone.benefitHi}",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = if (isUnlocked) EmeraldClean else Slate700,
                        fontWeight = FontWeight.Medium
                    ),
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}
