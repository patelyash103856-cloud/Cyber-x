package com.example.ui.screens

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
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import com.example.core.AppLanguage
import com.example.core.LocalCyberXStrings
import com.example.core.launchInteractiveGoogleSignIn
import com.example.core.signOutGoogleAccount
import com.example.data.MainModules
import com.example.data.Routes
import com.example.ui.CyberXViewModel
import com.example.ui.components.CyberBackground
import com.example.ui.components.CyberGoldButton
import com.example.ui.components.CyberPillBadge
import com.example.ui.components.CyberPrimaryButton
import com.example.ui.components.CyberTopBar
import com.example.ui.components.GlassCard
import com.example.ui.theme.AlertCrimson
import com.example.ui.theme.CyberEmerald
import com.example.ui.theme.GoldBright
import com.example.ui.theme.IceWhite
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMuted

@Composable
fun AccountScreen(
    viewModel: CyberXViewModel,
    onBack: () -> Unit,
    onNavigate: (String) -> Unit
) {
    BackHandler { onBack() }
    val user by viewModel.currentUser.collectAsState()
    val profile by viewModel.profile.collectAsState()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context) }
    var isLoading by remember { mutableStateOf(false) }
    var authError by remember { mutableStateOf<String?>(null) }

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = { CyberXBottomBar(Routes.ACCOUNT, onNavigate) }
    ) { innerPadding ->
        CyberBackground(modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())) {
            Column(
                modifier = Modifier.fillMaxSize().statusBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CyberTopBar("Account & Cloud Vault", "GOOGLE SIGN-IN & PROGRESS", onBack)

                LazyColumn(
                    modifier = Modifier.fillMaxSize().widthIn(max = 680.dp),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    if (user == null) {
                        item {
                            GlassCard(goldAccent = true, contentPadding = PaddingValues(20.dp)) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                                    Icon(Icons.Default.AccountCircle, null, tint = NeonCyan, modifier = Modifier.size(64.dp))
                                    Spacer(Modifier.height(10.dp))
                                    Text("Sync Your Cyber X Progress", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        "Sign in with Google to back up your Cyber Quest scores, Privacy Fortress checklist, alerts, and feedback across devices.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SlateLight
                                    )
                                    Spacer(Modifier.height(16.dp))
                                    if (authError != null) {
                                        Text(authError.orEmpty(), color = AlertCrimson, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(bottom = 10.dp))
                                    }
                                    if (isLoading) {
                                        CircularProgressIndicator(color = NeonCyan)
                                    } else {
                                        CyberPrimaryButton(
                                            text = "SIGN IN WITH GOOGLE",
                                            onClick = {
                                                isLoading = true
                                                authError = null
                                                launchInteractiveGoogleSignIn(
                                                    context = context,
                                                    credentialManager = credentialManager,
                                                    scope = scope,
                                                    onAuthSuccess = { isLoading = false },
                                                    onAuthError = { msg -> isLoading = false; authError = msg },
                                                    onAuthCancelled = { isLoading = false }
                                                )
                                            },
                                            testTag = "google_sign_in_button",
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    }
                                }
                            }
                        }
                    } else {
                        item {
                            GlassCard(goldAccent = true) {
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier.size(52.dp).clip(CircleShape).background(NeonCyan.copy(alpha = 0.16f)).border(1.dp, NeonCyan, CircleShape),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(Icons.Default.AccountCircle, null, tint = NeonCyan, modifier = Modifier.size(34.dp))
                                        }
                                        Spacer(Modifier.width(12.dp))
                                        Column {
                                            Text(profile?.displayName ?: user?.displayName ?: "Cyber Explorer", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                                            Text(user?.email.orEmpty(), style = MaterialTheme.typography.labelSmall, color = SlateMuted)
                                        }
                                    }
                                    Spacer(Modifier.height(16.dp))
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text("${profile?.totalScore ?: 0}", style = MaterialTheme.typography.headlineMedium, color = NeonCyan)
                                            Text("XP SCORE", style = MaterialTheme.typography.labelSmall, color = SlateMuted)
                                        }
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text("${profile?.questsCompleted ?: 0}/9", style = MaterialTheme.typography.headlineMedium, color = GoldBright)
                                            Text("STAGES", style = MaterialTheme.typography.labelSmall, color = SlateMuted)
                                        }
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text("${profile?.privacyScore ?: 0}%", style = MaterialTheme.typography.headlineMedium, color = CyberEmerald)
                                            Text("PRIVACY", style = MaterialTheme.typography.labelSmall, color = SlateMuted)
                                        }
                                    }
                                    Spacer(Modifier.height(16.dp))
                                    CyberGoldButton(
                                        text = "SIGN OUT",
                                        icon = Icons.AutoMirrored.Filled.Logout,
                                        onClick = {
                                            signOutGoogleAccount(credentialManager, scope) {}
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
fun SearchScreen(
    onBack: () -> Unit,
    onNavigate: (String) -> Unit
) {
    BackHandler { onBack() }
    var query by remember { mutableStateOf("") }
    val filtered = remember(query) {
        if (query.isBlank()) MainModules
        else MainModules.filter {
            it.title.contains(query, ignoreCase = true) ||
                it.subtitle.contains(query, ignoreCase = true) ||
                it.titleHi.contains(query, ignoreCase = true)
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = { CyberXBottomBar(Routes.SEARCH, onNavigate) }
    ) { innerPadding ->
        CyberBackground(modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())) {
            Column(
                modifier = Modifier.fillMaxSize().statusBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CyberTopBar("Search Modules", "FIND SAFETY TOOLS FAST", onBack)

                Column(
                    modifier = Modifier.fillMaxSize().widthIn(max = 680.dp).padding(horizontal = 16.dp)
                ) {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        leadingIcon = { Icon(Icons.Default.Search, null, tint = NeonCyan) },
                        placeholder = { Text("Search phishing, passwords, laws, AI...") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NeonCyan,
                            unfocusedBorderColor = NeonCyan.copy(alpha = 0.35f),
                            focusedTextColor = IceWhite,
                            unfocusedTextColor = IceWhite
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).testTag("search_input")
                    )

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(vertical = 8.dp)
                    ) {
                        items(filtered) { module ->
                            GlassCard(
                                borderColor = module.accent.copy(alpha = 0.35f),
                                onClick = { onNavigate(module.route) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(module.icon, null, tint = module.accent, modifier = Modifier.size(26.dp))
                                    Spacer(Modifier.width(12.dp))
                                    Column {
                                        Text(module.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                                        Text(module.subtitle, style = MaterialTheme.typography.bodyMedium, color = SlateMuted)
                                    }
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
fun NotificationsScreen(
    viewModel: CyberXViewModel,
    onBack: () -> Unit,
    onNavigate: (String) -> Unit
) {
    BackHandler { onBack() }
    val notifs by viewModel.notifications.collectAsState()
    val user by viewModel.currentUser.collectAsState()

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = { CyberXBottomBar(Routes.NOTIFICATIONS, onNavigate) }
    ) { innerPadding ->
        CyberBackground(modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())) {
            Column(
                modifier = Modifier.fillMaxSize().statusBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CyberTopBar("Cyber Alerts", "SAFETY MILESTONES & REMINDERS", onBack)

                LazyColumn(
                    modifier = Modifier.fillMaxSize().widthIn(max = 680.dp),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (user == null || notifs.isEmpty()) {
                        item {
                            GlassCard(borderColor = NeonCyan.copy(alpha = 0.35f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Notifications, null, tint = NeonCyan)
                                    Spacer(Modifier.width(10.dp))
                                    Text(
                                        if (user == null) "Sign in under Account to receive synced CYBER X notifications."
                                        else "All caught up! No unread safety alerts.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SlateLight
                                    )
                                }
                            }
                        }
                    }
                    items(notifs, key = { it.id }) { n ->
                        GlassCard(
                            borderColor = if (n.read) NeonCyan.copy(alpha = 0.16f) else GoldBright.copy(alpha = 0.6f),
                            onClick = { viewModel.markNotificationRead(n.id) }
                        ) {
                            Column {
                                CyberPillBadge(if (n.read) "READ · ${n.category}" else "NEW · ${n.category}", if (n.read) SlateMuted else GoldBright)
                                Spacer(Modifier.height(6.dp))
                                Text(n.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                                Text(n.body, style = MaterialTheme.typography.bodyMedium, color = SlateLight)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(
    viewModel: CyberXViewModel,
    onBack: () -> Unit,
    onNavigate: (String) -> Unit
) {
    BackHandler { onBack() }
    val strings = LocalCyberXStrings.current
    val lang by viewModel.language.collectAsState()

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = { CyberXBottomBar(Routes.SETTINGS, onNavigate) }
    ) { innerPadding ->
        CyberBackground(modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())) {
            Column(
                modifier = Modifier.fillMaxSize().statusBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CyberTopBar("Settings", "LANGUAGE, ABOUT & FEEDBACK", onBack)

                LazyColumn(
                    modifier = Modifier.fillMaxSize().widthIn(max = 680.dp),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        GlassCard(goldAccent = true) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Language, null, tint = GoldBright)
                                    Spacer(Modifier.width(8.dp))
                                    Text("App Language", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = IceWhite)
                                }
                                Spacer(Modifier.height(8.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                                    CyberPrimaryButton(
                                        text = "ENGLISH",
                                        onClick = { viewModel.setLanguage(AppLanguage.ENGLISH) },
                                        modifier = Modifier.weight(1f)
                                    )
                                    CyberGoldButton(
                                        text = "हिन्दी (HINDI)",
                                        onClick = { viewModel.setLanguage(AppLanguage.HINDI) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    "Currently active: ${lang.label}. Additional Indian regional and international languages are planned for future releases.",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SlateMuted
                                )
                            }
                        }
                    }

                    item {
                        GlassCard(onClick = { onNavigate(Routes.ABOUT) }, modifier = Modifier.fillMaxWidth()) {
                            Text(strings.aboutHeading, style = MaterialTheme.typography.titleMedium, color = IceWhite)
                        }
                    }

                    item {
                        GlassCard(onClick = { onNavigate(Routes.FEEDBACK) }, modifier = Modifier.fillMaxWidth()) {
                            Text(strings.feedbackHeading, style = MaterialTheme.typography.titleMedium, color = GoldBright)
                        }
                    }
                }
            }
        }
    }
}
