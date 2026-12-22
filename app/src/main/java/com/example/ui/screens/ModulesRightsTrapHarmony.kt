package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.LoadState
import com.example.data.DigitalRightsTopics
import com.example.data.HarmonyScenarios
import com.example.data.TrapChannel
import com.example.data.TrapScenarios
import com.example.ui.CyberXViewModel
import com.example.ui.components.CyberBackground
import com.example.ui.components.CyberGoldButton
import com.example.ui.components.CyberPillBadge
import com.example.ui.components.CyberPrimaryButton
import com.example.ui.components.CyberTopBar
import com.example.ui.components.GlassCard
import com.example.ui.theme.AlertCrimson
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberEmerald
import com.example.ui.theme.GoldBright
import com.example.ui.theme.IceWhite
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMuted

@Composable
fun DigitalRightsScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val context = LocalContext.current

    CyberBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CyberTopBar(
                title = "Digital Rights",
                subtitle = "VERIFIED INDIAN CYBER LAWS",
                onBack = onBack
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 700.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(DigitalRightsTopics) { topic ->
                    GlassCard(goldAccent = topic.badge == "INDIA LAW") {
                        Column {
                            CyberPillBadge(topic.badge, GoldBright)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = topic.title,
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                color = IceWhite
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(topic.summary, style = MaterialTheme.typography.bodyMedium, color = SlateLight)
                            Spacer(modifier = Modifier.height(10.dp))
                            topic.keyPoints.forEach { pt ->
                                Row(modifier = Modifier.padding(vertical = 3.dp)) {
                                    Text("• ", color = NeonCyan, fontWeight = FontWeight.Bold)
                                    Text(pt, style = MaterialTheme.typography.bodyMedium, color = IceWhite)
                                }
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            CyberGoldButton(
                                text = "VIEW OFFICIAL SOURCE",
                                icon = Icons.AutoMirrored.Filled.OpenInNew,
                                onClick = {
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(topic.referenceUrl)))
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CyberTrapSimulatorScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    var activeIndex by remember { mutableIntStateOf(0) }
    var selectedFeedback by remember { mutableStateOf<Pair<Boolean, String>?>(null) }

    val scenario = TrapScenarios[activeIndex]

    CyberBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CyberTopBar(
                title = "Cyber Trap Simulator",
                subtitle = "FICTIONAL EDUCATIONAL DEMO",
                onBack = onBack
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 700.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    GlassCard(borderColor = CyberAmber.copy(alpha = 0.55f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Warning, null, tint = CyberAmber)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                "Educational simulation only. No real calls, SMS messages, or personal data are collected.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SlateLight
                            )
                        }
                    }
                }

                // Channel selector tabs
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        TrapScenarios.forEachIndexed { idx, s ->
                            val selected = idx == activeIndex
                            GlassCard(
                                cornerRadius = 14.dp,
                                borderColor = if (selected) NeonCyan else NeonCyan.copy(alpha = 0.18f),
                                onClick = {
                                    activeIndex = idx
                                    selectedFeedback = null
                                },
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Icon(
                                        s.channel.icon,
                                        contentDescription = s.channel.label,
                                        tint = if (selected) NeonCyan else SlateMuted,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        s.channel.label,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = if (selected) NeonCyan else SlateMuted
                                    )
                                }
                            }
                        }
                    }
                }

                // Simulated message / incoming call card
                item {
                    GlassCard(
                        borderColor = if (scenario.channel == TrapChannel.CALL) AlertCrimson else CyberAmber,
                        contentPadding = PaddingValues(18.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CyberPillBadge("SIMULATED ${scenario.channel.label.uppercase()}", CyberAmber)
                                if (scenario.channel == TrapChannel.CALL) {
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(CircleShape)
                                            .background(AlertCrimson.copy(alpha = 0.2f))
                                            .border(1.dp, AlertCrimson, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(Icons.Default.Call, "Simulated Call", tint = AlertCrimson, modifier = Modifier.size(18.dp))
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(scenario.headline, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                            Text("From: ${scenario.senderLabel}", style = MaterialTheme.typography.labelSmall, color = SlateMuted)
                            Spacer(modifier = Modifier.height(12.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(AlertCrimson.copy(alpha = 0.08f))
                                    .border(1.dp, AlertCrimson.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
                                    .padding(14.dp)
                            ) {
                                Text(scenario.messageBody, style = MaterialTheme.typography.bodyLarge, color = IceWhite)
                            }
                        }
                    }
                }

                item {
                    Text("WHAT DO YOU DO?", style = MaterialTheme.typography.labelMedium, color = NeonCyan)
                }

                items(scenario.choices) { choice ->
                    GlassCard(
                        borderColor = NeonCyan.copy(alpha = 0.3f),
                        onClick = { selectedFeedback = choice.isSafe to choice.feedback },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(choice.label, style = MaterialTheme.typography.bodyLarge, color = IceWhite)
                    }
                }

                selectedFeedback?.let { (isSafe, msg) ->
                    item {
                        GlassCard(borderColor = if (isSafe) CyberEmerald else AlertCrimson) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        if (isSafe) Icons.Default.CheckCircle else Icons.Default.Warning,
                                        null,
                                        tint = if (isSafe) CyberEmerald else AlertCrimson
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        if (isSafe) "Safe Decision!" else "Scam Trap Alert!",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = if (isSafe) CyberEmerald else AlertCrimson
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(msg, style = MaterialTheme.typography.bodyMedium, color = SlateLight)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CyberHarmonyScreen(
    viewModel: CyberXViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val harmonyState by viewModel.harmonyState.collectAsState()
    var scenarioIdx by remember { mutableIntStateOf(0) }
    var answered by remember { mutableStateOf<Boolean?>(null) }
    var draftComment by remember { mutableStateOf("") }
    val scenario = HarmonyScenarios[scenarioIdx]

    CyberBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CyberTopBar(
                title = "Cyber Harmony",
                subtitle = "KINDNESS & ANTI-BULLYING LAB",
                onBack = onBack
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 700.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    GlassCard(borderColor = CyberEmerald.copy(alpha = 0.5f)) {
                        Column {
                            CyberPillBadge("SCENARIO ${scenarioIdx + 1}/${HarmonyScenarios.size}", CyberEmerald)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(scenario.context, style = MaterialTheme.typography.labelSmall, color = SlateMuted)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(scenario.comment, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                                CyberGoldButton(
                                    text = "HARMFUL",
                                    onClick = { answered = true == scenario.isHarmful },
                                    modifier = Modifier.weight(1f)
                                )
                                CyberPrimaryButton(
                                    text = "RESPECTFUL",
                                    onClick = { answered = false == scenario.isHarmful },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            answered?.let { correct ->
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = (if (correct) "Great judgement! " else "Think again: ") + scenario.lesson,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (correct) CyberEmerald else CyberAmber
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                CyberGoldButton(
                                    text = "NEXT SCENARIO",
                                    onClick = {
                                        scenarioIdx = (scenarioIdx + 1) % HarmonyScenarios.size
                                        answered = null
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }

                // Live AI Comment Reviewer
                item {
                    GlassCard(goldAccent = true) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Handshake, null, tint = GoldBright)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("AI Comment Kindness Reviewer", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Test how a comment might sound before posting it online. Powered by live Gemini AI.", style = MaterialTheme.typography.bodyMedium, color = SlateMuted)
                            Spacer(modifier = Modifier.height(10.dp))
                            OutlinedTextField(
                                value = draftComment,
                                onValueChange = { draftComment = it },
                                placeholder = { Text("Type a practice comment to check its tone...") },
                                minLines = 2,
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = NeonCyan,
                                    unfocusedBorderColor = NeonCyan.copy(alpha = 0.3f),
                                    focusedTextColor = IceWhite,
                                    unfocusedTextColor = IceWhite
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth().testTag("harmony_comment_input")
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            CyberPrimaryButton(
                                text = "CHECK COMMENT TONE",
                                icon = Icons.Default.Psychology,
                                enabled = harmonyState !is LoadState.Loading,
                                onClick = { viewModel.reviewCommentWithHarmonyAi(draftComment) },
                                modifier = Modifier.fillMaxWidth()
                            )
                            when (val hs = harmonyState) {
                                is LoadState.Loading -> {
                                    Row(Modifier.padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                                        CircularProgressIndicator(Modifier.size(18.dp), color = NeonCyan, strokeWidth = 2.dp)
                                        Spacer(Modifier.width(8.dp))
                                        Text("Reviewing tone...", color = SlateMuted)
                                    }
                                }
                                is LoadState.Error -> {
                                    Text(hs.message, color = AlertCrimson, modifier = Modifier.padding(top = 8.dp))
                                }
                                is LoadState.Success -> {
                                    val r = hs.data
                                    val toneColor = if (r.isRespectful) CyberEmerald else CyberAmber
                                    Spacer(modifier = Modifier.height(12.dp))
                                    CyberPillBadge("TONE: ${r.tone}", toneColor)
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(r.explanation, style = MaterialTheme.typography.bodyMedium, color = SlateLight)
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text("Kinder Rewrite: \"${r.kinderRewrite}\"", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold), color = GoldBright)
                                }
                                LoadState.Idle -> {}
                            }
                        }
                    }
                }
            }
        }
    }
}
