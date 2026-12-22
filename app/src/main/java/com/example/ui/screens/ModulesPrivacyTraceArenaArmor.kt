package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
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
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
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
import com.example.data.FootprintQuestions
import com.example.data.PrivacyGuides
import com.example.data.UnscamChallenges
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
import com.example.ui.theme.SurfaceElevated

@Composable
fun PrivacyFortressScreen(
    viewModel: CyberXViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val checks by viewModel.privacyChecks.collectAsState()
    val totalSteps = PrivacyGuides.sumOf { it.steps.size }
    val pct = if (totalSteps > 0) (checks.size * 100) / totalSteps else 0

    CyberBackground {
        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CyberTopBar("Privacy Fortress", "APP SECURITY & 2FA CHECKLIST", onBack)

            LazyColumn(
                modifier = Modifier.fillMaxSize().widthIn(max = 700.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    GlassCard(goldAccent = true) {
                        Column {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Fortress Readiness", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                                Text("$pct%", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = NeonCyan)
                            }
                            Spacer(Modifier.height(8.dp))
                            LinearProgressIndicator(
                                progress = { pct / 100f },
                                color = if (pct >= 75) CyberEmerald else NeonCyan,
                                trackColor = SurfaceElevated,
                                modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape)
                            )
                            Spacer(Modifier.height(6.dp))
                            Text("Tap each setting after you verify it in your real app. Progress syncs automatically when signed in.", style = MaterialTheme.typography.bodyMedium, color = SlateMuted)
                        }
                    }
                }

                items(PrivacyGuides) { guide ->
                    GlassCard(borderColor = guide.accent.copy(alpha = 0.42f)) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Lock, null, tint = guide.accent, modifier = Modifier.size(20.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(guide.appName, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                            }
                            Spacer(Modifier.height(8.dp))
                            guide.steps.forEachIndexed { idx, step ->
                                val key = "${guide.appName}_$idx"
                                val done = checks.contains(key)
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { viewModel.togglePrivacyCheck(key, totalSteps) }
                                        .padding(vertical = 8.dp, horizontal = 4.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = if (done) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                                        contentDescription = if (done) "Completed" else "Pending",
                                        tint = if (done) CyberEmerald else SlateMuted,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(Modifier.width(10.dp))
                                    Text(
                                        text = step,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = if (done) CyberEmerald else SlateLight
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TraceShieldScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val answers = remember { mutableStateMapOf<Int, Boolean>() }
    val answeredCount = answers.size
    val safeCount = answers.values.count { it }
    val riskScore = if (answeredCount == 0) 0 else ((answeredCount - safeCount) * 100) / answeredCount

    CyberBackground {
        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CyberTopBar("Trace Shield", "DIGITAL FOOTPRINT AWARENESS", onBack)

            LazyColumn(
                modifier = Modifier.fillMaxSize().widthIn(max = 700.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    GlassCard(borderColor = NeonCyan.copy(alpha = 0.45f)) {
                        Column {
                            CyberPillBadge("FOOTPRINT ESTIMATOR", NeonCyan)
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = if (answeredCount == 0) "Answer the 5 habits below to estimate your online visibility."
                                else "Estimated Exposure Risk: $riskScore% ($safeCount/$answeredCount safe habits)",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (riskScore > 50) AlertCrimson else CyberEmerald
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Important: Even 'Private' posts can still be screenshotted, screen-recorded, or shared by others.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = GoldBright
                            )
                        }
                    }
                }

                items(FootprintQuestions.indices.toList()) { idx ->
                    val q = FootprintQuestions[idx]
                    val current = answers[idx]
                    GlassCard(borderColor = when (current) { true -> CyberEmerald; false -> AlertCrimson; null -> NeonCyan.copy(alpha = 0.2f) }) {
                        Column {
                            Text(q.question, style = MaterialTheme.typography.titleMedium, color = IceWhite)
                            Spacer(Modifier.height(10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                                CyberPrimaryButton(q.safeLabel, onClick = { answers[idx] = true }, modifier = Modifier.weight(1f))
                                CyberGoldButton(q.riskyLabel, onClick = { answers[idx] = false }, modifier = Modifier.weight(1f))
                            }
                            if (current != null) {
                                Spacer(Modifier.height(8.dp))
                                Text(q.tip, style = MaterialTheme.typography.bodyMedium, color = SlateLight)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ThreatArenaScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    var activeTab by remember { mutableIntStateOf(0) } // 0 = Password Battle, 1 = AI/Unscam Detector
    var practicePwd by remember { mutableStateOf("") }
    var challengeIdx by remember { mutableIntStateOf(0) }
    var guessResult by remember { mutableStateOf<Boolean?>(null) }

    val pwdScore = remember(practicePwd) {
        var pts = 0
        if (practicePwd.length >= 12) pts += 30 else if (practicePwd.length >= 8) pts += 15
        if (practicePwd.any { it.isUpperCase() }) pts += 15
        if (practicePwd.any { it.isLowerCase() }) pts += 15
        if (practicePwd.any { it.isDigit() }) pts += 20
        if (practicePwd.any { !it.isLetterOrDigit() }) pts += 20
        pts.coerceAtMost(100)
    }
    val strengthLabel = when {
        practicePwd.isEmpty() -> "Enter a made-up practice password"
        pwdScore < 40 -> "WEAK — Easily guessed"
        pwdScore < 75 -> "MODERATE — Add symbols & length"
        else -> "STRONG — Fortress level!"
    }
    val strengthColor = when {
        practicePwd.isEmpty() -> SlateMuted
        pwdScore < 40 -> AlertCrimson
        pwdScore < 75 -> CyberAmber
        else -> CyberEmerald
    }

    CyberBackground {
        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().imePadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CyberTopBar("Threat Arena", "PASSWORD BATTLE & AI DETECTOR", onBack)

            Row(
                modifier = Modifier.fillMaxWidth().widthIn(max = 700.dp).padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CyberPrimaryButton("PASSWORD BATTLE", onClick = { activeTab = 0 }, enabled = activeTab != 0 || true, modifier = Modifier.weight(1f))
                CyberGoldButton("AI / UNSCAM", onClick = { activeTab = 1 }, modifier = Modifier.weight(1f))
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize().widthIn(max = 700.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (activeTab == 0) {
                    item {
                        GlassCard(goldAccent = true) {
                            Column {
                                CyberPillBadge("PRACTICE ONLY · NEVER ENTER REAL PASSWORDS", CyberAmber)
                                Spacer(Modifier.height(8.dp))
                                Text("Password Battleground", style = MaterialTheme.typography.headlineMedium, color = IceWhite)
                                Text("Test your creativity with made-up passwords. Check length, uppercase, digits, and symbols completely on-device.", style = MaterialTheme.typography.bodyMedium, color = SlateLight)
                                Spacer(Modifier.height(12.dp))
                                OutlinedTextField(
                                    value = practicePwd,
                                    onValueChange = { practicePwd = it },
                                    label = { Text("Made-up Practice Password") },
                                    singleLine = true,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = NeonCyan,
                                        unfocusedBorderColor = NeonCyan.copy(alpha = 0.35f),
                                        focusedTextColor = IceWhite,
                                        unfocusedTextColor = IceWhite
                                    ),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth().testTag("arena_password_input")
                                )
                                Spacer(Modifier.height(12.dp))
                                LinearProgressIndicator(
                                    progress = { pwdScore / 100f },
                                    color = strengthColor,
                                    trackColor = SurfaceElevated,
                                    modifier = Modifier.fillMaxWidth().height(10.dp).clip(CircleShape)
                                )
                                Spacer(Modifier.height(8.dp))
                                Text("$strengthLabel ($pwdScore/100)", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = strengthColor)
                            }
                        }
                    }
                } else {
                    val ch = UnscamChallenges[challengeIdx]
                    item {
                        GlassCard(borderColor = NeonCyan.copy(alpha = 0.45f)) {
                            Column {
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    CyberPillBadge("${ch.level.uppercase()} · ${ch.scenarioType}", NeonCyan)
                                    Icon(Icons.Default.SmartToy, null, tint = GoldBright)
                                }
                                Spacer(Modifier.height(8.dp))
                                Text(ch.headline, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                                Spacer(Modifier.height(8.dp))
                                ch.clues.forEach { clue ->
                                    Text("• $clue", style = MaterialTheme.typography.bodyMedium, color = SlateLight, modifier = Modifier.padding(vertical = 3.dp))
                                }
                                Spacer(Modifier.height(12.dp))
                                Text("Disclaimer: AI media detection is never 100% certain — always verify through official channels.", style = MaterialTheme.typography.labelSmall, color = GoldBright)
                                Spacer(Modifier.height(12.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                                    CyberGoldButton("AI / SCAM", onClick = { guessResult = true == ch.likelySynthetic }, modifier = Modifier.weight(1f))
                                    CyberPrimaryButton("LIKELY REAL", onClick = { guessResult = false == ch.likelySynthetic }, modifier = Modifier.weight(1f))
                                }
                                guessResult?.let { ok ->
                                    Spacer(Modifier.height(12.dp))
                                    Text(
                                        (if (ok) "Good catch! " else "Review the clues: ") + ch.explanation,
                                        color = if (ok) CyberEmerald else CyberAmber,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                    Spacer(Modifier.height(8.dp))
                                    CyberGoldButton(
                                        text = "NEXT CASE",
                                        onClick = {
                                            challengeIdx = (challengeIdx + 1) % UnscamChallenges.size
                                            guessResult = null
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
    }
}

@Composable
fun EmergencyArmorScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val context = LocalContext.current

    CyberBackground {
        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CyberTopBar("Emergency Cyber Armor", "RAPID RESPONSE & HELPLINE 1930", onBack)

            LazyColumn(
                modifier = Modifier.fillMaxSize().widthIn(max = 700.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    GlassCard(borderColor = AlertCrimson.copy(alpha = 0.7f)) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Shield, null, tint = AlertCrimson, modifier = Modifier.size(30.dp))
                                Spacer(Modifier.width(10.dp))
                                Column {
                                    CyberPillBadge("NATIONAL FINANCIAL FRAUD HELPLINE", AlertCrimson)
                                    Text("Dial 1930 Immediately", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "If money was taken fraudulently online, calling 1930 within the first hour gives cybercrime units the strongest chance to freeze fraudulent transfers.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SlateLight
                            )
                            Spacer(Modifier.height(12.dp))
                            CyberPrimaryButton(
                                text = "OPEN DIALER: 1930",
                                icon = Icons.Default.Call,
                                onClick = {
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:1930")))
                                    }
                                },
                                testTag = "emergency_dial_1930",
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(Modifier.height(10.dp))
                            CyberGoldButton(
                                text = "OPEN CYBERCRIME.GOV.IN",
                                icon = Icons.AutoMirrored.Filled.OpenInNew,
                                onClick = {
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://cybercrime.gov.in/")))
                                    }
                                },
                                testTag = "emergency_portal_button",
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                item {
                    GlassCard(borderColor = CyberAmber.copy(alpha = 0.55f)) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Warning, null, tint = CyberAmber)
                                Spacer(Modifier.width(8.dp))
                                Text("Freeze My Accounts (Official Steps)", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                "Important: Cyber X cannot automatically freeze bank or social media accounts. Contact official channels directly:",
                                style = MaterialTheme.typography.labelSmall,
                                color = CyberAmber
                            )
                            Spacer(Modifier.height(8.dp))
                            listOf(
                                "Call your bank's official 24/7 toll-free fraud number printed on the back of your card.",
                                "Block compromised debit/credit cards & disable UPI temporarily inside your official banking app.",
                                "Change your primary email password first and sign out all active device sessions.",
                                "Report hacked social profiles via the platform's official Help Center."
                            ).forEachIndexed { idx, s ->
                                Text("${idx + 1}. $s", style = MaterialTheme.typography.bodyMedium, color = SlateLight, modifier = Modifier.padding(vertical = 3.dp))
                            }
                        }
                    }
                }

                item {
                    GlassCard(goldAccent = true) {
                        Column {
                            Text("Evidence Preservation Checklist", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = GoldBright)
                            Spacer(Modifier.height(6.dp))
                            listOf(
                                "Screenshots of scam messages, chats, emails, and caller numbers.",
                                "Transaction Reference Numbers (UTR / UPI Ref ID), exact amount, date, and time.",
                                "Phishing website URLs or fake APK filenames (do NOT open/install them).",
                                "Bank SMS/email alerts and suspect profile links."
                            ).forEach { e ->
                                Text("• $e", style = MaterialTheme.typography.bodyMedium, color = IceWhite, modifier = Modifier.padding(vertical = 3.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
