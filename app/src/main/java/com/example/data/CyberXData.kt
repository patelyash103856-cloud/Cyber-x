package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Dangerous
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ui.theme.AlertCrimson
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberEmerald
import com.example.ui.theme.ElectricBlueBright
import com.example.ui.theme.MetallicGold
import com.example.ui.theme.NeonCyan

// --- Navigation Routes ---
object Routes {
    const val WELCOME = "welcome"
    const val MISSION = "mission"
    const val DASHBOARD = "dashboard"
    const val INTEL_HUB = "intel_hub"
    const val CYBER_QUEST = "cyber_quest"
    const val SMART_SHIELD = "smart_shield"
    const val CYBER_COMPANION = "cyber_companion"
    const val DIGITAL_RIGHTS = "digital_rights"
    const val CYBER_TRAP = "cyber_trap"
    const val CYBER_HARMONY = "cyber_harmony"
    const val PRIVACY_FORTRESS = "privacy_fortress"
    const val TRACE_SHIELD = "trace_shield"
    const val THREAT_ARENA = "threat_arena"
    const val EMERGENCY_ARMOR = "emergency_armor"
    const val JUNIOR_ZONE = "junior_zone"
    const val ABOUT = "about"
    const val FEEDBACK = "feedback"
    const val ACCOUNT = "account"
    const val SEARCH = "search"
    const val NOTIFICATIONS = "notifications"
    const val SETTINGS = "settings"
}

data class ModuleItem(
    val id: String,
    val number: String,
    val title: String,
    val titleHi: String,
    val subtitle: String,
    val subtitleHi: String,
    val route: String,
    val icon: ImageVector,
    val accent: Color,
    val badge: String? = null
)

val MainModules = listOf(
    ModuleItem("quest", "01", "Cyber Quest", "साइबर क्वेस्ट", "3-level interactive safety quiz", "3-स्तरीय सुरक्षा क्विज़", Routes.CYBER_QUEST, Icons.Default.Quiz, NeonCyan, "27 Qs"),
    ModuleItem("shield_ai", "02", "Smart Shield AI", "स्मार्ट शील्ड AI", "Describe a threat for AI action plan", "AI खतरा विश्लेषण", Routes.SMART_SHIELD, Icons.Default.Psychology, ElectricBlueBright, "LIVE AI"),
    ModuleItem("companion", "03", "Cyber Companion", "साइबर साथी", "24/7 cyber safety chat mentor", "ऑनलाइन सुरक्षा चैटबॉट", Routes.CYBER_COMPANION, Icons.Default.SupportAgent, CyanBadge, "LIVE AI"),
    ModuleItem("rights", "04", "Digital Rights", "डिजिटल अधिकार", "Indian cyber laws & privacy rights", "भारतीय साइबर कानून", Routes.DIGITAL_RIGHTS, Icons.Default.Gavel, MetallicGold, "VERIFIED"),
    ModuleItem("trap", "05", "Cyber Trap Sim", "साइबर ट्रैप सिम्युलेटर", "SMS, WhatsApp & scam call demos", "फ़र्ज़ी कॉल और संदेश", Routes.CYBER_TRAP, Icons.Default.Sms, CyberAmber, "DEMO SIM"),
    ModuleItem("harmony", "06", "Cyber Harmony", "साइबर हार्मनी", "Stop cyberbullying & review comments", "सम्मानजनक संवाद", Routes.CYBER_HARMONY, Icons.Default.Handshake, CyberEmerald, "AI CHECK"),
    ModuleItem("privacy", "07", "Privacy Fortress", "प्राइवेसी फ़ोर्ट्रेस", "App guides, 2FA & permissions", "ऐप गोपनीयता गाइड", Routes.PRIVACY_FORTRESS, Icons.Default.Lock, NeonCyan),
    ModuleItem("trace", "08", "Trace Shield", "ट्रेस शील्ड", "Digital footprint & cleanup tool", "डिजिटल फ़ुटप्रिंट", Routes.TRACE_SHIELD, Icons.Default.Fingerprint, ElectricBlueBright),
    ModuleItem("arena", "09", "Threat Arena", "थ्रेट अरीना", "Password Battle & AI Detector", "पासवर्ड और AI जाँच", Routes.THREAT_ARENA, Icons.Default.SmartToy, MetallicGold, "2 GAMES"),
    ModuleItem("armor", "10", "Emergency Armor", "आपातकालीन कवच", "1930 Helpline & cybercrime.gov.in", "1930 हेल्पलाइन गाइड", Routes.EMERGENCY_ARMOR, Icons.Default.Shield, AlertCrimson, "1930")
)

private val CyanBadge get() = Color(0xFF22D3EE)

// --- Cyber Quest (3 levels x 3 stages x 3 questions = 27 unique questions) ---
enum class QuestDifficulty(val label: String, val labelHi: String, val key: String, val accent: Color) {
    BASIC("Basic", "बेसिक", "BASIC", CyberEmerald),
    MODERATE("Moderate", "मध्यम", "MODERATE", CyberAmber),
    ADVANCED("Advanced", "उन्नत", "ADVANCED", AlertCrimson)
}

data class QuizQuestion(
    val id: String,
    val level: QuestDifficulty,
    val stage: Int,
    val topic: String,
    val icon: ImageVector,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

val CyberQuestBank: List<QuizQuestion> = listOf(
    // BASIC - Stage 1
    QuizQuestion("b1_1", QuestDifficulty.BASIC, 1, "OTP Safety", Icons.Default.Lock,
        "A stranger calls claiming to be from your bank and asks for the 6-digit OTP on your phone. What should you do?",
        listOf("Hang up immediately and never share the OTP", "Read the OTP quickly to verify your account", "Send the OTP via SMS instead", "Ask them to wait while you tell your friends"),
        0, "Banks never call asking for OTPs, PINs, or CVV numbers."),
    QuizQuestion("b1_2", QuestDifficulty.BASIC, 1, "Passwords", Icons.Default.Security,
        "Which password is the strongest for protecting your account?",
        listOf("R!v3r#Cloud92!Sky", "12345678", "password2026", "rahul1999"),
        0, "Long passwords mixing uppercase, lowercase, numbers, and symbols resist guessing attacks."),
    QuizQuestion("b1_3", QuestDifficulty.BASIC, 1, "Stranger Danger", Icons.Default.ChildCare,
        "Someone you only met in an online game asks for your school name and home address. What is the safest action?",
        listOf("Do not share it, block if needed, and tell a trusted adult", "Share only your home street name", "Send a photo of your school gate", "Meet them after school with a friend"),
        0, "Never share personal location or school details with online strangers."),
    // BASIC - Stage 2
    QuizQuestion("b2_1", QuestDifficulty.BASIC, 2, "Links & Prizes", Icons.Default.Dangerous,
        "You receive a message: 'Congratulations! You won a free phone. Click this short link now!' What should you do?",
        listOf("Ignore and delete it — it is likely a phishing scam", "Click quickly before the prize expires", "Forward it to 10 friends to unlock the prize", "Enter your parent's card details for delivery"),
        0, "Unsolicited prize links are one of the most common phishing traps."),
    QuizQuestion("b2_2", QuestDifficulty.BASIC, 2, "Device Lock", Icons.Default.Lock,
        "When you finish using a shared computer at a library or school, what should you always do?",
        listOf("Log out of all accounts and close the browser", "Leave your email open for next time", "Save your password in the browser", "Turn off the monitor without signing out"),
        0, "Logging out ensures the next user cannot access your accounts."),
    QuizQuestion("b2_3", QuestDifficulty.BASIC, 2, "Kindness Online", Icons.Default.Handshake,
        "A classmate posts an unkind meme about another student in a group chat. How should you respond?",
        listOf("Do not laugh or share it; support the student and inform a teacher/parent", "Share it in another group chat", "Reply with a meaner meme", "Like it so you fit in"),
        0, "Refusing to amplify cyberbullying and reporting it protects everyone."),
    // BASIC - Stage 3
    QuizQuestion("b3_1", QuestDifficulty.BASIC, 3, "Public Wi-Fi", Icons.Default.Security,
        "Why should you avoid online banking or entering passwords on free public Wi-Fi?",
        listOf("Attackers on the same network may intercept unencrypted traffic", "Public Wi-Fi makes passwords longer", "It drains battery instantly", "Banks block all mobile phones"),
        0, "Use mobile data or a trusted private network for sensitive actions."),
    QuizQuestion("b3_2", QuestDifficulty.BASIC, 3, "App Permissions", Icons.Default.Fingerprint,
        "A simple flashlight app asks for access to your Contacts, SMS, and Microphone. What should you do?",
        listOf("Deny those permissions and uninstall the suspicious app", "Allow everything so it glows brighter", "Share the app with family", "Turn on airplane mode forever"),
        0, "Apps should only request permissions directly needed for their purpose."),
    QuizQuestion("b3_3", QuestDifficulty.BASIC, 3, "Updates", Icons.Default.Shield,
        "Why do phones and laptops ask you to install security updates regularly?",
        listOf("Updates patch security holes that hackers could exploit", "They only change wallpaper colors", "They delete all your photos", "They slow down the internet"),
        0, "Timely software updates close known vulnerabilities."),

    // MODERATE - Stage 1
    QuizQuestion("m1_1", QuestDifficulty.MODERATE, 1, "UPI Scams", Icons.Default.Dangerous,
        "A buyer on a classifieds site sends you a UPI QR code and says 'Scan and enter PIN to receive money.' What happens if you do?",
        listOf("Money is deducted from YOUR account — UPI PIN is only to send money", "Money instantly arrives in your bank", "The app gives you cashback", "It verifies your phone number"),
        0, "You never need to enter a UPI PIN or scan a QR code to receive money."),
    QuizQuestion("m1_2", QuestDifficulty.MODERATE, 1, "Two-Factor Auth", Icons.Default.Lock,
        "Which form of Two-Step Verification (2FA) is strongest against SIM-swap attacks?",
        listOf("Authenticator app (TOTP) or hardware security key", "SMS text message codes", "Birthday as a backup question", "Sharing a secret word with a friend"),
        0, "App-based codes and hardware keys are not tied to your SIM card."),
    QuizQuestion("m1_3", QuestDifficulty.MODERATE, 1, "URL Spoofing", Icons.Default.Quiz,
        "Look closely at these URLs. Which one is most likely a phishing copy of a bank website?",
        listOf("https://secure-login-myb4nk.xyz/verify", "https://www.rbi.org.in", "https://cybercrime.gov.in", "https://www.npci.org.in"),
        0, "Misspelled brand words and unusual domains like '.xyz' are red flags."),
    // MODERATE - Stage 2
    QuizQuestion("m2_1", QuestDifficulty.MODERATE, 2, "WhatsApp Safety", Icons.Default.Chat,
        "A friend's WhatsApp asks for urgent money and says 'My phone mic is broken, don't call.' What should you do?",
        listOf("Verify independently via a normal phone call or family member first", "Transfer money immediately to be helpful", "Send gift cards instead", "Ask them to send their bank password"),
        0, "Account takeover scams often impersonate friends urgently requesting money."),
    QuizQuestion("m2_2", QuestDifficulty.MODERATE, 2, "Digital Footprint", Icons.Default.Fingerprint,
        "If you post a photo to a 'Private' social media account, can it still be shared publicly?",
        listOf("Yes — followers can take screenshots, download, or screen-record it", "No, private posts are impossible to copy", "Only after 30 days", "Only on laptops, not phones"),
        0, "Privacy settings limit audience, but never stop screenshots or copies."),
    QuizQuestion("m2_3", QuestDifficulty.MODERATE, 2, "Backup Strategy", Icons.Default.Security,
        "What is the best protection against losing precious files to ransomware?",
        listOf("Keeping offline/cloud encrypted backups disconnected from daily use", "Paying the ransom quickly", "Renaming files to .txt", "Turning off the screen brightness"),
        0, "Regular backups let you recover cleanly without paying attackers."),
    // MODERATE - Stage 3
    QuizQuestion("m3_1", QuestDifficulty.MODERATE, 3, "Evidence", Icons.Default.Gavel,
        "If someone threatens or harasses you online, what should you do BEFORE blocking them?",
        listOf("Save screenshots with usernames, URLs, timestamps, and message logs", "Delete the chat so nobody sees it", "Threaten them back publicly", "Create a fake account to prank them"),
        0, "Preserved evidence helps cybercrime investigators act effectively."),
    QuizQuestion("m3_2", QuestDifficulty.MODERATE, 3, "Helpline", Icons.Default.Call,
        "In India, what is the official toll-free helpline number for immediate reporting of financial cyber fraud?",
        listOf("1930", "1100", "1800-000", "9090"),
        0, "Calling 1930 quickly increases the chance of freezing fraudulent fund transfers."),
    QuizQuestion("m3_3", QuestDifficulty.MODERATE, 3, "Password Reuse", Icons.Default.Lock,
        "Why is reusing the same password across email, gaming, and shopping apps risky?",
        listOf("A single breach exposes all other accounts via credential stuffing", "It makes phones run hotter", "It prevents notifications", "It logs you out every hour"),
        0, "Unique passwords isolate any single website breach."),

    // ADVANCED - Stage 1
    QuizQuestion("a1_1", QuestDifficulty.ADVANCED, 1, "AI Deepfakes", Icons.Default.SmartToy,
        "A video call shows your manager asking for an urgent confidential transfer, but lip-sync lags slightly. What is your best defense?",
        listOf("Pause and verify through an out-of-band trusted phone number or policy", "Proceed because you recognize their face", "Record the video and post it publicly", "Ask the caller if they are an AI"),
        0, "Real-time AI voice/video cloning requires out-of-band verification protocols."),
    QuizQuestion("a1_2", QuestDifficulty.ADVANCED, 1, "Digital Arrest Scam", Icons.Default.Gavel,
        "A caller wearing a police uniform on video demands money to clear your name during a 'digital arrest.' What is the truth?",
        listOf("Law enforcement does NOT conduct 'digital arrests' or demand money online", "It is a standard online fine procedure", "You must stay on video for 48 hours", "Transfer funds to a 'safe RBI escrow' account"),
        0, "'Digital arrest' video calls are sophisticated extortion scams. Report via 1930 or cybercrime.gov.in."),
    QuizQuestion("a1_3", QuestDifficulty.ADVANCED, 1, "Metadata", Icons.Default.Fingerprint,
        "What hidden data can an unedited smartphone photo often reveal when sent as a raw document?",
        listOf("GPS coordinates, camera model, date, and time in EXIF metadata", "Your bank balance", "Your Wi-Fi password", "Your contacts list"),
        0, "Strip location metadata or disable camera location tags before sharing originals."),
    // ADVANCED - Stage 2
    QuizQuestion("a2_1", QuestDifficulty.ADVANCED, 2, "Malicious APK", Icons.Default.Dangerous,
        "Why should you never install '.apk' files sent via WhatsApp or SMS claiming to be 'E-Challan' or 'Bank Update' apps?",
        listOf("Sideloaded APKs can contain malware that steals OTPs and controls your phone", "They use too much storage space", "They only work in landscape mode", "They expire in 10 minutes"),
        0, "Always install apps exclusively from official verified app stores."),
    QuizQuestion("a2_2", QuestDifficulty.ADVANCED, 2, "DPDP Rights", Icons.Default.Gavel,
        "Under India's Digital Personal Data Protection (DPDP) Act, 2023, what right does a Data Principal hold?",
        listOf("Right to access, correct, erase personal data, and seek grievance redressal", "Right to access everyone else's bank records", "Right to skip passwords legally", "Right to disable antivirus software"),
        0, "The DPDP Act establishes consent-based data processing and individual correction/erasure rights."),
    QuizQuestion("a2_3", QuestDifficulty.ADVANCED, 2, "OAuth Phishing", Icons.Default.Security,
        "When an unfamiliar app asks you to 'Sign in with Google' and requests permission to 'Read and delete all emails,' what risk exists?",
        listOf("Consent phishing grants attackers persistent access without needing your password", "No risk because it uses Google branding", "It only reads email subject lines", "It logs you out safely after 5 seconds"),
        0, "Always review requested OAuth scopes and revoke unused third-party apps."),
    // ADVANCED - Stage 3
    QuizQuestion("a3_1", QuestDifficulty.ADVANCED, 3, "SIM Swap", Icons.Default.Call,
        "Your phone suddenly loses cellular signal for hours while others nearby have service, and you get bank alerts. What should you suspect?",
        listOf("A possible SIM-swap attack — contact your telecom operator and bank immediately", "Just normal battery saving", "A screen brightness glitch", "An automatic OS theme update"),
        0, "Unexpected signal loss plus account alerts is a classic SIM-swap warning sign."),
    QuizQuestion("a3_2", QuestDifficulty.ADVANCED, 3, "CERT-In", Icons.Default.Shield,
        "Which Indian national agency serves as the official nodal body for responding to computer security incidents?",
        listOf("CERT-In (Indian Computer Emergency Response Team)", "TRAI Gaming Division", "ISRO Telemetry Board", "NITI Transport Cell"),
        0, "CERT-In (https://www.cert-in.org.in/) coordinates national cybersecurity advisories and incident response."),
    QuizQuestion("a3_3", QuestDifficulty.ADVANCED, 3, "Supply Chain", Icons.Default.SmartToy,
        "Which practice best protects against spoofed QR codes pasted physically over real merchant QR stickers?",
        listOf("Verify the recipient's registered bank/business name on screen before entering PIN", "Pay faster so nobody waits", "Disable screen lock before paying", "Scan from farther away"),
        0, "Always confirm the exact payee name displayed inside the UPI app prior to authorizing.")
)

// --- Digital Rights (Verified Official Indian Legal Frameworks) ---
data class LegalRightTopic(
    val title: String,
    val badge: String,
    val summary: String,
    val keyPoints: List<String>,
    val referenceUrl: String
)

val DigitalRightsTopics = listOf(
    LegalRightTopic(
        title = "IT Act, 2000 (Key Cyber Provisions)",
        badge = "INDIA LAW",
        summary = "The Information Technology Act, 2000 provides the legal foundation for electronic governance, cybercrimes, and penalties in India.",
        keyPoints = listOf(
            "Section 66C: Identity theft using someone else's password, signature, or unique ID.",
            "Section 66D: Cheating by personation using a computer resource or communication device.",
            "Section 66E: Violation of privacy by capturing or publishing private images without consent.",
            "Section 67 / 67A: Publishing or transmitting obscene or sexually explicit material electronically."
        ),
        referenceUrl = "https://www.meity.gov.in/"
    ),
    LegalRightTopic(
        title = "Digital Personal Data Protection Act, 2023",
        badge = "PRIVACY LAW",
        summary = "Establishes consent-based processing of digital personal data in India and empowers citizens (Data Principals) with clear rights.",
        keyPoints = listOf(
            "Notice & Consent: Platforms must explain what data they collect and why.",
            "Right to Access & Correction: Request summaries and fix inaccurate personal records.",
            "Right to Erasure: Ask services to delete data when purpose is fulfilled or consent withdrawn.",
            "Children's Data Protection: Verifiable parental consent required; bans behavioral tracking of minors."
        ),
        referenceUrl = "https://www.meity.gov.in/"
    ),
    LegalRightTopic(
        title = "Cyberbullying & Online Harassment",
        badge = "SAFETY",
        summary = "Repeated abusive messaging, stalking, impersonation, doxxing, or sharing non-consensual images is punishable under Indian law.",
        keyPoints = listOf(
            "Do not retaliate — preserve screenshots, URLs, account handles, and timestamps.",
            "Use in-app reporting tools first, then block the harasser.",
            "File complaints on the National Cybercrime Reporting Portal (cybercrime.gov.in), which includes a dedicated track for women & children.",
            "Minors should always involve a trusted parent, guardian, or school counselor."
        ),
        referenceUrl = "https://cybercrime.gov.in/"
    ),
    LegalRightTopic(
        title = "Digital Responsibilities",
        badge = "ETHICS",
        summary = "Safe digital citizenship balances your rights with respect for others' privacy, dignity, and truth.",
        keyPoints = listOf(
            "Verify news and forwards before sharing to prevent misinformation.",
            "Never create fake profiles, impersonate others, or share private screenshots.",
            "Respect copyright and give credit for digital art, photos, and writing.",
            "Protect younger family members with safe browsing habits and open communication."
        ),
        referenceUrl = "https://www.cert-in.org.in/"
    )
)

// --- Official Verified Intelligence Hub Sources (NO fabricated breaking news!) ---
data class VerifiedAdvisorySource(
    val name: String,
    val role: String,
    val url: String,
    val focusArea: String,
    val keyFact: String,
    val accent: Color
)

val VerifiedIntelSources = listOf(
    VerifiedAdvisorySource(
        name = "CERT-In",
        role = "Indian Computer Emergency Response Team",
        url = "https://www.cert-in.org.in/",
        focusArea = "Official vulnerability alerts, malware warnings & security advisories",
        keyFact = "Nodal national agency under MeitY responding to cybersecurity incidents and publishing software patch alerts.",
        accent = NeonCyan
    ),
    VerifiedAdvisorySource(
        name = "National Cybercrime Portal",
        role = "Ministry of Home Affairs (I4C)",
        url = "https://cybercrime.gov.in/",
        focusArea = "File online cybercrime complaints, track status & access citizen safety handbooks",
        keyFact = "Operates Helpline 1930 for rapid reporting of online financial frauds alongside dedicated women & child safety reporting.",
        accent = AlertCrimson
    ),
    VerifiedAdvisorySource(
        name = "RBI (Reserve Bank of India)",
        role = "Banking & Digital Payment Advisories",
        url = "https://www.rbi.org.in/",
        focusArea = "Customer liability protection, KYC scam alerts & 'RBI Kehta Hai' awareness",
        keyFact = "RBI never calls or emails asking for passwords, OTPs, PINs, or money transfers to 'safe accounts'.",
        accent = MetallicGold
    ),
    VerifiedAdvisorySource(
        name = "NPCI",
        role = "National Payments Corporation of India",
        url = "https://www.npci.org.in/",
        focusArea = "UPI, RuPay & FASTag safety guidelines and fraud prevention alerts",
        keyFact = "Remember the golden UPI rule: your UPI PIN is ONLY required to debit/send money — never to receive money.",
        accent = CyberEmerald
    )
)

data class CyberFactCard(
    val title: String,
    val detail: String,
    val category: String
)

val VerifiedCyberFacts = listOf(
    CyberFactCard("Golden Rule of OTP", "An OTP is a one-time key to authorize a transaction or login. No legitimate bank, police officer, or delivery agent ever asks for it.", "FRAUD DEFENSE"),
    CyberFactCard("No 'Digital Arrest' Exists", "Indian law enforcement agencies never conduct interrogations, arrests, or fine collections over Skype/WhatsApp video calls.", "EXTORTION ALERT"),
    CyberFactCard("First-Hour Financial Action", "Reporting unauthorized digital transactions immediately on 1930 and with your bank gives investigators the strongest chance to trace/hold funds.", "HELPLINE 1930"),
    CyberFactCard("Passkeys & MFA", "Enabling two-step verification blocks the vast majority of automated account takeover attempts even if a password leaks.", "ACCOUNT SECURITY")
)

// --- Cyber Trap Simulator (Strictly Fictional Educational Demos) ---
enum class TrapChannel(val label: String, val icon: ImageVector) {
    SMS("SMS", Icons.Default.Sms),
    WHATSAPP("WhatsApp", Icons.Default.Chat),
    CALL("Call", Icons.Default.Call)
}

data class TrapScenario(
    val id: String,
    val channel: TrapChannel,
    val senderLabel: String,
    val headline: String,
    val messageBody: String,
    val choices: List<TrapChoice>
)

data class TrapChoice(
    val label: String,
    val isSafe: Boolean,
    val feedback: String
)

val TrapScenarios = listOf(
    TrapScenario(
        "sms_prize", TrapChannel.SMS, "VM-PRZWIN (Fictional)",
        "Lottery / KYC Suspension SMS",
        "URGENT: Your mobile wallet KYC expires in 2 hours! Update immediately at http://kyc-fast-update.example to keep your account active.",
        listOf(
            TrapChoice("Delete message & check official app directly", true, "Smart move! Real banks/wallets never threaten 2-hour suspension via random short links."),
            TrapChoice("Tap the link and enter OTP to verify", false, "Risky! That link leads to a fake site designed to steal your login and OTP."),
            TrapChoice("Forward to family group to ask them to click", false, "Never forward suspicious links — warn them instead without spreading the URL.")
        )
    ),
    TrapScenario(
        "wa_boss", TrapChannel.WHATSAPP, "Unknown Number (+91 00000-XXXXX)",
        "Fake Friend / Urgent Money Request",
        "Hey! I lost my phone and using a friend's number. My UPI isn't working — please send ₹4,500 urgently, I'll return tonight. Don't call, bad signal!",
        listOf(
            TrapChoice("Call your friend's real saved number to verify", true, "Spot on! Scammers create urgency and forbid calling to stop you from verifying."),
            TrapChoice("Send the money right away to help out", false, "Never transfer money based solely on an unverified text message."),
            TrapChoice("Share your debit card photo instead", false, "Never share card numbers, expiry, or CVV with anyone.")
        )
    ),
    TrapScenario(
        "call_scam", TrapChannel.CALL, "Fictional Caller: 'Cyber Cell Desk'",
        "Simulated 'Digital Arrest' Video Call Warning",
        "\"This is an automated warning. A parcel with your Aadhaar number was seized. Stay on this call and transfer a refundable deposit immediately or face arrest.\"",
        listOf(
            TrapChoice("Decline / Hang up & report on cybercrime.gov.in", true, "Correct! Real police never arrest people via phone or demand refundable deposits online."),
            TrapChoice("Answer and stay silent for 2 hours", false, "Scammers rely on fear and isolation to pressure victims. Disconnect immediately."),
            TrapChoice("Read your bank account balance to prove innocence", false, "Never disclose financial details to unverified callers.")
        )
    )
)

// --- Privacy Fortress Guides ---
data class AppPrivacyGuide(
    val appName: String,
    val accent: Color,
    val steps: List<String>
)

val PrivacyGuides = listOf(
    AppPrivacyGuide("WhatsApp", CyberEmerald, listOf(
        "Enable Two-Step Verification with a 6-digit PIN + recovery email.",
        "Set Last Seen, Profile Photo & About to 'My Contacts' or 'Nobody'.",
        "Turn on 'Silence Unknown Callers' under Settings → Privacy → Calls.",
        "Disable automatic media downloads from unknown groups."
    )),
    AppPrivacyGuide("Instagram", Color(0xFFE1306C), listOf(
        "Switch account to Private (especially for teens and children).",
        "Turn on Authenticator App Two-Factor Authentication.",
        "Enable Hidden Words to filter offensive DMs and comments automatically.",
        "Review Accounts Center → Login Activity regularly."
    )),
    AppPrivacyGuide("Google Account", ElectricBlueBright, listOf(
        "Turn on 2-Step Verification and generate backup codes.",
        "Run Google Security Checkup & remove unused third-party app permissions.",
        "Check Location History / Web & App Activity auto-delete timers.",
        "Avoid sharing account recovery codes with anyone."
    )),
    AppPrivacyGuide("Facebook", NeonCyan, listOf(
        "Run Privacy Checkup → Lock Profile or limit posts to Friends Only.",
        "Enable login alerts for unrecognized browsers or phones.",
        "Review who can search you by phone number or email.",
        "Disable tag approvals bypass so you control what appears on your timeline."
    ))
)

// --- Trace Shield Checklist ---
data class FootprintQuestion(
    val question: String,
    val safeLabel: String,
    val riskyLabel: String,
    val tip: String
)

val FootprintQuestions = listOf(
    FootprintQuestion("Do you use different passwords for your main email and social apps?", "Unique Passwords", "Same Password", "Unique passwords stop one data breach from unlocking your other accounts."),
    FootprintQuestion("Is your main social profile set to Private or Friends-Only?", "Private", "Public", "Public posts can be scraped, indexed, or reused without your knowledge."),
    FootprintQuestion("Do you turn off GPS / Location tagging when posting photos online?", "Location Off", "Always Tagged", "Live location tags reveal daily routines, home, and school locations."),
    FootprintQuestion("Do you review and delete old unused accounts and app permissions?", "Regular Cleanup", "Never Check", "Old forgotten accounts expand your exposed digital footprint."),
    FootprintQuestion("Before posting a photo of a friend, do you ask their consent?", "Always Ask", "Post Directly", "Respecting others' privacy keeps everyone safer and builds trust.")
)

// --- AI / Unscam Detector (Threat Arena Activity 2) ---
data class MediaClueChallenge(
    val id: String,
    val level: String,
    val headline: String,
    val scenarioType: String,
    val clues: List<String>,
    val likelySynthetic: Boolean,
    val explanation: String
)

val UnscamChallenges = listOf(
    MediaClueChallenge(
        "u1", "Basic", "Too-Perfect Celebrity Giveaway Post",
        "Video Thumbnail & Caption",
        listOf("Extra finger shadow on microphone stand", "Unnatural glowing skin with zero pores", "Caption urges 'Scan QR in 5 minutes to double money!'"),
        true, "Multiple visual artifacts plus financial urgency strongly suggest AI manipulation & scam intent."
    ),
    MediaClueChallenge(
        "u2", "Moderate", "Official Government Advisory Screenshot",
        "Public Notice Graphic",
        listOf("Published directly on https://www.cert-in.org.in/", "No urgency requesting money or OTP", "Consistent typography and verifiable reference ID"),
        false, "Cross-checking directly on the official .gov.in/.org.in domain is the best way to confirm authenticity."
    ),
    MediaClueChallenge(
        "u3", "Advanced", "Urgent Voice Note From 'Relative'",
        "Audio Message Analysis",
        listOf("Flat emotional pacing during an 'emergency'", "Slight metallic echo around consonant sounds", "Immediately requests payment to a stranger's UPI handle"),
        true, "Modern voice clones can sound astonishingly real — detection is never 100% certain, so always call back on a known number."
    )
)

// --- Cyber Harmony Scenarios ---
data class HarmonyScenario(
    val comment: String,
    val context: String,
    val isHarmful: Boolean,
    val lesson: String
)

val HarmonyScenarios = listOf(
    HarmonyScenario(
        "\"Nobody wants you in this group, delete your account loser!\"",
        "Comment on a classmate's hobby drawing",
        true, "Direct exclusion and insults are cyberbullying. Do not retaliate — report, block, and encourage the student kindly."
    ),
    HarmonyScenario(
        "\"Great effort on the shading! Maybe try slightly brighter highlights next time.\"",
        "Feedback on a digital art post",
        false, "Constructive, kind suggestions help creators grow without hurting feelings."
    ),
    HarmonyScenario(
        "\"Everyone laugh at this embarrassing photo we cropped from her private story!\"",
        "Group chat message",
        true, "Sharing private images without consent violates dignity and privacy laws. Refuse to share, save evidence, and tell a trusted adult."
    )
)

// --- Junior Cyber Zone ---
data class JuniorGameCard(
    val title: String,
    val prompt: String,
    val optionA: String,
    val optionB: String,
    val aIsSafe: Boolean,
    val rewardText: String
)

val JuniorGames = listOf(
    JuniorGameCard(
        "Free Game Gems Trap",
        "A pop-up shouts: 'Get 10,000 FREE GEMS! Enter Mom's card PIN!' What do you pick?",
        "Close the pop-up & ask parents",
        "Type the PIN quickly",
        true, "Awesome! Free gem pop-ups are sneaky tricks to steal real money."
    ),
    JuniorGameCard(
        "Password Superhero",
        "Which secret door code keeps your digital treehouse safest?",
        "BlueTiger!84#Star",
        "puppy123",
        true, "Super choice! Long mixed codes are super hard for villains to guess."
    ),
    JuniorGameCard(
        "Mystery Link Monster",
        "An unknown player sends a weird link saying 'Cool cheat code inside!' What do you do?",
        "Ignore it & tell a grown-up",
        "Click it to check",
        true, "Way to go! Strange links can sneak bugs onto your tablet."
    )
)
