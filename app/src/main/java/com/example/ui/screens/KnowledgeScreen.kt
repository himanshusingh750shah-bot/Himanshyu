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
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.model.TextContent
import com.example.ui.theme.EmeraldClean
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate850
import com.example.ui.theme.Slate900
import com.example.ui.theme.UrgeCyan

@Composable
fun KnowledgeScreen(
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val tips = TextContent.tips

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
                    AppLanguage.HINGLISH -> "Gyan & Habit Science"
                    AppLanguage.HINDI -> "ज्ञान एवं आदत विज्ञान"
                    AppLanguage.ENGLISH -> "Habit Science & Principles"
                },
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = GoldPrimary
                )
            )
            Text(
                text = when (language) {
                    AppLanguage.HINGLISH -> "Aadat ko todne aur willpower badhane ke scientific tarike"
                    AppLanguage.HINDI -> "आदत बदलने और इच्छाशक्ति मजबूत करने के वैज्ञानिक नियम"
                    AppLanguage.ENGLISH -> "Evidence-based strategies to overcome compulsive habits"
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Core Golden Rules Card
        Card(
            modifier = Modifier.fillMaxWidth().testTag("golden_rules_card"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Slate900)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = when (language) {
                        AppLanguage.HINGLISH -> "4 Golden Rules (Sankalp Ke Niyam)"
                        AppLanguage.HINDI -> "4 स्वर्णिम नियम (संकल्प रक्षा)"
                        AppLanguage.ENGLISH -> "4 Non-Negotiable Golden Rules"
                    },
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = GoldPrimary
                )

                Spacer(modifier = Modifier.height(12.dp))

                RuleItem(
                    icon = Icons.Default.PhoneAndroid,
                    title = when (language) {
                        AppLanguage.HINGLISH -> "1. Bed Par Phone Strict Mana"
                        AppLanguage.HINDI -> "1. बिस्तर पर फोन पूरी तरह वर्जित"
                        AppLanguage.ENGLISH -> "1. No Phone in Bed"
                    },
                    desc = when (language) {
                        AppLanguage.HINGLISH -> "80% slips raat ko akele bed par scroll karte samay hoti hain. Sote samay phone dusre kamre me charge karein."
                        AppLanguage.HINDI -> "80% फिसलन रात को अकेले बिस्तर पर फोन चलाते वक्त होती है। सोते समय फोन दूर रखें।"
                        AppLanguage.ENGLISH -> "80% of relapses occur during late-night in-bed scrolling. Charge phone outside bedroom."
                    },
                    color = GoldPrimary
                )

                Spacer(modifier = Modifier.height(8.dp))

                RuleItem(
                    icon = Icons.Default.Shield,
                    title = when (language) {
                        AppLanguage.HINGLISH -> "2. HALT Triggers Ko Pehchano"
                        AppLanguage.HINDI -> "2. HALT ट्रिगर्स को पहचानें"
                        AppLanguage.ENGLISH -> "2. Watch for HALT States"
                    },
                    desc = when (language) {
                        AppLanguage.HINGLISH -> "H (Hungry), A (Angry), L (Lonely), T (Tired). In 4 sthitiyo me dimaag aasan dopamine dhoondhta hai. Pehle inka ilaaj karein."
                        AppLanguage.HINDI -> "भूखे, गुस्से, अकेले या थके होने पर मन भटकता है। पहले अपनी शारीरिक जरूरत पूरी करें।"
                        AppLanguage.ENGLISH -> "Hungry, Angry, Lonely, Tired states induce false cravings. Fix root cause first."
                    },
                    color = UrgeCyan
                )

                Spacer(modifier = Modifier.height(8.dp))

                RuleItem(
                    icon = Icons.Default.WaterDrop,
                    title = when (language) {
                        AppLanguage.HINGLISH -> "3. Emergency Physical Reset"
                        AppLanguage.HINDI -> "3. तात्कालिक शारीरिक बदलाव"
                        AppLanguage.ENGLISH -> "3. Immediate Physical Shift"
                    },
                    desc = when (language) {
                        AppLanguage.HINGLISH -> "Urge aane par socho mat, turant 15 pushups lagao ya thande paani se muh dho lo."
                        AppLanguage.HINDI -> "इच्छा उठते ही सोचे बिना 15 पुशअप्स लगाएं या मुंह पर ठंडा पानी डालें।"
                        AppLanguage.ENGLISH -> "Don't debate thoughts. Do pushups or splash ice-cold water instantly."
                    },
                    color = EmeraldClean
                )

                Spacer(modifier = Modifier.height(8.dp))

                RuleItem(
                    icon = Icons.Default.Psychology,
                    title = when (language) {
                        AppLanguage.HINGLISH -> "4. Urge Surfing (15 Minute Niyam)"
                        AppLanguage.HINDI -> "4. 15 मिनट का नियम (इच्छा सर्फिंग)"
                        AppLanguage.ENGLISH -> "4. Urge Surfing (15m Rule)"
                    },
                    desc = when (language) {
                        AppLanguage.HINGLISH -> "Koi bhi iccha aazadi se 15 minute baad gir jati hai. Bas 15 minute delay karein."
                        AppLanguage.HINDI -> "कोई भी वासना 15 मिनट से अधिक चरम पर नहीं रहती। बस 15 मिनट रुक जाएं।"
                        AppLanguage.ENGLISH -> "Urges crest like waves. Ride it out for 15 minutes and it dissolves."
                    },
                    color = GoldPrimary
                )
            }
        }

        // Science Cards
        tips.forEach { tip ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Slate900)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = "Insight",
                            tint = GoldPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (language == AppLanguage.ENGLISH) tip.titleEn else tip.titleHi,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (language == AppLanguage.ENGLISH) tip.descEn else tip.descHi,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun RuleItem(
    icon: ImageVector,
    title: String,
    desc: String,
    color: Color
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Slate850,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = color,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = desc,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
