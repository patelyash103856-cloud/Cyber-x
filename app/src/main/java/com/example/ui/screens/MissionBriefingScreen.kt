package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.Security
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.core.LocalCyberXStrings
import com.example.ui.components.CyberBackground
import com.example.ui.components.CyberGoldButton
import com.example.ui.components.CyberPillBadge
import com.example.ui.components.CyberPrimaryButton
import com.example.ui.components.GlassCard
import com.example.ui.theme.ElectricBlueBright
import com.example.ui.theme.GoldBright
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MetallicGold
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SlateLight

private data class MissionPillar(
    val number: String,
    val title: String,
    val description: String,
    val imageRes: Int,
    val icon: ImageVector,
    val accent: Color
)

@Composable
fun MissionBriefingScreen(
    onBack: () -> Unit,
    onExploreDashboard: () -> Unit
) {
    val strings = LocalCyberXStrings.current
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { visible = true }

    val pillars = listOf(
        MissionPillar(
            number = "01",
            title = strings.cardDigitalShieldTitle,
            description = strings.cardDigitalShieldDesc,
            imageRes = R.drawable.img_mission_shield_1797950884758,
            icon = Icons.Default.Security,
            accent = NeonCyan
        ),
        MissionPillar(
            number = "02",
            title = strings.cardCyberEthicsTitle,
            description = strings.cardCyberEthicsDesc,
            imageRes = R.drawable.img_mission_ethics_1797950884290,
            icon = Icons.Default.Balance,
            accent = MetallicGold
        ),
        MissionPillar(
            number = "03",
            title = strings.cardCyberAwarenessTitle,
            description = strings.cardCyberAwarenessDesc,
            imageRes = R.drawable.img_mission_awareness_1797950886481,
            icon = Icons.Default.Radar,
            accent = ElectricBlueBright
        )
    )

    CyberBackground {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 640.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 14.dp)
            ) {
                // Header Tag
                CyberPillBadge(text = "STEP 02 · INITIATION", color = GoldBright)

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = strings.missionHeading,
                    style = MaterialTheme.typography.displayMedium.copy(
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    color = IceWhite
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = strings.missionIntro,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = SlateLight,
                        lineHeight = 23.sp
                    )
                )

                Spacer(modifier = Modifier.height(22.dp))

                // Three Illustrated Cards
                pillars.forEachIndexed { index, pillar ->
                    AnimatedVisibility(
                        visible = visible,
                        enter = fadeIn(tween(550, delayMillis = 120 * index)) +
                            slideInVertically(tween(550, delayMillis = 120 * index)) { it / 4 }
                    ) {
                        GlassCard(
                            goldAccent = index == 1,
                            borderColor = pillar.accent.copy(alpha = 0.42f),
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp)
                        ) {
                            Column {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(152.dp)
                                        .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                                ) {
                                    Image(
                                        painter = painterResource(id = pillar.imageRes),
                                        contentDescription = pillar.title,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .background(
                                                Brush.verticalGradient(
                                                    colors = listOf(
                                                        Color.Transparent,
                                                        ObsidianVoid.copy(alpha = 0.88f)
                                                    ),
                                                    startY = 80f
                                                )
                                            )
                                    )
                                    Row(
                                        modifier = Modifier
                                            .align(Alignment.TopStart)
                                            .padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        CyberPillBadge(
                                            text = "PILLAR ${pillar.number}",
                                            color = pillar.accent
                                        )
                                    }
                                    Row(
                                        modifier = Modifier
                                            .align(Alignment.BottomStart)
                                            .padding(horizontal = 16.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = pillar.icon,
                                            contentDescription = null,
                                            tint = pillar.accent,
                                            modifier = Modifier.size(22.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = pillar.title,
                                            style = MaterialTheme.typography.titleLarge.copy(
                                                color = IceWhite,
                                                fontWeight = FontWeight.Bold
                                            )
                                        )
                                    }
                                }
                                Text(
                                    text = pillar.description,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        color = SlateLight,
                                        lineHeight = 20.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Action Row: Back + Explore Dashboard
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CyberGoldButton(
                        text = strings.back,
                        icon = Icons.AutoMirrored.Filled.ArrowBack,
                        onClick = onBack,
                        testTag = "mission_back_button"
                    )
                    CyberPrimaryButton(
                        text = strings.exploreDashboard,
                        icon = Icons.AutoMirrored.Filled.ArrowForward,
                        onClick = onExploreDashboard,
                        testTag = "mission_explore_dashboard_button",
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
