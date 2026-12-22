package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.LocalCyberXStrings
import com.example.data.VerifiedCyberFacts
import com.example.data.VerifiedIntelSources
import com.example.ui.components.CyberBackground
import com.example.ui.components.CyberGoldButton
import com.example.ui.components.CyberPillBadge
import com.example.ui.components.CyberTopBar
import com.example.ui.components.GlassCard
import com.example.ui.theme.GoldBright
import com.example.ui.theme.IceWhite
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMuted

@Composable
fun IntelHubScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val strings = LocalCyberXStrings.current
    val context = LocalContext.current

    fun openExternal(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        runCatching { context.startActivity(intent) }
    }

    CyberBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CyberTopBar(
                title = strings.intelHubTitle,
                subtitle = "OFFICIAL VERIFIED DIRECTORY",
                onBack = onBack
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .clip(RoundedCornerShape(20.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_intel_hub_banner_1797950885306),
                            contentDescription = "Cyber Intelligence Hub Banner",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color.Transparent, ObsidianVoid.copy(alpha = 0.9f))
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp)
                        ) {
                            CyberPillBadge("ZERO FABRICATED NEWS", GoldBright)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Direct Official Advisories & Verified Sources",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                color = IceWhite
                            )
                        }
                    }
                }

                item {
                    GlassCard(borderColor = NeonCyan.copy(alpha = 0.3f)) {
                        Row(verticalAlignment = Alignment.Top) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = NeonCyan,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "To prevent misinformation, Cyber X never fabricates breaking news or statistics. Tap any verified government or regulatory portal below to read official live advisories directly from the source.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SlateLight
                            )
                        }
                    }
                }

                item {
                    Text(
                        text = "OFFICIAL ADVISORY PORTALS",
                        style = MaterialTheme.typography.labelMedium,
                        color = NeonCyan
                    )
                }

                items(VerifiedIntelSources) { source ->
                    GlassCard(
                        borderColor = source.accent.copy(alpha = 0.45f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Verified,
                                        contentDescription = "Verified source",
                                        tint = source.accent,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = source.name,
                                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                        color = IceWhite
                                    )
                                }
                                CyberPillBadge("OFFICIAL", source.accent)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = source.role,
                                style = MaterialTheme.typography.labelSmall,
                                color = source.accent
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = source.focusArea,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = IceWhite
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = source.keyFact,
                                style = MaterialTheme.typography.bodyMedium,
                                color = SlateMuted
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            CyberGoldButton(
                                text = "OPEN OFFICIAL PORTAL",
                                icon = Icons.AutoMirrored.Filled.OpenInNew,
                                onClick = { openExternal(source.url) },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "VERIFIED CYBERSECURITY FACTS",
                        style = MaterialTheme.typography.labelMedium,
                        color = GoldBright
                    )
                }

                items(VerifiedCyberFacts) { fact ->
                    GlassCard(goldAccent = false) {
                        Column {
                            CyberPillBadge(fact.category, GoldBright)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = fact.title,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = IceWhite
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = fact.detail,
                                style = MaterialTheme.typography.bodyMedium,
                                color = SlateLight
                            )
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}
