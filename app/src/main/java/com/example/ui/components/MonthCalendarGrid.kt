package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.model.DayStatus
import com.example.data.model.MonthSummary
import com.example.ui.theme.EmeraldClean
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate850
import com.example.ui.theme.Slate900
import com.example.ui.theme.SlipRose
import java.util.Calendar

@Composable
fun MonthCalendarGrid(
    monthSummary: MonthSummary,
    language: AppLanguage,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onDayClick: (DayStatus) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("month_calendar_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Slate900)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Month Header with Prev / Next Navigation
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onPreviousMonth,
                    modifier = Modifier.testTag("prev_month_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Previous Month",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = monthSummary.title,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "Mahine Ka Record"
                            AppLanguage.HINDI -> "मासिक विवरण"
                            AppLanguage.ENGLISH -> "Monthly Overview"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                IconButton(
                    onClick = onNextMonth,
                    modifier = Modifier.testTag("next_month_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Next Month",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Monthly 3-Stat Summary Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // 1. Total Relapses in Month
                MonthlyMetricBadge(
                    modifier = Modifier.weight(1f),
                    label = when (language) {
                        AppLanguage.HINGLISH -> "Relapses"
                        AppLanguage.HINDI -> "फिसलन"
                        AppLanguage.ENGLISH -> "Relapses"
                    },
                    value = "${monthSummary.totalRelapses} ${if (monthSummary.totalRelapses == 1) "baar" else "baar"}",
                    valueColor = if (monthSummary.totalRelapses == 0) EmeraldClean else SlipRose,
                    bgColor = if (monthSummary.totalRelapses == 0) EmeraldDark.copy(alpha = 0.2f) else SlipRose.copy(alpha = 0.15f)
                )

                // 2. Clean Days Count
                MonthlyMetricBadge(
                    modifier = Modifier.weight(1f),
                    label = when (language) {
                        AppLanguage.HINGLISH -> "Clean Din"
                        AppLanguage.HINDI -> "संयम दिन"
                        AppLanguage.ENGLISH -> "Clean Days"
                    },
                    value = "${monthSummary.cleanDaysCount} din",
                    valueColor = EmeraldClean,
                    bgColor = Slate800
                )

                // 3. Success Rate %
                MonthlyMetricBadge(
                    modifier = Modifier.weight(1f),
                    label = when (language) {
                        AppLanguage.HINGLISH -> "Success"
                        AppLanguage.HINDI -> "सफलता दर"
                        AppLanguage.ENGLISH -> "Success"
                    },
                    value = "${monthSummary.cleanPercentage}%",
                    valueColor = GoldPrimary,
                    bgColor = GoldPrimary.copy(alpha = 0.15f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Days of week header (Mon to Sun)
            val weekDayLabels = when (language) {
                AppLanguage.HINDI -> listOf("सोम", "मंगल", "बुध", "गुरु", "शुक्र", "शनि", "रवि")
                else -> listOf("M", "T", "W", "T", "F", "S", "S")
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                weekDayLabels.forEach { label ->
                    Text(
                        text = label,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = Slate700
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Calculate starting day of week for the 1st day of the month
            val firstDayCal = Calendar.getInstance().apply {
                set(monthSummary.year, monthSummary.month - 1, 1)
            }
            // Calendar.DAY_OF_WEEK: Sunday is 1, Monday is 2, etc.
            // Convert to Monday = 0, Sunday = 6
            val startingDayOfWeek = when (val dow = firstDayCal.get(Calendar.DAY_OF_WEEK)) {
                Calendar.MONDAY -> 0
                Calendar.TUESDAY -> 1
                Calendar.WEDNESDAY -> 2
                Calendar.THURSDAY -> 3
                Calendar.FRIDAY -> 4
                Calendar.SATURDAY -> 5
                Calendar.SUNDAY -> 6
                else -> (dow + 5) % 7
            }

            // Render Calendar Matrix in 7-column rows
            val allDays = monthSummary.days
            val totalCells = startingDayOfWeek + allDays.size
            val rowCount = (totalCells + 6) / 7

            for (rowIndex in 0 until rowCount) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    for (colIndex in 0..6) {
                        val cellIndex = rowIndex * 7 + colIndex
                        val dayIndex = cellIndex - startingDayOfWeek

                        if (dayIndex in allDays.indices) {
                            val dayStatus = allDays[dayIndex]
                            CalendarDayCell(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(horizontal = 2.dp),
                                dayStatus = dayStatus,
                                onClick = { onDayClick(dayStatus) }
                            )
                        } else {
                            // Empty placeholder cell
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Calendar Legend
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LegendItem(color = EmeraldClean, label = if (language == AppLanguage.ENGLISH) "Clean" else "Clean Din")
                Spacer(modifier = Modifier.width(16.dp))
                LegendItem(color = SlipRose, label = if (language == AppLanguage.ENGLISH) "Relapse" else "Slip / Relapse")
                Spacer(modifier = Modifier.width(16.dp))
                LegendItem(color = GoldPrimary, label = if (language == AppLanguage.ENGLISH) "Today" else "Aaj")
            }
        }
    }
}

@Composable
fun CalendarDayCell(
    dayStatus: DayStatus,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cellBgColor = when {
        dayStatus.isFuture -> Color.Transparent
        dayStatus.relapsesCount > 0 -> SlipRose.copy(alpha = 0.25f)
        dayStatus.isClean -> EmeraldDark.copy(alpha = 0.35f)
        else -> Slate850
    }

    val borderColor = when {
        dayStatus.isToday -> GoldPrimary
        dayStatus.relapsesCount > 0 -> SlipRose
        dayStatus.isClean -> EmeraldClean.copy(alpha = 0.4f)
        else -> Color.Transparent
    }

    val textColor = when {
        dayStatus.isFuture -> Slate700
        dayStatus.relapsesCount > 0 -> SlipRose
        dayStatus.isClean -> EmeraldClean
        else -> MaterialTheme.colorScheme.onSurface
    }

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(8.dp))
            .background(cellBgColor)
            .border(
                width = if (dayStatus.isToday) 2.dp else 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(8.dp)
            )
            .clickable(enabled = !dayStatus.isFuture, onClick = onClick)
            .testTag("day_${dayStatus.dayOfMonth}"),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "${dayStatus.dayOfMonth}",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontWeight = if (dayStatus.isToday || dayStatus.relapsesCount > 0) FontWeight.Bold else FontWeight.Medium,
                    fontSize = 11.sp
                ),
                color = textColor
            )

            // Small indicator under number
            if (!dayStatus.isFuture) {
                if (dayStatus.relapsesCount > 0) {
                    Text(
                        text = "x${dayStatus.relapsesCount}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 8.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = SlipRose
                        )
                    )
                } else if (dayStatus.isClean) {
                    Box(
                        modifier = Modifier
                            .size(4.dp)
                            .clip(CircleShape)
                            .background(EmeraldClean)
                    )
                }
            }
        }
    }
}

@Composable
fun MonthlyMetricBadge(
    label: String,
    value: String,
    valueColor: Color,
    bgColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = bgColor
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = valueColor
                ),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun LegendItem(
    color: Color,
    label: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )
    }
}
