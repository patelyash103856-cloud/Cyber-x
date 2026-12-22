package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.core.CyberXRepository
import com.example.core.LocalCyberXStrings
import com.example.core.attemptAutoSignIn
import com.example.core.configureAppCheck
import com.example.core.stringsFor
import com.example.data.Routes
import com.example.ui.CyberXViewModel
import com.example.ui.screens.AboutCyberXScreen
import com.example.ui.screens.AccountScreen
import com.example.ui.screens.CyberCompanionScreen
import com.example.ui.screens.CyberHarmonyScreen
import com.example.ui.screens.CyberQuestScreen
import com.example.ui.screens.CyberTrapSimulatorScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.DigitalRightsScreen
import com.example.ui.screens.EmergencyArmorScreen
import com.example.ui.screens.FeedbackScreen
import com.example.ui.screens.IntelHubScreen
import com.example.ui.screens.JuniorCyberZoneScreen
import com.example.ui.screens.MissionBriefingScreen
import com.example.ui.screens.NotificationsScreen
import com.example.ui.screens.PrivacyFortressScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SmartShieldAiScreen
import com.example.ui.screens.ThreatArenaScreen
import com.example.ui.screens.TraceShieldScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.CyberXTheme
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure Firebase App Check with launch intent before UI, ViewModels, or Firebase calls
        configureAppCheck(this, intent)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )

        setContent {
            CyberXTheme {
                CyberXApp()
            }
        }
    }
}

@Composable
private fun CyberXApp() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context) }

    val viewModel: CyberXViewModel = viewModel(
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY])
                val db = FirebaseFirestore.getInstance(app.getString(R.string.firestore_database_id))
                CyberXViewModel(CyberXRepository(db))
            }
        }
    )

    // Attempt silent Google auto sign-in without blocking the Welcome / Mission Briefing experience
    LaunchedEffect(Unit) {
        attemptAutoSignIn(
            context = context,
            credentialManager = credentialManager,
            scope = scope,
            onAuthSuccess = {},
            onUnauthenticated = {}
        )
    }

    val lang by viewModel.language.collectAsState()
    val profile by viewModel.profile.collectAsState()
    val navController = rememberNavController()

    CompositionLocalProvider(LocalCyberXStrings provides stringsFor(lang)) {
        NavHost(
            navController = navController,
            startDestination = Routes.WELCOME,
            enterTransition = {
                fadeIn(tween(300)) + slideInHorizontally(tween(320)) { it / 8 }
            },
            exitTransition = {
                fadeOut(tween(240)) + slideOutHorizontally(tween(280)) { -it / 10 }
            },
            popEnterTransition = {
                fadeIn(tween(280)) + slideInHorizontally(tween(300)) { -it / 8 }
            },
            popExitTransition = {
                fadeOut(tween(220)) + slideOutHorizontally(tween(260)) { it / 8 }
            }
        ) {
            composable(Routes.WELCOME) {
                WelcomeScreen(
                    currentLanguage = lang,
                    onToggleLanguage = { viewModel.setLanguage(it) },
                    onStartClick = { navController.navigate(Routes.MISSION) }
                )
            }
            composable(Routes.MISSION) {
                MissionBriefingScreen(
                    onBack = { navController.popBackStack() },
                    onExploreDashboard = {
                        navController.navigate(Routes.DASHBOARD) {
                            popUpTo(Routes.WELCOME) { inclusive = true }
                        }
                    }
                )
            }
            composable(Routes.DASHBOARD) {
                DashboardScreen(
                    currentLanguage = lang,
                    totalScore = profile?.totalScore ?: 0L,
                    onNavigate = { route ->
                        navController.navigate(route) { launchSingleTop = true }
                    }
                )
            }
            composable(Routes.INTEL_HUB) {
                IntelHubScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.CYBER_QUEST) {
                CyberQuestScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
            }
            composable(Routes.SMART_SHIELD) {
                SmartShieldAiScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
            }
            composable(Routes.CYBER_COMPANION) {
                CyberCompanionScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
            }
            composable(Routes.DIGITAL_RIGHTS) {
                DigitalRightsScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.CYBER_TRAP) {
                CyberTrapSimulatorScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.CYBER_HARMONY) {
                CyberHarmonyScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
            }
            composable(Routes.PRIVACY_FORTRESS) {
                PrivacyFortressScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
            }
            composable(Routes.TRACE_SHIELD) {
                TraceShieldScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.THREAT_ARENA) {
                ThreatArenaScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.EMERGENCY_ARMOR) {
                EmergencyArmorScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.JUNIOR_ZONE) {
                JuniorCyberZoneScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.ABOUT) {
                AboutCyberXScreen(
                    onBack = { navController.popBackStack() },
                    onFeedback = { navController.navigate(Routes.FEEDBACK) }
                )
            }
            composable(Routes.FEEDBACK) {
                FeedbackScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onOpenAccount = { navController.navigate(Routes.ACCOUNT) }
                )
            }
            composable(Routes.ACCOUNT) {
                AccountScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onNavigate = { route -> navController.navigate(route) { launchSingleTop = true } }
                )
            }
            composable(Routes.SEARCH) {
                SearchScreen(
                    onBack = { navController.popBackStack() },
                    onNavigate = { route -> navController.navigate(route) { launchSingleTop = true } }
                )
            }
            composable(Routes.NOTIFICATIONS) {
                NotificationsScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onNavigate = { route -> navController.navigate(route) { launchSingleTop = true } }
                )
            }
            composable(Routes.SETTINGS) {
                SettingsScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onNavigate = { route -> navController.navigate(route) { launchSingleTop = true } }
                )
            }
        }
    }
}
