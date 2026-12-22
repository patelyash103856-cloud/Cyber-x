package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.core.AppLanguage
import com.example.core.LocalCyberXStrings
import com.example.data.MainModules
import com.example.data.ModuleItem
import com.example.data.Routes
import com.example.ui.components.AnimatedCXLogo
import com.example.ui.components.CyberBackground
import com.example.ui.components.CyberPillBadge
import com.example.ui.components.GlassCard
import com.example.ui.theme.AlertCrimson
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GoldBright
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MetallicGold
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMuted

@Composable
fun CyberXBottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    val strings = LocalCyberXStrings.current
    val items = listOf(
        Triple(Routes.ACCOUNT, strings.navAccount, Icons.Default.AccountCircle),
        Triple(Routes.SEARCH, strings.navSearch, Icons.Default.Search),
        Triple(Routes.NOTIFICATIONS, strings.navNotifications, Icons.Default.Notifications),
        Triple(Routes.SETTINGS, strings.navSettings, Icons.Default.Settings)
    )
    NavigationBar(
        containerColor = DeepNavy.copy(alpha = 0.96f),
        contentColor = IceWhite,
        tonalElevation = 0.dp
    ) {
        items.forEach { (route, label, icon) ->
            val selected = currentRoute == route
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(route) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = label
                    )
                },
                label = {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                        ),
                        maxLines = 1
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = ObsidianVoid,
                    selectedTextColor = NeonCyan,
                    indicatorColor = NeonCyan,
                    unselectedIconColor = SlateMuted,
                    unselectedTextColor = SlateMuted
                ),
                modifier = Modifier.testTag("bottom_nav_$route")
            )
        }
    }
}

@Composable
fun DashboardScreen(
    currentLanguage: AppLanguage,
    totalScore: Long,
    onNavigate: (String) -> Unit
) {
    val strings = LocalCyberXStrings.current
    val isHindi = currentLanguage == AppLanguage.HINDI

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            CyberXBottomBar(
                currentRoute = Routes.DASHBOARD,
                onNavigate = onNavigate
            )
        }
    ) { innerPadding ->
        CyberBackground(modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding(),
                contentAlignment = Alignment.TopCenter
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 160.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 920.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Header with CX monogram, title, and Report button
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                AnimatedCXLogo(size = 46.dp)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = strings.dashboardTitle,
                                        style = MaterialTheme.typography.titleLarge.copy(
                                            letterSpacing = 1.sp,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = IceWhite
                                    )
                                    Text(
                                        text = if (totalScore > 0) "XP $totalScore · ${strings.tagline}" else strings.tagline,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = GoldBright,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            GlassCard(
                                cornerRadius = 14.dp,
                                borderColor = AlertCrimson.copy(alpha = 0.65f),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                                onClick = { onNavigate(Routes.EMERGENCY_ARMOR) },
                                modifier = Modifier.testTag("dashboard_report_button")
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Report,
                                        contentDescription = strings.reportThreat,
                                        tint = AlertCrimson,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = strings.reportThreat,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = AlertCrimson
                                    )
                                }
                            }
                        }
                    }

                    // Prominent Featured Cyber Intelligence Hub Card
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        GlassCard(
                            cornerRadius = 24.dp,
                            goldAccent = true,
                            contentPadding = PaddingValues(0.dp),
                            onClick = { onNavigate(Routes.INTEL_HUB) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("dashboard_intel_hub_card")
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(198.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_intel_hub_banner_1797950885306),
                                    contentDescription = strings.intelHubTitle,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(RoundedCornerShape(24.dp))
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.horizontalGradient(
                                                colors = listOf(
                                                    ObsidianVoid.copy(alpha = 0.94f),
                                                    ObsidianVoid.copy(alpha = 0.72f),
                                                    Color.Transparent
                                                )
                                            )
                                        )
                                )
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(20.dp),
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        CyberPillBadge(text = strings.intelHubBadge, color = NeonCyan)
                                        Icon(
                                            imageVector = Icons.Default.Radar,
                                            contentDescription = null,
                                            tint = GoldBright,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    Column {
                                        Text(
                                            text = strings.intelHubTitle,
                                            style = MaterialTheme.typography.headlineMedium.copy(
                                                fontWeight = FontWeight.Bold
                                            ),
                                            color = IceWhite
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = strings.intelHubSubtitle,
                                            style = MaterialTheme.typography.bodyMedium.copy(color = SlateLight),
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = "OPEN HUB",
                                                style = MaterialTheme.typography.labelLarge.copy(
                                                    color = GoldBright,
                                                    letterSpacing = 1.sp
                                                )
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                                contentDescription = null,
                                                tint = GoldBright,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Section header
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = strings.exploreModulesHeading,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = NeonCyan,
                                    letterSpacing = 1.6.sp
                                )
                            )
                            Text(
                                text = "10 MODULES",
                                style = MaterialTheme.typography.labelSmall,
                                color = SlateMuted
                            )
                        }
                    }

                    // 10 Individual Module Cards
                    items(MainModules, key = { it.id }) { module ->
                        DashboardModuleCard(
                            module = module,
                            isHindi = isHindi,
                            onClick = { onNavigate(module.route) }
                        )
                    }

                    // Junior Cyber Zone Banner Card
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        GlassCard(
                            borderColor = CyberAmber.copy(alpha = 0.5f),
                            onClick = { onNavigate(Routes.JUNIOR_ZONE) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp)
                                .testTag("dashboard_junior_zone_card")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(52.dp)
                                        .clip(CircleShape)
                                        .background(CyberAmber.copy(alpha = 0.16f))
                                        .border(1.dp, CyberAmber.copy(alpha = 0.5f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ChildCare,
                                        contentDescription = strings.juniorZoneTitle,
                                        tint = CyberAmber,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    CyberPillBadge("KIDS & TEENS", CyberAmber)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = strings.juniorZoneTitle,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = IceWhite
                                    )
                                    Text(
                                        text = strings.juniorZoneSubtitle,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SlateMuted,
                                        maxLines = 2
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    tint = CyberAmber
                                )
                            }
                        }
                    }

                    // About CYBER X Quick Entry
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        GlassCard(
                            borderColor = MetallicGold.copy(alpha = 0.4f),
                            onClick = { onNavigate(Routes.ABOUT) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("dashboard_about_card")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = null,
                                        tint = GoldBright,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = strings.aboutHeading,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = IceWhite
                                        )
                                        Text(
                                            text = "Mission, modules overview & 5-star feedback",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SlateMuted
                                        )
                                    }
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    tint = GoldBright
                                )
                            }
                        }
                    }

                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun DashboardModuleCard(
    module: ModuleItem,
    isHindi: Boolean,
    onClick: () -> Unit
) {
    GlassCard(
        cornerRadius = 18.dp,
        borderColor = module.accent.copy(alpha = 0.34f),
        onClick = onClick,
        contentPadding = PaddingValues(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(148.dp)
            .testTag("module_card_${module.id}")
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(module.accent.copy(alpha = 0.14f))
                        .border(1.dp, module.accent.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = module.icon,
                        contentDescription = module.title,
                        tint = module.accent,
                        modifier = Modifier.size(22.dp)
                    )
                }
                if (module.badge != null) {
                    CyberPillBadge(text = module.badge, color = module.accent)
                } else {
                    Text(
                        text = module.number,
                        style = MaterialTheme.typography.labelSmall,
                        color = SlateMuted
                    )
                }
            }
            Column {
                Text(
                    text = if (isHindi) module.titleHi else module.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.5.sp
                    ),
                    color = IceWhite,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (isHindi) module.subtitleHi else module.subtitle,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp, lineHeight = 16.sp),
                    color = SlateMuted,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
