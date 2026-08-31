package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.ui.theme.EmeraldClean
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate900
import com.example.ui.theme.UrgeCyan
import com.example.ui.theme.UrgeCyanLight
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

@Composable
fun BreathingGuideView(
    language: AppLanguage,
    onCompletedCycle: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isRunning by remember { mutableStateOf(true) }
    var phase by remember { mutableStateOf("Inhale") } // Inhale (4s), Hold (7s), Exhale (8s)
    var secondsLeftInPhase by remember { mutableIntStateOf(4) }
    var cyclesDone by remember { mutableIntStateOf(0) }

    val scaleAnim = remember { Animatable(0.4f) }

    // Breathing loop
    LaunchedEffect(isRunning) {
        if (!isRunning) return@LaunchedEffect

        while (isActive && isRunning) {
            // Phase 1: Inhale (4 seconds)
            phase = "Inhale"
            scaleAnim.animateTo(1.0f, animationSpec = tween(4000, easing = FastOutSlowInEasing))
            for (i in 4 downTo 1) {
                secondsLeftInPhase = i
                delay(1000)
            }

            // Phase 2: Hold (7 seconds)
            phase = "Hold"
            for (i in 7 downTo 1) {
                secondsLeftInPhase = i
                delay(1000)
            }

            // Phase 3: Exhale (8 seconds)
            phase = "Exhale"
            scaleAnim.animateTo(0.4f, animationSpec = tween(8000, easing = LinearEasing))
            for (i in 8 downTo 1) {
                secondsLeftInPhase = i
                delay(1000)
            }

            cyclesDone++
            if (cyclesDone >= 3) {
                onCompletedCycle()
            }
        }
    }

    val phaseText = when (phase) {
        "Inhale" -> when (language) {
            AppLanguage.HINGLISH -> "Saans andar lein..."
            AppLanguage.HINDI -> "गहरी सांस अंदर लें..."
            AppLanguage.ENGLISH -> "Inhale Deeply..."
        }
        "Hold" -> when (language) {
            AppLanguage.HINGLISH -> "Saans rok kar rakhein..."
            AppLanguage.HINDI -> "सांस रोक कर रखें..."
            AppLanguage.ENGLISH -> "Hold your breath..."
        }
        "Exhale" -> when (language) {
            AppLanguage.HINGLISH -> "Dheere se saans chhorein..."
            AppLanguage.HINDI -> "धीरे-धीरे सांस छोड़ें..."
            AppLanguage.ENGLISH -> "Slowly Exhale..."
        }
        else -> phase
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("breathing_guide_card"),
        shape = RoundedCornerShape(20.dp),
        color = Slate900
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = when (language) {
                    AppLanguage.HINGLISH -> "4-7-8 Breathing (Mind Reset)"
                    AppLanguage.HINDI -> "4-7-8 प्राणायाम (मन शांत करें)"
                    AppLanguage.ENGLISH -> "4-7-8 Deep Breathing Exercise"
                },
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = UrgeCyanLight
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = when (language) {
                    AppLanguage.HINGLISH -> "Ye exercise dimaag ki uttejna ko 60 seconds me shant karti hai."
                    AppLanguage.HINDI -> "यह प्राणायाम 60 सेकंड में मन की उत्तेजना को शांत करता है।"
                    AppLanguage.ENGLISH -> "Calms your nervous system and stops compulsive urges instantly."
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Animated Breathing Circle
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(200.dp)
            ) {
                // Outer ring
                Canvas(modifier = Modifier.size(190.dp)) {
                    drawCircle(
                        color = Slate800,
                        style = Stroke(width = 4.dp.toPx())
                    )
                }

                // Expanding breathing disk
                Box(
                    modifier = Modifier
                        .size((190 * scaleAnim.value).dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                listOf(
                                    UrgeCyan.copy(alpha = 0.4f),
                                    UrgeCyan.copy(alpha = 0.1f)
                                )
                            )
                        )
                )

                // Central text
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = phaseText,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = UrgeCyanLight
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${secondsLeftInPhase}s",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = when (language) {
                    AppLanguage.HINGLISH -> "Cycles Completed: $cyclesDone / 3"
                    AppLanguage.HINDI -> "पूर्ण चक्र: $cyclesDone / 3"
                    AppLanguage.ENGLISH -> "Cycles: $cyclesDone / 3"
                },
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = EmeraldClean
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { isRunning = !isRunning },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isRunning) Slate800 else UrgeCyan
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.testTag("toggle_breathing_button")
            ) {
                Text(
                    text = if (isRunning) "Pause" else "Resume Breathing",
                    color = Color.White
                )
            }
        }
    }
}
