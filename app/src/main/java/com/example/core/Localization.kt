package com.example.core

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf

enum class AppLanguage(val code: String, val label: String, val nativeLabel: String) {
    ENGLISH("en", "English", "English"),
    HINDI("hi", "Hindi", "हिन्दी")
}

@Immutable
data class CyberXStrings(
    val lang: AppLanguage,
    val tagline: String,
    val welcomeIntro: String,
    val letsStart: String,
    val signOff: String,
    val missionHeading: String,
    val missionIntro: String,
    val cardDigitalShieldTitle: String,
    val cardDigitalShieldDesc: String,
    val cardCyberEthicsTitle: String,
    val cardCyberEthicsDesc: String,
    val cardCyberAwarenessTitle: String,
    val cardCyberAwarenessDesc: String,
    val back: String,
    val goBack: String,
    val exploreDashboard: String,
    val dashboardTitle: String,
    val reportThreat: String,
    val intelHubBadge: String,
    val intelHubTitle: String,
    val intelHubSubtitle: String,
    val exploreModulesHeading: String,
    val navAccount: String,
    val navSearch: String,
    val navNotifications: String,
    val navSettings: String,
    val juniorZoneTitle: String,
    val juniorZoneSubtitle: String,
    val aboutHeading: String,
    val feedbackHeading: String,
    val submitFeedback: String,
    val correctFeedback: String,
    val wrongFeedback: String
)

private val EnglishStrings = CyberXStrings(
    lang = AppLanguage.ENGLISH,
    tagline = "Know the Threat. Protect Your Digital World.",
    welcomeIntro = "Explore the cyber world responsibly, learn digital safety, face interactive challenges and secure your online presence.",
    letsStart = "LET'S START",
    signOff = "With Regards, Cyber Expert",
    missionHeading = "MISSION BRIEFING",
    missionIntro = "The internet is a vast ocean of knowledge and risks. Cyber X's mission is to empower you to be a safe, smart and responsible digital citizen.",
    cardDigitalShieldTitle = "Digital Shield",
    cardDigitalShieldDesc = "Defend your accounts, devices, and privacy using strong passwords, two-step verification, and smart security habits.",
    cardCyberEthicsTitle = "Cyber Ethics",
    cardCyberEthicsDesc = "Practice kindness, respect digital rights, stop cyberbullying, and stand up for a positive online community.",
    cardCyberAwarenessTitle = "Cyber Awareness",
    cardCyberAwarenessDesc = "Recognize phishing links, scam calls, fake offers, and AI-manipulated media before they cause harm.",
    back = "Back",
    goBack = "GO BACK",
    exploreDashboard = "EXPLORE DASHBOARD",
    dashboardTitle = "CYBER X COMMAND",
    reportThreat = "Report",
    intelHubBadge = "LIVE VERIFIED SOURCES",
    intelHubTitle = "Cyber Intelligence Hub",
    intelHubSubtitle = "Official CERT-In, Cybercrime.gov.in, RBI & NPCI advisories, facts and cyber law updates.",
    exploreModulesHeading = "SECURITY MODULES",
    navAccount = "Account",
    navSearch = "Search",
    navNotifications = "Alerts",
    navSettings = "Settings",
    juniorZoneTitle = "Junior Cyber Zone",
    juniorZoneSubtitle = "Fun safety games, money scam puzzles & mini quizzes for young explorers.",
    aboutHeading = "ABOUT CYBER X",
    feedbackHeading = "SHARE FEEDBACK",
    submitFeedback = "SUBMIT FEEDBACK",
    correctFeedback = "Good, right answer! Keep it up!",
    wrongFeedback = "Wrong answer. Try again next time."
)

private val HindiStrings = CyberXStrings(
    lang = AppLanguage.HINDI,
    tagline = "खतरे को जानें। अपनी डिजिटल दुनिया सुरक्षित करें।",
    welcomeIntro = "साइबर दुनिया को जिम्मेदारी से जानें, डिजिटल सुरक्षा सीखें, रोचक चुनौतियों का सामना करें और अपनी ऑनलाइन पहचान सुरक्षित रखें।",
    letsStart = "शुरू करें",
    signOff = "सादर, साइबर विशेषज्ञ",
    missionHeading = "मिशन ब्रीफिंग",
    missionIntro = "इंटरनेट ज्ञान और जोखिमों का विशाल महासागर है। साइबर एक्स का मिशन आपको एक सुरक्षित, समझदार और जिम्मेदार डिजिटल नागरिक बनाना है।",
    cardDigitalShieldTitle = "डिजिटल शील्ड",
    cardDigitalShieldDesc = "मजबूत पासवर्ड, टू-स्टेप वेरिफिकेशन और स्मार्ट सुरक्षा आदतों से अपने अकाउंट, डिवाइस और गोपनीयता की रक्षा करें।",
    cardCyberEthicsTitle = "साइबर नैतिकता",
    cardCyberEthicsDesc = "ऑनलाइन दयालुता अपनाएँ, डिजिटल अधिकारों का सम्मान करें और साइबर बुलिंग रोकने में मदद करें।",
    cardCyberAwarenessTitle = "साइबर जागरूकता",
    cardCyberAwarenessDesc = "फिशिंग लिंक, फर्जी कॉल, नकली ऑफ़र और AI-निर्मित सामग्री को नुकसान से पहले पहचानें।",
    back = "पीछे",
    goBack = "वापस जाएँ",
    exploreDashboard = "डैशबोर्ड देखें",
    dashboardTitle = "साइबर एक्स कमांड",
    reportThreat = "रिपोर्ट",
    intelHubBadge = "आधिकारिक स्रोत",
    intelHubTitle = "साइबर इंटेलिजेंस हब",
    intelHubSubtitle = "CERT-In, Cybercrime.gov.in, RBI और NPCI की आधिकारिक सलाह, तथ्य और साइबर कानून।",
    exploreModulesHeading = "सुरक्षा मॉड्यूल",
    navAccount = "अकाउंट",
    navSearch = "खोजें",
    navNotifications = "अलर्ट",
    navSettings = "सेटिंग्स",
    juniorZoneTitle = "जूनियर साइबर ज़ोन",
    juniorZoneSubtitle = "बच्चों के लिए सुरक्षित गेम, मनी स्कैम पहेलियाँ और मिनी क्विज़।",
    aboutHeading = "साइबर एक्स के बारे में",
    feedbackHeading = "फ़ीडबैक भेजें",
    submitFeedback = "फ़ीडबैक सबमिट करें",
    correctFeedback = "शाबाश, सही जवाब! ऐसे ही आगे बढ़ें!",
    wrongFeedback = "गलत जवाब। अगली बार फिर प्रयास करें।"
)

fun stringsFor(lang: AppLanguage): CyberXStrings =
    if (lang == AppLanguage.HINDI) HindiStrings else EnglishStrings

val LocalCyberXStrings = staticCompositionLocalOf { EnglishStrings }
