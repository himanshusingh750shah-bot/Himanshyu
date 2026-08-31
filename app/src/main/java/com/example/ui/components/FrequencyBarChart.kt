package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import com.example.data.model.MonthComparisonItem
import com.example.ui.theme.EmeraldClean
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate850
import com.example.ui.theme.Slate900
import com.example.ui.theme.SlipRose

@Composable
fun FrequencyBarChart(
    items: List<MonthComparisonItem>,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("frequency_chart_card"),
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
                    AppLanguage.HINGLISH -> "Pichhle Mahino Ki Pragati (6 Months)"
                    AppLanguage.HINDI -> "पिछले महीनों की प्रगति"
                    AppLanguage.ENGLISH -> "6-Month Progress Trend"
                },
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = when (language) {
                    AppLanguage.HINGLISH -> "Har mahine relapse ki sankhya kam karein"
                    AppLanguage.HINDI -> "हर महीने फिसलन कम करने का प्रयास करें"
                    AppLanguage.ENGLISH -> "Aim to reduce frequency down to 0"
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (items.isEmpty()) {
                Text(
                    text = "No history yet",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                val maxCount = (items.maxOfOrNull { it.relapsesCount } ?: 1).coerceAtLeast(4)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .background(Slate850, RoundedCornerShape(12.dp))
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.Bottom
                ) {
                    items.forEach { item ->
                        val barFraction = if (maxCount > 0) {
                            (item.relapsesCount.toFloat() / maxCount).coerceIn(0.08f, 1.0f)
                        } else 0.08f

                        val barColor = when {
                            item.relapsesCount == 0 -> EmeraldClean
                            item.isCurrentMonth -> GoldPrimary
                            else -> SlipRose.copy(alpha = 0.7f)
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Bottom,
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            // Relapse count label on top of bar
                            Text(
                                text = "${item.relapsesCount}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                ),
                                color = barColor
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            // Bar visual
                            Box(
                                modifier = Modifier
                                    .width(22.dp)
                                    .fillMaxHeight(barFraction)
                                    .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                                    .background(barColor)
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            // Month name
                            Text(
                                text = item.monthLabel,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 10.sp,
                                    fontWeight = if (item.isCurrentMonth) FontWeight.Bold else FontWeight.Normal
                                ),
                                color = if (item.isCurrentMonth) GoldPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TriggerBreakdownCard(
    triggerCounts: Map<String, Int>,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("trigger_breakdown_card"),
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
                    AppLanguage.HINGLISH -> "Is Mahine Ke Mukhya Triggers"
                    AppLanguage.HINDI -> "इस महीने के प्रमुख कारण"
                    AppLanguage.ENGLISH -> "Top Triggers This Month"
                },
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (triggerCounts.isEmpty()) {
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "Bahut badiya! Is mahine koi relapse ya trigger record nahi hua."
                        AppLanguage.HINDI -> "बहुत बढ़िया! इस महीने कोई फिसलन दर्ज नहीं हुई।"
                        AppLanguage.ENGLISH -> "Great job! Zero relapses recorded this month."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = EmeraldClean
                )
            } else {
                val total = triggerCounts.values.sum().coerceAtLeast(1)

                triggerCounts.entries.sortedByDescending { it.value }.forEach { (trigger, count) ->
                    val percentage = (count.toFloat() / total)
                    Column(modifier = Modifier.padding(vertical = 4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = trigger,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "$count ($count/${total})",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = SlipRose
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = { percentage },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = SlipRose,
                            trackColor = Slate800
                        )
                    }
                }
            }
        }
    }
}
