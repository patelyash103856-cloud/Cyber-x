package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricBlueBright
import com.example.ui.theme.GlassSurface
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MetallicGold
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SlateMuted

@Composable
fun CyberBackground(
    modifier: Modifier = Modifier,
    showGrid: Boolean = true,
    content: @Composable BoxScope.() -> Unit
) {
    val infinite = rememberInfiniteTransition(label = "bg_glow")
    val pulse by infinite.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(5500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "orb_pulse"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(ObsidianVoid, DeepNavy, MidnightNavy, ObsidianVoid)
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Subtle electric blue & neon cyan ambient orbs
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(ElectricBlue.copy(alpha = 0.22f), Color.Transparent),
                    center = Offset(w * 0.12f, h * 0.12f),
                    radius = w * 0.65f * pulse
                ),
                radius = w * 0.65f * pulse,
                center = Offset(w * 0.12f, h * 0.12f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(NeonCyan.copy(alpha = 0.12f), Color.Transparent),
                    center = Offset(w * 0.90f, h * 0.35f),
                    radius = w * 0.55f * (2f - pulse)
                ),
                radius = w * 0.55f * (2f - pulse),
                center = Offset(w * 0.90f, h * 0.35f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(MetallicGold.copy(alpha = 0.08f), Color.Transparent),
                    center = Offset(w * 0.5f, h * 0.88f),
                    radius = w * 0.52f
                ),
                radius = w * 0.52f,
                center = Offset(w * 0.5f, h * 0.88f)
            )

            // Crisp architectural cyber grid
            if (showGrid) {
                val step = 52.dp.toPx()
                var x = 0f
                while (x < w) {
                    drawLine(
                        color = NeonCyan.copy(alpha = 0.032f),
                        start = Offset(x, 0f),
                        end = Offset(x, h),
                        strokeWidth = 1f
                    )
                    x += step
                }
                var y = 0f
                while (y < h) {
                    drawLine(
                        color = NeonCyan.copy(alpha = 0.032f),
                        start = Offset(0f, y),
                        end = Offset(w, y),
                        strokeWidth = 1f
                    )
                    y += step
                }
            }
        }
        content()
    }
}

/**
 * Distinctive animated geometric CX monogram logo (strictly NOT a shield).
 * Combines interlocking faceted C and X geometry with rotating gold/cyan telemetry rings.
 */
@Composable
fun AnimatedCXLogo(
    size: Dp = 152.dp,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "cx_logo")
    val outerAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(16000, easing = LinearEasing)
        ),
        label = "outer_angle"
    )
    val innerAngle by infinite.animateFloat(
        initialValue = 360f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(11000, easing = LinearEasing)
        ),
        label = "inner_angle"
    )
    val glowPulse by infinite.animateFloat(
        initialValue = 0.72f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow_pulse"
    )

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val s = this.size.minDimension
            val center = Offset(this.size.width / 2f, this.size.height / 2f)

            // Back radial aura
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        NeonCyan.copy(alpha = 0.28f * glowPulse),
                        ElectricBlue.copy(alpha = 0.14f * glowPulse),
                        Color.Transparent
                    ),
                    center = center,
                    radius = s * 0.50f
                ),
                radius = s * 0.50f,
                center = center
            )

            // Outer rotating segmented cyan ring
            rotate(degrees = outerAngle, pivot = center) {
                val r = s * 0.45f
                val tl = Offset(center.x - r, center.y - r)
                val arcSize = Size(r * 2f, r * 2f)
                drawArc(
                    color = NeonCyan.copy(alpha = 0.65f),
                    startAngle = 0f,
                    sweepAngle = 72f,
                    useCenter = false,
                    topLeft = tl,
                    size = arcSize,
                    style = Stroke(width = s * 0.015f, cap = StrokeCap.Round)
                )
                drawArc(
                    color = ElectricBlueBright.copy(alpha = 0.55f),
                    startAngle = 120f,
                    sweepAngle = 95f,
                    useCenter = false,
                    topLeft = tl,
                    size = arcSize,
                    style = Stroke(width = s * 0.015f, cap = StrokeCap.Round)
                )
                drawArc(
                    color = MetallicGold.copy(alpha = 0.72f),
                    startAngle = 250f,
                    sweepAngle = 62f,
                    useCenter = false,
                    topLeft = tl,
                    size = arcSize,
                    style = Stroke(width = s * 0.018f, cap = StrokeCap.Round)
                )
            }

            // Inner counter-rotating gold accent arcs + nodes
            rotate(degrees = innerAngle, pivot = center) {
                val r = s * 0.39f
                val tl = Offset(center.x - r, center.y - r)
                val arcSize = Size(r * 2f, r * 2f)
                drawArc(
                    color = GoldBright.copy(alpha = 0.45f),
                    startAngle = 30f,
                    sweepAngle = 45f,
                    useCenter = false,
                    topLeft = tl,
                    size = arcSize,
                    style = Stroke(width = s * 0.01f, cap = StrokeCap.Round)
                )
                drawArc(
                    color = NeonCyan.copy(alpha = 0.45f),
                    startAngle = 210f,
                    sweepAngle = 55f,
                    useCenter = false,
                    topLeft = tl,
                    size = arcSize,
                    style = Stroke(width = s * 0.01f, cap = StrokeCap.Round)
                )
                drawCircle(
                    color = GoldBright,
                    radius = s * 0.018f,
                    center = Offset(center.x + r, center.y)
                )
                drawCircle(
                    color = NeonCyan,
                    radius = s * 0.016f,
                    center = Offset(center.x - r, center.y)
                )
            }

            // Dark obsidian inner emblem plate (circular, NOT a shield)
            drawCircle(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFF0B1733), Color(0xFF040812))
                ),
                radius = s * 0.34f,
                center = center
            )
            drawCircle(
                color = NeonCyan.copy(alpha = 0.32f),
                radius = s * 0.34f,
                center = center,
                style = Stroke(width = s * 0.01f)
            )

            // Geometric interlocking C (left)
            val cPath = Path().apply {
                moveTo(center.x - s * 0.02f, center.y - s * 0.16f)
                lineTo(center.x - s * 0.15f, center.y - s * 0.16f)
                lineTo(center.x - s * 0.23f, center.y - s * 0.07f)
                lineTo(center.x - s * 0.23f, center.y + s * 0.07f)
                lineTo(center.x - s * 0.15f, center.y + s * 0.16f)
                lineTo(center.x - s * 0.02f, center.y + s * 0.16f)
            }
            // Gold outer bevel stroke of C
            drawPath(
                path = cPath,
                brush = Brush.linearGradient(
                    colors = listOf(GoldBright, MetallicGold, GoldDeep)
                ),
                style = Stroke(
                    width = s * 0.088f,
                    cap = StrokeCap.Butt,
                    join = StrokeJoin.Miter
                )
            )
            // Electric blue/cyan inner facet of C
            drawPath(
                path = cPath,
                brush = Brush.linearGradient(
                    colors = listOf(NeonCyan, ElectricBlueBright)
                ),
                style = Stroke(
                    width = s * 0.048f,
                    cap = StrokeCap.Butt,
                    join = StrokeJoin.Miter
                )
            )

            // Geometric interlocking X (right, overlapping cleanly)
            val xStrokeOuter = Stroke(width = s * 0.084f, cap = StrokeCap.Butt, join = StrokeJoin.Miter)
            val xStrokeInner = Stroke(width = s * 0.044f, cap = StrokeCap.Butt, join = StrokeJoin.Miter)
            val xDiag1 = Path().apply {
                moveTo(center.x - s * 0.02f, center.y - s * 0.15f)
                lineTo(center.x + s * 0.22f, center.y + s * 0.15f)
            }
            val xDiag2 = Path().apply {
                moveTo(center.x + s * 0.22f, center.y - s * 0.15f)
                lineTo(center.x - s * 0.02f, center.y + s * 0.15f)
            }
            // Gold metallic bevel on X
            drawPath(
                xDiag1,
                brush = Brush.linearGradient(listOf(GoldBright, MetallicGold)),
                style = xStrokeOuter
            )
            drawPath(
                xDiag2,
                brush = Brush.linearGradient(listOf(MetallicGold, GoldBright)),
                style = xStrokeOuter
            )
            // Neon cyan core on X
            drawPath(
                xDiag1,
                brush = Brush.linearGradient(listOf(NeonCyan, ElectricBlue)),
                style = xStrokeInner
            )
            drawPath(
                xDiag2,
                brush = Brush.linearGradient(listOf(ElectricBlueBright, NeonCyan)),
                style = xStrokeInner
            )

            // Precision diamond glint at X intersection
            val cxCenter = Offset(center.x + s * 0.10f, center.y)
            drawCircle(
                color = IceWhite.copy(alpha = 0.85f * glowPulse),
                radius = s * 0.02f,
                center = cxCenter
            )
        }
    }
}

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    borderColor: Color = NeonCyan.copy(alpha = 0.24f),
    goldAccent: Boolean = false,
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && onClick != null) 0.975f else 1f,
        animationSpec = spring(dampingRatio = 0.65f, stiffness = 400f),
        label = "card_scale"
    )
    val strokeBrush = if (goldAccent) {
        Brush.linearGradient(
            listOf(GoldBright.copy(alpha = 0.65f), MetallicGold.copy(alpha = 0.25f), NeonCyan.copy(alpha = 0.28f))
        )
    } else {
        Brush.linearGradient(
            listOf(borderColor, Color.White.copy(alpha = 0.06f), ElectricBlueBright.copy(alpha = 0.18f))
        )
    }

    Surface(
        modifier = modifier
            .scale(scale)
            .clip(shape)
            .border(1.dp, strokeBrush, shape)
            .then(
                if (onClick != null) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = androidx.compose.material3.ripple(color = NeonCyan),
                        onClick = onClick
                    )
                } else Modifier
            ),
        shape = shape,
        color = GlassSurface,
        tonalElevation = 2.dp
    ) {
        Box(modifier = Modifier.padding(contentPadding)) {
            content()
        }
    }
}

@Composable
fun CyberPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    testTag: String? = null
) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier = modifier
            .height(54.dp)
            .clip(shape)
            .background(
                if (enabled) {
                    Brush.horizontalGradient(listOf(ElectricBlue, NeonCyan))
                } else {
                    Brush.horizontalGradient(listOf(Color(0xFF1F2A44), Color(0xFF1F2A44)))
                }
            )
            .border(
                1.dp,
                if (enabled) Color.White.copy(alpha = 0.35f) else Color.White.copy(alpha = 0.08f),
                shape
            )
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 24.dp)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (enabled) ObsidianVoid else SlateMuted,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.1.sp
                ),
                color = if (enabled) ObsidianVoid else SlateMuted
            )
        }
    }
}

@Composable
fun CyberGoldButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    testTag: String? = null
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MetallicGold.copy(alpha = 0.16f),
            contentColor = GoldBright
        ),
        border = BorderStroke(1.dp, MetallicGold.copy(alpha = 0.6f)),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
        modifier = modifier
            .height(50.dp)
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 0.9.sp)
        )
    }
}

@Composable
fun CyberPillBadge(
    text: String,
    color: Color = NeonCyan,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(color.copy(alpha = 0.14f))
            .border(1.dp, color.copy(alpha = 0.45f), CircleShape)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = color
        )
    }
}

@Composable
fun CyberTopBar(
    title: String,
    subtitle: String? = null,
    onBack: () -> Unit,
    trailing: @Composable (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier.testTag("top_bar_back_button")
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = IceWhite
            )
        }
        Spacer(modifier = Modifier.width(4.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = IceWhite,
                maxLines = 1
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = NeonCyan,
                    maxLines = 1
                )
            }
        }
        if (trailing != null) {
            trailing()
        }
    }
}
