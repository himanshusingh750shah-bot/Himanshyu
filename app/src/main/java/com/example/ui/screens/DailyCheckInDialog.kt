package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.model.AppLanguage
import com.example.ui.theme.EmeraldClean
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate850
import com.example.ui.theme.Slate900
import com.example.ui.theme.SlipRose

@Composable
fun DailyCheckInDialog(
    language: AppLanguage,
    onDismiss: () -> Unit,
    onSubmit: (pledgeCompleted: Boolean, urgeLevel: Int, mood: String, journalNote: String) -> Unit
) {
    var pledgeChecked by remember { mutableStateOf(true) }
    var urgeLevel by remember { mutableIntStateOf(0) } // 0: None, 1: Low, 2: Medium, 3: High
    var selectedMood by remember { mutableStateOf("Focused / Ekagr") }
    var journalNote by remember { mutableStateOf("") }

    val moods = listOf(
        "Focused / Ekagr",
        "Calm / Shant",
        "Energetic / Urjavan",
        "Restless / Bechain",
        "Tired / Thaka"
    )

    val urgeLevels = listOf(
        Pair(0, if (language == AppLanguage.ENGLISH) "None (0)" else "Bilkul Nahi (0)"),
        Pair(1, if (language == AppLanguage.ENGLISH) "Mild (1)" else "Halka (1)"),
        Pair(2, if (language == AppLanguage.ENGLISH) "Medium (2)" else "Madhyam (2)"),
        Pair(3, if (language == AppLanguage.ENGLISH) "Strong (3)" else "Teevra (3)")
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("checkin_dialog"),
        containerColor = Slate900,
        shape = RoundedCornerShape(24.dp),
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.WbSunny,
                        contentDescription = "Pledge",
                        tint = GoldPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = when (language) {
                            AppLanguage.HINGLISH -> "Daily Sankalp Check-in"
                            AppLanguage.HINDI -> "दैनिक संकल्प व प्रतिज्ञा"
                            AppLanguage.ENGLISH -> "Daily Pledge & Check-in"
                        },
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = GoldPrimary
                        )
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
                // 1. Morning Pledge Commitment Checkbox
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Slate800,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .clickable { pledgeChecked = !pledgeChecked }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = pledgeChecked,
                            onCheckedChange = { pledgeChecked = it },
                            colors = CheckboxDefaults.colors(
                                checkedColor = EmeraldClean,
                                uncheckedColor = Slate700
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = when (language) {
                                AppLanguage.HINGLISH -> "Mai pratijnya karta hoon ki aaj poore din clean rahunga."
                                AppLanguage.HINDI -> "मैं प्रतिज्ञा करता हूँ कि आज पूरे दिन संयम का पालन करूँगा।"
                                AppLanguage.ENGLISH -> "I pledge to stay clean and disciplined today."
                            },
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 2. Today's Urge Intensity
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "Aaj Urge Ka Level Kaisa Tha?"
                        AppLanguage.HINDI -> "आज वासना/इच्छा का स्तर कैसा था?"
                        AppLanguage.ENGLISH -> "Urge Level Today:"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    urgeLevels.forEach { (lvl, label) ->
                        val isSel = urgeLevel == lvl
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSel) if (lvl > 1) SlipRose else EmeraldClean else Slate800)
                                .clickable { urgeLevel = lvl }
                                .padding(vertical = 8.dp, horizontal = 2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 3. Mood State
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "Aapka Mood / Man Ki Sthiti:"
                        AppLanguage.HINDI -> "मन की स्थिति (Mood):"
                        AppLanguage.ENGLISH -> "Current Mood:"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    moods.forEach { m ->
                        val isSelected = selectedMood == m
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) Slate700 else Slate850)
                                .clickable { selectedMood = m }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = m,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) GoldPrimary else MaterialTheme.colorScheme.onSurface
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 4. Daily Journal / Notes
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "Aaj Ka Reflection / Journal:"
                        AppLanguage.HINDI -> "आज का अनुभव / डायरी:"
                        AppLanguage.ENGLISH -> "Daily Reflection / Notes:"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = journalNote,
                    onValueChange = { journalNote = it },
                    placeholder = {
                        Text(
                            text = when (language) {
                                AppLanguage.HINGLISH -> "Jaise: Aaj gym gaya aur dhyan kendrit raha..."
                                AppLanguage.HINDI -> "जैसे: आज व्यायाम किया और मन शांत रहा..."
                                AppLanguage.ENGLISH -> "e.g. Meditated, read books, feeling clear-headed..."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate700
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = EmeraldClean,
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
                    onSubmit(pledgeChecked, urgeLevel, selectedMood, journalNote)
                },
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldClean),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "Save Check-In"
                        AppLanguage.HINDI -> "प्रतिज्ञा सुरक्षित करें"
                        AppLanguage.ENGLISH -> "Save Check-in"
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
