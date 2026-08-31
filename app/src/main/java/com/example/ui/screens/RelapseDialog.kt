package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import com.example.data.model.AppLanguage
import com.example.ui.theme.EmeraldClean
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate850
import com.example.ui.theme.Slate900
import com.example.ui.theme.SlipRose
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RelapseDialog(
    language: AppLanguage,
    onDismiss: () -> Unit,
    onConfirm: (timestamp: Long, trigger: String, location: String, mood: String, notes: String) -> Unit,
    initialTimestamp: Long = System.currentTimeMillis()
) {
    val triggers = listOf(
        "Late Night / Der Raat",
        "Social Media / Reels",
        "Boredom / Boriyat",
        "Stress / Tension",
        "Loneliness / Akelapan",
        "Fatigue / Thakan",
        "Urge / Teevra Iccha",
        "Other"
    )

    val locations = listOf(
        "Bedroom (Bed with Phone)",
        "Bathroom",
        "Living Room Alone",
        "Desk / Computer",
        "Other"
    )

    val moods = listOf(
        "Stressed / Tensed",
        "Lonely / Akela",
        "Bored / Khali",
        "Anxious",
        "Tired",
        "Neutral"
    )

    var selectedTrigger by remember { mutableStateOf(triggers[0]) }
    var selectedLocation by remember { mutableStateOf(locations[0]) }
    var selectedMood by remember { mutableStateOf(moods[0]) }
    var notes by remember { mutableStateOf("") }
    var logTime by remember { mutableStateOf(initialTimestamp) }

    val formattedDate = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date(logTime))

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("relapse_dialog"),
        containerColor = Slate900,
        shape = RoundedCornerShape(24.dp),
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "Log Slip / Relapse"
                            AppLanguage.HINDI -> "फिसलन दर्ज करें"
                            AppLanguage.ENGLISH -> "Log Relapse"
                        },
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = SlipRose
                        )
                    )
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "Ghabrayein nahi, ye sikhne ka mauka hai."
                            AppLanguage.HINDI -> "घबराएं नहीं, यह सीखने का अवसर है।"
                            AppLanguage.ENGLISH -> "No shame. Learn from this trigger and restart stronger."
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                // Time chip
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Slate800,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Date & Time:",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = formattedDate,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 1. What was the main Trigger?
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "1. Mukhya Trigger Kya Tha?"
                        AppLanguage.HINDI -> "1. मुख्य कारण (Trigger) क्या था?"
                        AppLanguage.ENGLISH -> "1. What was the primary trigger?"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    triggers.forEach { trigger ->
                        val isSelected = selectedTrigger == trigger
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) SlipRose else Slate800)
                                .clickable { selectedTrigger = trigger }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = trigger,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 2. Where did it happen?
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "2. Kaha Par Hua? (Location)"
                        AppLanguage.HINDI -> "2. स्थान क्या था?"
                        AppLanguage.ENGLISH -> "2. Location:"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    locations.forEach { loc ->
                        val isSelected = selectedLocation == loc
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) GoldPrimary else Slate800)
                                .clickable { selectedLocation = loc }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = loc,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) Slate900 else MaterialTheme.colorScheme.onSurface
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 3. Mood / Emotional State
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "3. Man Ki Sthiti (Mood)"
                        AppLanguage.HINDI -> "3. मन की स्थिति"
                        AppLanguage.ENGLISH -> "3. Mood before slip:"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    moods.forEach { mood ->
                        val isSelected = selectedMood == mood
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) EmeraldClean else Slate800)
                                .clickable { selectedMood = mood }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = mood,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 4. Notes & Next step commitment
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "Agli baar is trigger se kaise bachenge?"
                        AppLanguage.HINDI -> "अगली बार इस स्थिति से कैसे बचेंगे?"
                        AppLanguage.ENGLISH -> "What will you do differently next time?"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    placeholder = {
                        Text(
                            text = when (language) {
                                AppLanguage.HINGLISH -> "Jaise: Phone ko bed se dur rakhunga..."
                                AppLanguage.HINDI -> "जैसे: फोन को बिस्तर से दूर रखूंगा..."
                                AppLanguage.ENGLISH -> "e.g., Leave phone in living room before sleeping..."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate700
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("relapse_note_input"),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = GoldPrimary,
                        unfocusedBorderColor = Slate700,
                        focusedContainerColor = Slate850,
                        unfocusedContainerColor = Slate850
                    ),
                    maxLines = 3
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onConfirm(logTime, selectedTrigger, selectedLocation, selectedMood, notes)
                },
                colors = ButtonDefaults.buttonColors(containerColor = SlipRose),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.testTag("submit_relapse_button")
            ) {
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "Log Slip & Reset Timer"
                        AppLanguage.HINDI -> "दर्ज करें और पुनः संकल्प लें"
                        AppLanguage.ENGLISH -> "Log & Reset Streak"
                    },
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = "Cancel", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    )
}

@Composable
fun RelapseEncouragementDialog(
    language: AppLanguage,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Slate900,
        shape = RoundedCornerShape(24.dp),
        title = {
            Text(
                text = when (language) {
                    AppLanguage.HINGLISH -> "Sankalp Toota Nahi Hai! 💪"
                    AppLanguage.HINDI -> "संकल्प टूटा नहीं है! 💪"
                    AppLanguage.ENGLISH -> "Your Progress Is Not Lost! 💪"
                },
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = GoldPrimary
                )
            )
        },
        text = {
            Column {
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "Ek slip se pichhla sara sudhar khatam nahi hota. Aapke dimaag ne jo clean days bitaye the, wo neural growth abhi bhi aapke paas hai. Chaliye ab naya record banayein!"
                        AppLanguage.HINDI -> "एक फिसलन से आपकी पुरानी मेहनत व्यर्थ नहीं जाती। जितने दिन आप संयमी रहे, मस्तिष्क में वो सकारात्मक बदलाव अभी भी हैं। उठिए और नया कीर्तिमान बनाइए!"
                        AppLanguage.ENGLISH -> "A slip does not erase your brain's healing. The clean days you built created permanent neural rewiring. Dust yourself off and start your greatest streak today!"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(16.dp))

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = EmeraldDark.copy(alpha = 0.2f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "\"Girna koi har nahi hai, gir kar na uthna hi asli har hai.\""
                            AppLanguage.HINDI -> "\"गिरना हार नहीं है, गिरकर ना उठना ही असली हार है।\""
                            AppLanguage.ENGLISH -> "\"Success is not final, failure is not fatal: it is the courage to continue that counts.\""
                        },
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = EmeraldClean
                        ),
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "Mai Taiyar Hoon (Start Clean)"
                        AppLanguage.HINDI -> "मैं तैयार हूँ (पुनः शुरुआत)"
                        AppLanguage.ENGLISH -> "I Am Ready (Restart Clean)"
                    },
                    color = Slate900,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    )
}
