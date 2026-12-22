package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.AppLanguage
import com.example.core.LocalCyberXStrings
import com.example.ui.components.AnimatedCXLogo
import com.example.ui.components.CyberBackground
import com.example.ui.components.CyberPillBadge
import com.example.ui.components.CyberPrimaryButton
import com.example.ui.components.GlassCard
import com.example.ui.theme.GoldBright
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MetallicGold
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMuted

@Composable
fun WelcomeScreen(
    currentLanguage: AppLanguage,
    onToggleLanguage: (AppLanguage) -> Unit,
    onStartClick: () -> Unit
) {
    val strings = LocalCyberXStrings.current
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    CyberBackground {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 560.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top utility bar: Status badge + English/Hindi toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CyberPillBadge(
                        text = "CYBER SAFETY UNIVERSE",
                        color = NeonCyan
                    )

                    Row(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.06f))
                            .border(1.dp, MetallicGold.copy(alpha = 0.45f), CircleShape)
                            .clickable {
                                val next = if (currentLanguage == AppLanguage.ENGLISH) {
                                    AppLanguage.HINDI
                                } else {
                                    AppLanguage.ENGLISH
                                }
                                onToggleLanguage(next)
                            }
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                            .testTag("welcome_lang_toggle"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Language,
                            contentDescription = "Switch Language",
                            tint = GoldBright,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (currentLanguage == AppLanguage.ENGLISH) "EN / हिन्दी" else "हिन्दी / EN",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = GoldBright
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Hero Centerpiece: Animated CX Monogram Logo + Title + Tagline
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(tween(700)) + slideInVertically(tween(700)) { it / 5 }
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        AnimatedCXLogo(
                            size = 188.dp,
                            modifier = Modifier.testTag("animated_cx_logo")
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = buildAnnotatedString {
                                withStyle(SpanStyle(color = IceWhite, fontWeight = FontWeight.Bold)) {
                                    append("CYBER ")
                                }
                                withStyle(
                                    SpanStyle(
                                        brush = Brush.linearGradient(listOf(NeonCyan, GoldBright)),
                                        fontWeight = FontWeight.Bold
                                    )
                                ) {
                                    append("X")
                                }
                            },
                            style = MaterialTheme.typography.displayLarge.copy(
                                fontSize = 46.sp,
                                letterSpacing = 4.sp
                            ),
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = strings.tagline,
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = GoldBright,
                                letterSpacing = 0.6.sp
                            ),
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        GlassCard(
                            goldAccent = true,
                            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = strings.welcomeIntro,
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    color = SlateLight,
                                    lineHeight = 24.sp
                                ),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))

                // Bottom CTA + Sign-off
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(tween(900, delayMillis = 200)) +
                        slideInVertically(tween(800, delayMillis = 200)) { it / 3 }
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        CyberPrimaryButton(
                            text = strings.letsStart,
                            icon = Icons.AutoMirrored.Filled.ArrowForward,
                            onClick = onStartClick,
                            testTag = "welcome_lets_start_button",
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.VerifiedUser,
                                contentDescription = null,
                                tint = MetallicGold.copy(alpha = 0.85f),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = strings.signOff,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = SlateMuted,
                                    letterSpacing = 0.6.sp
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}
