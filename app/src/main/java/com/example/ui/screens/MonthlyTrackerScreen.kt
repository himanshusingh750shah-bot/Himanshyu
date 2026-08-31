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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.RelapseEntry
import com.example.data.model.AppLanguage
import com.example.data.model.DayStatus
import com.example.data.model.MonthComparisonItem
import com.example.data.model.MonthSummary
import com.example.ui.components.FrequencyBarChart
import com.example.ui.components.MonthCalendarGrid
import com.example.ui.components.TriggerBreakdownCard
import com.example.ui.theme.EmeraldClean
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate850
import com.example.ui.theme.Slate900
import com.example.ui.theme.SlipRose
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun MonthlyTrackerScreen(
    monthSummary: MonthSummary,
    monthComparison: List<MonthComparisonItem>,
    language: AppLanguage,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onCurrentMonth: () -> Unit,
    onLogRelapseForDate: (timestamp: Long) -> Unit,
    onDeleteRelapse: (id: Long) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedDayDetails by remember { mutableStateOf<DayStatus?>(null) }
    var relapseToDelete by remember { mutableStateOf<RelapseEntry?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Top Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "Mahina Tracking & Calendar"
                        AppLanguage.HINDI -> "मासिक ट्रैकिंग एवं कैलेंडर"
                        AppLanguage.ENGLISH -> "Monthly Tracking & Logs"
                    },
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = GoldPrimary
                    )
                )
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "Har mahine kitna baar relapse hua dekhein aur kam karein"
                        AppLanguage.HINDI -> "मासिक फिसलन का विवरण और कमी का लक्ष्य"
                        AppLanguage.ENGLISH -> "Track frequency of slips per month and build discipline"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Slate800,
                modifier = Modifier.clip(RoundedCornerShape(8.dp))
            ) {
                TextButton(
                    onClick = onCurrentMonth,
                    modifier = Modifier.testTag("current_month_button")
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "Is Mahine"
                            AppLanguage.HINDI -> "वर्तमान माह"
                            AppLanguage.ENGLISH -> "This Month"
                        },
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = GoldPrimary
                    )
                }
            }
        }

        // 1. Interactive Month Calendar Matrix
        MonthCalendarGrid(
            monthSummary = monthSummary,
            language = language,
            onPreviousMonth = onPreviousMonth,
            onNextMonth = onNextMonth,
            onDayClick = { day -> selectedDayDetails = day }
        )

        // 2. Six Months Progress Trend
        FrequencyBarChart(
            items = monthComparison,
            language = language
        )

        // 3. Trigger Distribution Breakdown
        TriggerBreakdownCard(
            triggerCounts = monthSummary.triggerCounts,
            language = language
        )

        // 4. Logged Entries in this Month
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("month_relapse_list_card"),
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
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "${monthSummary.title} Ki Entries (${monthSummary.totalRelapses})"
                            AppLanguage.HINDI -> "${monthSummary.title} का विवरण (${monthSummary.totalRelapses})"
                            AppLanguage.ENGLISH -> "${monthSummary.title} Logged Slips (${monthSummary.totalRelapses})"
                        },
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (monthSummary.relapses.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = EmeraldClean.copy(alpha = 0.1f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = when (language) {
                                AppLanguage.HINGLISH -> "✨ Badhai! Is mahine abhi tak koi bhi relapse nahi hua hai. Aap 100% clean chal rahe hain!"
                                AppLanguage.HINDI -> "✨ बधाई! इस महीने अभी तक कोई फिसलन नहीं हुई है। आपका संयम अटूट है!"
                                AppLanguage.ENGLISH -> "✨ Outstanding! Zero relapses logged for this month. Keep going strong!"
                            },
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = EmeraldClean,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        monthSummary.relapses.forEach { entry ->
                            RelapseLogItemRow(
                                entry = entry,
                                language = language,
                                onDelete = { relapseToDelete = entry }
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }

    // Day Details Dialog
    selectedDayDetails?.let { day ->
        val dateFormatted = SimpleDateFormat("dd MMMM yyyy", Locale.getDefault()).format(Date(day.timestamp))
        val relapsesForDay = monthSummary.relapses.filter {
            val dCal = java.util.Calendar.getInstance().apply { timeInMillis = it.timestamp }
            dCal.get(java.util.Calendar.DAY_OF_MONTH) == day.dayOfMonth
        }

        AlertDialog(
            onDismissRequest = { selectedDayDetails = null },
            containerColor = Slate900,
            shape = RoundedCornerShape(20.dp),
            title = {
                Text(
                    text = dateFormatted,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            text = {
                Column {
                    if (day.relapsesCount == 0) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .clip(CircleShape)
                                    .background(EmeraldClean)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = when (language) {
                                    AppLanguage.HINGLISH -> "Clean Din! Koi slip nahi hui."
                                    AppLanguage.HINDI -> "संयम दिन! कोई फिसलन नहीं।"
                                    AppLanguage.ENGLISH -> "Clean Day! 100% disciplined."
                                },
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = EmeraldClean
                            )
                        }
                    } else {
                        Text(
                            text = when (language) {
                                AppLanguage.HINGLISH -> "Is din ${day.relapsesCount} baar relapse hua:"
                                AppLanguage.HINDI -> "इस दिन ${day.relapsesCount} बार फिसलन हुई:"
                                AppLanguage.ENGLISH -> "${day.relapsesCount} slip(s) recorded on this day:"
                            },
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = SlipRose
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        relapsesForDay.forEach { r ->
                            val timeStr = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date(r.timestamp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Slate800,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(
                                        text = "Time: $timeStr | Trigger: ${r.trigger}",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = GoldPrimary
                                    )
                                    if (r.notes.isNotBlank()) {
                                        Text(
                                            text = "Note: ${r.notes}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val ts = day.timestamp
                        selectedDayDetails = null
                        onLogRelapseForDate(ts)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Slate800),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "+ Log Slip For This Day"
                            AppLanguage.HINDI -> "+ इस तारीख की फिसलन जोड़ें"
                            AppLanguage.ENGLISH -> "+ Log Slip For This Date"
                        }
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedDayDetails = null }) {
                    Text(text = "Close")
                }
            }
        )
    }

    // Delete Confirmation Dialog
    relapseToDelete?.let { entry ->
        val dateStr = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date(entry.timestamp))
        AlertDialog(
            onDismissRequest = { relapseToDelete = null },
            containerColor = Slate900,
            shape = RoundedCornerShape(20.dp),
            title = {
                Text(
                    text = "Delete Entry?",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            text = {
                Text(
                    text = "Kya aap $dateStr ki ye entry delete karna chahte hain?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onDeleteRelapse(entry.id)
                        relapseToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SlipRose),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(text = "Delete", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { relapseToDelete = null }) {
                    Text(text = "Cancel")
                }
            }
        )
    }
}

@Composable
fun RelapseLogItemRow(
    entry: RelapseEntry,
    language: AppLanguage,
    onDelete: () -> Unit
) {
    val dateStr = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date(entry.timestamp))

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Slate850,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = SlipRose.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = entry.trigger,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = SlipRose
                            ),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = dateStr,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (entry.location.isNotBlank() || entry.mood.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Location: ${entry.location} | Mood: ${entry.mood}",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (entry.notes.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "\"${entry.notes}\"",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete entry",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}
