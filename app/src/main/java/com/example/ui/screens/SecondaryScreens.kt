package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.LoadState
import com.example.core.LocalCyberXStrings
import com.example.data.JuniorGames
import com.example.data.MainModules
import com.example.ui.CyberXViewModel
import com.example.ui.components.AnimatedCXLogo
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
import com.example.ui.theme.MetallicGold
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMuted
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun JuniorCyberZoneScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val strings = LocalCyberXStrings.current
    var gameIdx by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf<Pair<Boolean, String>?>(null) }
    var stars by remember { mutableIntStateOf(0) }
    val game = JuniorGames[gameIdx]

    CyberBackground {
        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CyberTopBar(strings.juniorZoneTitle, "FUN SAFETY ADVENTURE FOR KIDS", onBack)

            LazyColumn(
                modifier = Modifier.fillMaxSize().widthIn(max = 680.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    GlassCard(borderColor = CyberAmber.copy(alpha = 0.6f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.ChildCare, null, tint = CyberAmber, modifier = Modifier.size(34.dp))
                                Spacer(Modifier.width(10.dp))
                                Column {
                                    Text("Safety Explorer Stars", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                                    Text("Play mini-challenges & collect stars!", style = MaterialTheme.typography.bodyMedium, color = SlateMuted)
                                }
                            }
                            CyberPillBadge("★ $stars", GoldBright)
                        }
                    }
                }

                item {
                    GlassCard(goldAccent = true, contentPadding = PaddingValues(20.dp)) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                            CyberPillBadge("CHALLENGE ${gameIdx + 1}/${JuniorGames.size}", CyberAmber)
                            Spacer(Modifier.height(10.dp))
                            Text(game.title, style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold), color = IceWhite, textAlign = TextAlign.Center)
                            Spacer(Modifier.height(8.dp))
                            Text(game.prompt, style = MaterialTheme.typography.bodyLarge, color = SlateLight, textAlign = TextAlign.Center)
                            Spacer(Modifier.height(16.dp))
                            CyberPrimaryButton(
                                text = game.optionA,
                                onClick = {
                                    val correct = game.aIsSafe
                                    if (correct && feedback == null) stars += 1
                                    feedback = correct to game.rewardText
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(Modifier.height(10.dp))
                            CyberGoldButton(
                                text = game.optionB,
                                onClick = {
                                    val correct = !game.aIsSafe
                                    if (correct && feedback == null) stars += 1
                                    feedback = correct to if (correct) game.rewardText else "Oops! That could be a sneaky trick. Always stay safe and ask a trusted grown-up!"
                                },
                                modifier = Modifier.fillMaxWidth()
                            )

                            feedback?.let { (ok, msg) ->
                                Spacer(Modifier.height(14.dp))
                                GlassCard(borderColor = if (ok) CyberEmerald else AlertCrimson, modifier = Modifier.fillMaxWidth()) {
                                    Text(msg, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold), color = if (ok) CyberEmerald else AlertCrimson)
                                }
                                Spacer(Modifier.height(10.dp))
                                CyberPrimaryButton(
                                    text = "NEXT ADVENTURE",
                                    onClick = {
                                        gameIdx = (gameIdx + 1) % JuniorGames.size
                                        feedback = null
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

@Composable
fun AboutCyberXScreen(
    onBack: () -> Unit,
    onFeedback: () -> Unit
) {
    BackHandler { onBack() }
    val strings = LocalCyberXStrings.current
    val orbitIcons = listOf(
        Icons.Default.Security,
        Icons.Default.Quiz,
        Icons.Default.Psychology,
        Icons.Default.Gavel,
        Icons.Default.Lock,
        Icons.Default.Fingerprint,
        Icons.Default.Handshake,
        Icons.Default.Shield,
        Icons.Default.SmartToy
    )
    val infinite = rememberInfiniteTransition(label = "about_orbit")
    val angleOffset by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(animation = tween(18000, easing = LinearEasing)),
        label = "orbit_angle"
    )

    CyberBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().widthIn(max = 640.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    AnimatedCXLogo(size = 86.dp)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = strings.aboutHeading,
                        style = MaterialTheme.typography.headlineLarge.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold),
                        color = IceWhite
                    )
                    Spacer(Modifier.height(18.dp))

                    // Circular Orbit of Icons around the premium Mission Paragraph Card
                    Box(
                        modifier = Modifier.size(320.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        val radiusPx = 136f
                        orbitIcons.forEachIndexed { idx, icon ->
                            val theta = angleOffset + (idx * 2.0 * Math.PI / orbitIcons.size)
                            val ox = (radiusPx * cos(theta)).roundToInt()
                            val oy = (radiusPx * sin(theta)).roundToInt()
                            Box(
                                modifier = Modifier
                                    .offset { IntOffset(ox.dp.roundToPx() / 3 * 3, oy.dp.roundToPx() / 3 * 3) }
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(IceWhite.copy(alpha = 0.06f))
                                    .border(1.dp, if (idx % 2 == 0) NeonCyan.copy(alpha = 0.55f) else MetallicGold.copy(alpha = 0.55f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(icon, null, tint = if (idx % 2 == 0) NeonCyan else GoldBright, modifier = Modifier.size(18.dp))
                            }
                        }

                        GlassCard(
                            goldAccent = true,
                            cornerRadius = 24.dp,
                            contentPadding = PaddingValues(18.dp),
                            modifier = Modifier.width(218.dp)
                        ) {
                            Text(
                                text = "Cyber X is a futuristic digital safety universe built to educate children, teens, and adults about cybercrime, privacy, digital rights, and responsible online living.",
                                style = MaterialTheme.typography.bodyMedium.copy(color = SlateLight, lineHeight = 19.sp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(Modifier.height(18.dp))

                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Column {
                            Text("INCLUDED MODULES", style = MaterialTheme.typography.labelMedium, color = NeonCyan)
                            Spacer(Modifier.height(8.dp))
                            MainModules.forEach { m ->
                                Text("• ${m.number}. ${m.title} — ${m.subtitle}", style = MaterialTheme.typography.bodyMedium, color = SlateLight, modifier = Modifier.padding(vertical = 2.dp))
                            }
                            Text("• + Cyber Intelligence Hub & Junior Cyber Zone", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = GoldBright, modifier = Modifier.padding(top = 4.dp))
                        }
                    }

                    Spacer(Modifier.height(18.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                        CyberGoldButton(
                            text = strings.goBack,
                            icon = Icons.AutoMirrored.Filled.ArrowBack,
                            onClick = onBack,
                            modifier = Modifier.weight(1f)
                        )
                        CyberPrimaryButton(
                            text = "FEEDBACK",
                            icon = Icons.Default.Star,
                            onClick = onFeedback,
                            testTag = "about_feedback_button",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun FeedbackScreen(
    viewModel: CyberXViewModel,
    onBack: () -> Unit,
    onOpenAccount: () -> Unit
) {
    BackHandler { onBack() }
    val strings = LocalCyberXStrings.current
    val currentUser by viewModel.currentUser.collectAsState()
    val state by viewModel.feedbackState.collectAsState()
    var rating by remember { mutableIntStateOf(5) }
    var comment by remember { mutableStateOf("") }

    CyberBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CyberTopBar(strings.feedbackHeading, "5-STAR RATING & SUGGESTIONS", onBack)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 620.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (state is LoadState.Success) {
                    GlassCard(borderColor = CyberEmerald, contentPadding = PaddingValues(24.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                            Icon(Icons.Default.CheckCircle, "Success", tint = CyberEmerald, modifier = Modifier.size(56.dp))
                            Spacer(Modifier.height(10.dp))
                            Text("Thank You!", style = MaterialTheme.typography.headlineMedium, color = IceWhite)
                            Spacer(Modifier.height(6.dp))
                            Text((state as LoadState.Success).data, style = MaterialTheme.typography.bodyMedium, color = SlateLight, textAlign = TextAlign.Center)
                            Spacer(Modifier.height(16.dp))
                            CyberPrimaryButton("BACK TO CYBER X", onClick = {
                                viewModel.resetFeedbackState()
                                onBack()
                            }, modifier = Modifier.fillMaxWidth())
                        }
                    }
                } else {
                    GlassCard(goldAccent = true, modifier = Modifier.fillMaxWidth()) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                            Text("Rate Your Experience", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                            Spacer(Modifier.height(10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                (1..5).forEach { star ->
                                    IconButton(
                                        onClick = { rating = star },
                                        modifier = Modifier.testTag("feedback_star_$star")
                                    ) {
                                        Icon(
                                            imageVector = if (star <= rating) Icons.Default.Star else Icons.Default.StarBorder,
                                            contentDescription = "$star stars",
                                            tint = if (star <= rating) GoldBright else SlateMuted,
                                            modifier = Modifier.size(34.dp)
                                        )
                                    }
                                }
                            }
                            Text("$rating / 5 Stars", style = MaterialTheme.typography.labelMedium, color = GoldBright)
                        }
                    }

                    OutlinedTextField(
                        value = comment,
                        onValueChange = { if (it.length <= 1000) comment = it },
                        label = { Text("Optional Feedback") },
                        placeholder = { Text("What did you love or what should we improve?") },
                        minLines = 4,
                        maxLines = 7,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NeonCyan,
                            unfocusedBorderColor = NeonCyan.copy(alpha = 0.35f),
                            focusedTextColor = IceWhite,
                            unfocusedTextColor = IceWhite
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth().testTag("feedback_message_input")
                    )

                    if (currentUser == null) {
                        GlassCard(borderColor = CyberAmber.copy(alpha = 0.55f), modifier = Modifier.fillMaxWidth()) {
                            Column {
                                Text("Sign in with Google to store your feedback permanently in the cloud.", style = MaterialTheme.typography.bodyMedium, color = SlateLight)
                                Spacer(Modifier.height(10.dp))
                                CyberGoldButton("OPEN ACCOUNT SIGN-IN", onClick = onOpenAccount, modifier = Modifier.fillMaxWidth())
                            }
                        }
                    }

                    if (state is LoadState.Error) {
                        Text((state as LoadState.Error).message, color = AlertCrimson, style = MaterialTheme.typography.bodyMedium)
                    }

                    CyberPrimaryButton(
                        text = if (state is LoadState.Loading) "SUBMITTING..." else strings.submitFeedback,
                        enabled = state !is LoadState.Loading,
                        onClick = { viewModel.submitFeedback(rating, comment) },
                        testTag = "feedback_submit_button",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}
