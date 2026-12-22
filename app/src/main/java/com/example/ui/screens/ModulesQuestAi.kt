package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.LoadState
import com.example.core.LocalCyberXStrings
import com.example.core.SmartShieldReport
import com.example.data.CyberQuestBank
import com.example.data.QuestDifficulty
import com.example.data.QuizQuestion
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
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GoldBright
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MetallicGold
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SurfaceElevated

private data class ShuffledQuestion(
    val original: QuizQuestion,
    val shuffledOptions: List<String>,
    val correctShuffledIndex: Int
)

private fun prepareShuffledStage(level: QuestDifficulty, stage: Int): List<ShuffledQuestion> {
    return CyberQuestBank
        .filter { it.level == level && it.stage == stage }
        .shuffled()
        .map { q ->
            val indexed = q.options.mapIndexed { i, opt -> i to opt }.shuffled()
            val newCorrect = indexed.indexOfFirst { it.first == q.correctIndex }
            ShuffledQuestion(q, indexed.map { it.second }, newCorrect)
        }
}

@Composable
fun CyberQuestScreen(
    viewModel: CyberXViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val strings = LocalCyberXStrings.current
    val progressList by viewModel.questProgress.collectAsState()

    var selectedLevel by remember { mutableStateOf<QuestDifficulty?>(null) }
    var selectedStage by remember { mutableStateOf<Int?>(null) }
    var activeQuestions by remember { mutableStateOf<List<ShuffledQuestion>>(emptyList()) }
    var qIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var chosenOption by remember { mutableStateOf<Int?>(null) }
    var stageFinished by remember { mutableStateOf(false) }

    CyberBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CyberTopBar(
                title = "Cyber Quest Challenges",
                subtitle = "3 LEVELS · 9 STAGES · 27 QUESTIONS",
                onBack = {
                    when {
                        selectedStage != null -> {
                            selectedStage = null
                            stageFinished = false
                        }
                        selectedLevel != null -> selectedLevel = null
                        else -> onBack()
                    }
                }
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                when {
                    selectedLevel == null -> {
                        Text(
                            text = "Select Difficulty Level",
                            style = MaterialTheme.typography.headlineMedium,
                            color = IceWhite
                        )
                        Text(
                            text = "Each level includes 3 stages with 3 randomized questions per stage. Questions and answer positions shuffle every run.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = SlateMuted
                        )
                        QuestDifficulty.entries.forEach { level ->
                            val completed = progressList.count { it.level == level.key }
                            GlassCard(
                                borderColor = level.accent.copy(alpha = 0.5f),
                                onClick = { selectedLevel = level },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("quest_level_${level.key.lowercase()}")
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column {
                                        CyberPillBadge("${level.label.uppercase()} MODE", level.accent)
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = "${level.label} (${level.labelHi})",
                                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                            color = IceWhite
                                        )
                                        Text(
                                            text = "3 Stages · 9 Questions · $completed/3 synced",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = SlateMuted
                                        )
                                    }
                                    Text(
                                        text = "PLAY →",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = level.accent
                                    )
                                }
                            }
                        }
                    }

                    selectedStage == null -> {
                        val level = selectedLevel!!
                        CyberPillBadge("${level.label.uppercase()} TRACK", level.accent)
                        Text(
                            text = "Choose a Stage",
                            style = MaterialTheme.typography.headlineMedium,
                            color = IceWhite
                        )
                        (1..3).forEach { stage ->
                            val saved = progressList.firstOrNull {
                                it.level == level.key && it.stage.toInt() == stage
                            }
                            GlassCard(
                                borderColor = level.accent.copy(alpha = 0.45f),
                                onClick = {
                                    selectedStage = stage
                                    activeQuestions = prepareShuffledStage(level, stage)
                                    qIndex = 0
                                    score = 0
                                    chosenOption = null
                                    stageFinished = false
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("quest_stage_$stage")
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = "Stage $stage",
                                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                            color = IceWhite
                                        )
                                        Text(
                                            text = if (saved != null) "Best Score: ${saved.bestScore}/3 · Attempts: ${saved.attempts}" else "3 shuffled questions",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = if (saved != null) GoldBright else SlateMuted
                                        )
                                    }
                                    CyberPillBadge(
                                        text = if (saved != null) "REPLAY" else "START",
                                        color = level.accent
                                    )
                                }
                            }
                        }
                    }

                    stageFinished -> {
                        val level = selectedLevel!!
                        val stage = selectedStage!!
                        LaunchedEffect(level, stage, score) {
                            viewModel.recordQuestStage(level.key, stage, score)
                        }
                        GlassCard(
                            goldAccent = true,
                            contentPadding = PaddingValues(24.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = Icons.Default.EmojiEvents,
                                    contentDescription = "Stage complete",
                                    tint = GoldBright,
                                    modifier = Modifier.size(64.dp)
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                CyberPillBadge("${level.label.uppercase()} · STAGE $stage COMPLETE", GoldBright)
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "$score / 3",
                                    style = MaterialTheme.typography.displayLarge,
                                    color = NeonCyan
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = when (score) {
                                        3 -> "Outstanding! You mastered every cyber threat in this stage."
                                        2 -> "Great progress! Review the missed question and try again for 3/3."
                                        else -> "Keep learning! Replay this stage to sharpen your digital instincts."
                                    },
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = SlateLight,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(20.dp))
                                CyberPrimaryButton(
                                    text = if (stage < 3) "NEXT STAGE (${stage + 1})" else "CHOOSE LEVEL",
                                    onClick = {
                                        if (stage < 3) {
                                            selectedStage = stage + 1
                                            activeQuestions = prepareShuffledStage(level, stage + 1)
                                            qIndex = 0
                                            score = 0
                                            chosenOption = null
                                            stageFinished = false
                                        } else {
                                            selectedStage = null
                                            selectedLevel = null
                                            stageFinished = false
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                CyberGoldButton(
                                    text = "REPLAY STAGE",
                                    icon = Icons.Default.Refresh,
                                    onClick = {
                                        activeQuestions = prepareShuffledStage(level, stage)
                                        qIndex = 0
                                        score = 0
                                        chosenOption = null
                                        stageFinished = false
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }

                    else -> {
                        val current = activeQuestions[qIndex]
                        val level = selectedLevel!!
                        LinearProgressIndicator(
                            progress = { (qIndex + 1).toFloat() / activeQuestions.size.toFloat() },
                            color = NeonCyan,
                            trackColor = SurfaceElevated,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(CircleShape)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${level.label} · Stage $selectedStage · Q${qIndex + 1}/3",
                                style = MaterialTheme.typography.labelSmall,
                                color = GoldBright
                            )
                            Text(
                                text = "Score: $score",
                                style = MaterialTheme.typography.labelSmall,
                                color = NeonCyan
                            )
                        }

                        // Illustrated topic visual header
                        GlassCard(
                            borderColor = level.accent.copy(alpha = 0.4f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .clip(CircleShape)
                                        .background(level.accent.copy(alpha = 0.16f))
                                        .border(1.dp, level.accent.copy(alpha = 0.55f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = current.original.icon,
                                        contentDescription = current.original.topic,
                                        tint = level.accent,
                                        modifier = Modifier.size(34.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                CyberPillBadge(current.original.topic.uppercase(), level.accent)
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = current.original.question,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        lineHeight = 23.sp
                                    ),
                                    color = IceWhite,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        current.shuffledOptions.forEachIndexed { idx, optText ->
                            val isSelected = chosenOption == idx
                            val isCorrect = idx == current.correctShuffledIndex
                            val borderColor = when {
                                chosenOption == null -> NeonCyan.copy(alpha = 0.25f)
                                isCorrect -> CyberEmerald
                                isSelected && !isCorrect -> AlertCrimson
                                else -> Color.White.copy(alpha = 0.08f)
                            }
                            GlassCard(
                                cornerRadius = 16.dp,
                                borderColor = borderColor,
                                onClick = if (chosenOption == null) {
                                    {
                                        chosenOption = idx
                                        if (idx == current.correctShuffledIndex) {
                                            score += 1
                                        }
                                    }
                                } else null,
                                contentPadding = PaddingValues(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("quest_option_$idx")
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    val label = ('A' + idx).toString()
                                    Box(
                                        modifier = Modifier
                                            .size(30.dp)
                                            .clip(CircleShape)
                                            .background(borderColor.copy(alpha = 0.2f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = IceWhite
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = optText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = IceWhite,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (chosenOption != null && isCorrect) {
                                        Icon(Icons.Default.CheckCircle, "Correct", tint = CyberEmerald)
                                    } else if (chosenOption != null && isSelected) {
                                        Icon(Icons.Default.Error, "Wrong", tint = AlertCrimson)
                                    }
                                }
                            }
                        }

                        AnimatedVisibility(visible = chosenOption != null) {
                            val gotItRight = chosenOption == current.correctShuffledIndex
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                GlassCard(
                                    borderColor = if (gotItRight) CyberEmerald else AlertCrimson,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column {
                                        Text(
                                            text = if (gotItRight) strings.correctFeedback else strings.wrongFeedback,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = if (gotItRight) CyberEmerald else AlertCrimson
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = current.original.explanation,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = SlateLight
                                        )
                                    }
                                }
                                CyberPrimaryButton(
                                    text = if (qIndex < activeQuestions.lastIndex) "NEXT QUESTION" else "VIEW STAGE SUMMARY",
                                    onClick = {
                                        if (qIndex < activeQuestions.lastIndex) {
                                            qIndex += 1
                                            chosenOption = null
                                        } else {
                                            stageFinished = true
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun SmartShieldAiScreen(
    viewModel: CyberXViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val state by viewModel.shieldState.collectAsState()
    var input by remember { mutableStateOf("") }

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
                title = "Smart Shield AI",
                subtitle = "POWERED BY LIVE GEMINI · NO API KEY",
                onBack = onBack
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 700.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                GlassCard(goldAccent = true) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Psychology, null, tint = NeonCyan, modifier = Modifier.size(30.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            CyberPillBadge("LIVE AI ANALYSIS", NeonCyan)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Describe a suspicious SMS, call, online scam, account hack, or privacy concern. Never paste real passwords or OTPs.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SlateLight
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    placeholder = { Text("Example: Someone asked me to scan a UPI QR code to receive ₹2,000 for a sofa I listed...") },
                    minLines = 3,
                    maxLines = 6,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NeonCyan,
                        unfocusedBorderColor = NeonCyan.copy(alpha = 0.3f),
                        focusedTextColor = IceWhite,
                        unfocusedTextColor = IceWhite,
                        cursorColor = NeonCyan
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("smart_shield_input")
                )

                CyberPrimaryButton(
                    text = if (state is LoadState.Loading) "ANALYZING..." else "ANALYZE RISK WITH AI",
                    icon = Icons.Default.Psychology,
                    enabled = state !is LoadState.Loading,
                    onClick = { viewModel.analyzeWithSmartShield(input) },
                    testTag = "smart_shield_analyze_button",
                    modifier = Modifier.fillMaxWidth()
                )

                when (val s = state) {
                    is LoadState.Loading -> {
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                                modifier = Modifier.fillMaxWidth().padding(12.dp)
                            ) {
                                CircularProgressIndicator(color = NeonCyan, strokeWidth = 2.dp, modifier = Modifier.size(22.dp))
                                Spacer(modifier = Modifier.width(12.dp))
                                Text("Smart Shield AI is assessing the threat...", color = SlateLight)
                            }
                        }
                    }
                    is LoadState.Error -> {
                        GlassCard(borderColor = AlertCrimson) {
                            Text(s.message, color = AlertCrimson, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    is LoadState.Success -> {
                        SmartShieldReportView(s.data) {
                            viewModel.resetSmartShield()
                            input = ""
                        }
                    }
                    LoadState.Idle -> {}
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun SmartShieldReportView(report: SmartShieldReport, onNewScan: () -> Unit) {
    val badgeColor = when (report.riskLevel.uppercase()) {
        "CRITICAL", "HIGH" -> AlertCrimson
        "MODERATE" -> CyberAmber
        else -> CyberEmerald
    }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        GlassCard(borderColor = badgeColor.copy(alpha = 0.65f)) {
            Column {
                CyberPillBadge("RISK LEVEL: ${report.riskLevel.uppercase()}", badgeColor)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Risk Explanation", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                Spacer(modifier = Modifier.height(4.dp))
                Text(report.riskExplanation, style = MaterialTheme.typography.bodyMedium, color = SlateLight)
            }
        }
        GlassCard(borderColor = NeonCyan.copy(alpha = 0.4f)) {
            Column {
                Text("Personalized Safety Guidance", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = NeonCyan)
                Spacer(modifier = Modifier.height(4.dp))
                Text(report.safetyGuidance, style = MaterialTheme.typography.bodyMedium, color = SlateLight)
            }
        }
        GlassCard(goldAccent = true) {
            Column {
                Text("Actionable Steps", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = GoldBright)
                Spacer(modifier = Modifier.height(6.dp))
                report.actionSteps.forEachIndexed { idx, step ->
                    Text("${idx + 1}. $step", style = MaterialTheme.typography.bodyMedium, color = IceWhite, modifier = Modifier.padding(vertical = 2.dp))
                }
            }
        }
        GlassCard(borderColor = CyberEmerald.copy(alpha = 0.45f)) {
            Column {
                Text("Official Reporting Resources", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = CyberEmerald)
                Spacer(modifier = Modifier.height(6.dp))
                report.officialResources.forEach { res ->
                    Text("• $res", style = MaterialTheme.typography.bodyMedium, color = SlateLight, modifier = Modifier.padding(vertical = 2.dp))
                }
            }
        }
        CyberGoldButton("NEW SAFETY CHECK", icon = Icons.Default.Refresh, onClick = onNewScan, modifier = Modifier.fillMaxWidth())
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CyberCompanionScreen(
    viewModel: CyberXViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val messages by viewModel.chatMessages.collectAsState()
    val busy by viewModel.chatBusy.collectAsState()
    val chatError by viewModel.chatError.collectAsState()
    var draft by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    val quickTopics = listOf(
        "How do I stop cyberbullying?",
        "How to spot a phishing SMS?",
        "Tips for strong passwords",
        "UPI fraud safety rules"
    )

    LaunchedEffect(messages.size, messages.lastOrNull()?.text) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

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
                title = "Cyber Companion",
                subtitle = "LIVE STREAMING AI CHAT MENTOR",
                onBack = onBack
            )

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(messages) { msg ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start
                    ) {
                        Box(
                            modifier = Modifier
                                .widthIn(max = 310.dp)
                                .clip(
                                    RoundedCornerShape(
                                        topStart = 18.dp,
                                        topEnd = 18.dp,
                                        bottomStart = if (msg.isUser) 18.dp else 4.dp,
                                        bottomEnd = if (msg.isUser) 4.dp else 18.dp
                                    )
                                )
                                .background(
                                    if (msg.isUser) ElectricBlue.copy(alpha = 0.85f) else Color(0xFF101C36)
                                )
                                .border(
                                    1.dp,
                                    if (msg.isUser) NeonCyan.copy(alpha = 0.4f) else MetallicGold.copy(alpha = 0.25f),
                                    RoundedCornerShape(18.dp)
                                )
                                .padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            if (msg.text.isEmpty() && msg.isStreaming) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = NeonCyan)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Thinking...", style = MaterialTheme.typography.bodyMedium, color = SlateMuted)
                                }
                            } else {
                                Column {
                                    if (!msg.isUser) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.SupportAgent, null, tint = NeonCyan, modifier = Modifier.size(14.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Cyber Companion", style = MaterialTheme.typography.labelSmall, color = NeonCyan)
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                    }
                                    Text(msg.text, style = MaterialTheme.typography.bodyMedium, color = IceWhite)
                                }
                            }
                        }
                    }
                }

                if (messages.size <= 1) {
                    item {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(top = 6.dp)
                        ) {
                            quickTopics.forEach { q ->
                                GlassCard(
                                    cornerRadius = 12.dp,
                                    borderColor = NeonCyan.copy(alpha = 0.35f),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                                    onClick = { viewModel.sendCompanionMessage(q) }
                                ) {
                                    Text(q, style = MaterialTheme.typography.labelSmall, color = NeonCyan)
                                }
                            }
                        }
                    }
                }

                if (chatError != null) {
                    item {
                        GlassCard(borderColor = AlertCrimson) {
                            Text(chatError.orEmpty(), color = AlertCrimson, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            // Input bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    placeholder = { Text("Ask about cyber safety...") },
                    maxLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NeonCyan,
                        unfocusedBorderColor = NeonCyan.copy(alpha = 0.3f),
                        focusedTextColor = IceWhite,
                        unfocusedTextColor = IceWhite
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("companion_input")
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(if (!busy && draft.isNotBlank()) NeonCyan else SurfaceElevated)
                        .clickable(enabled = !busy && draft.isNotBlank()) {
                            val text = draft
                            draft = ""
                            viewModel.sendCompanionMessage(text)
                        }
                        .testTag("companion_send_button"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Send message",
                        tint = if (!busy && draft.isNotBlank()) ObsidianVoid else SlateMuted
                    )
                }
            }
        }
    }
}
