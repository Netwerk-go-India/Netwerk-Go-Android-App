package com.example.feature.auth

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.hypot

/**
 * FIRST STEP — PART 1 (Step 1 of 8): Splash Screen
 * Assigned Developer: Developer 1 of 7
 * Fork Branch: feat/part1-step1-splash
 * Merge Target: upstream/part-1-auth (then main)
 *
 * Uses the exact user-uploaded assets stored in `res/drawable/`:
 * - `splash_logo_coloured.png`  (from Coloured_Logo_Non_BG_1f597d5a.jpeg)
 * - `splash_logo_white.png`     (from Colourless_White_Logo_Non_BG_89e92e3d.jpeg)
 * - `splash_gradient_bg.jpg`    (from Gradient_Baground_967ab7a3.jpeg)
 *
 * Transition Sequence (Instagram / Meta style):
 * 1. Pure white screen (`#FFFFFF`).
 * 2. Coloured GO logo fades and scales gently into the center at mid size.
 * 3. Colours radiate outward from the logo into the exact uploaded full-screen gradient
 *    via a smooth circular reveal while the coloured logo crossfades to the white GO logo.
 * 4. Bottom "from DEXAZ" lockup transitions smoothly to crisp white over the gradient.
 */
@Composable
fun SplashScreen(
    onNext: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var replayTrigger by remember { mutableIntStateOf(0) }
    var animationSettled by remember { mutableStateOf(false) }

    // Independent animation drivers for silky, overlapping motion
    val colouredLogoAlpha = remember { Animatable(0f) }
    val logoScale = remember { Animatable(0.84f) }
    val gradientReveal = remember { Animatable(0f) }
    val whiteLogoAlpha = remember { Animatable(0f) }
    val footerAlpha = remember { Animatable(0f) }
    val footerWhiteBlend = remember { Animatable(0f) }

    val smoothOut = remember { CubicBezierEasing(0.22f, 1f, 0.36f, 1f) }
    val expandEase = remember { CubicBezierEasing(0.65f, 0f, 0.2f, 1f) }

    LaunchedEffect(replayTrigger) {
        animationSettled = false
        colouredLogoAlpha.snapTo(0f)
        logoScale.snapTo(0.84f)
        gradientReveal.snapTo(0f)
        whiteLogoAlpha.snapTo(0f)
        footerAlpha.snapTo(0f)
        footerWhiteBlend.snapTo(0f)

        // Stage 1: Hold pure white briefly so the initial frame reads cleanly
        delay(220L)

        // Stage 2: Coloured GO logo + subtle "from DEXAZ" appear on pure white
        launch {
            colouredLogoAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 560, easing = smoothOut),
            )
        }
        launch {
            logoScale.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 620, easing = smoothOut),
            )
        }
        launch {
            delay(140L)
            footerAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 480, easing = FastOutSlowInEasing),
            )
        }

        // Hold coloured logo on white
        delay(1080L)

        // Stage 3: Logo colours radiate outward into the exact uploaded gradient background
        // while the coloured GO logo smoothly becomes the uploaded colourless white GO logo
        launch {
            gradientReveal.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 1050, easing = expandEase),
            )
        }
        launch {
            // Subtle energetic breath as the colours expand away from the logo
            logoScale.animateTo(
                targetValue = 1.07f,
                animationSpec = tween(durationMillis = 480, easing = FastOutSlowInEasing),
            )
            logoScale.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 580, easing = smoothOut),
            )
        }
        launch {
            delay(180L)
            whiteLogoAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 680, easing = FastOutSlowInEasing),
            )
        }
        launch {
            delay(280L)
            colouredLogoAlpha.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 560, easing = FastOutSlowInEasing),
            )
        }
        launch {
            delay(360L)
            footerWhiteBlend.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 520, easing = FastOutSlowInEasing),
            )
        }

        delay(1220L)
        animationSettled = true
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White),
    ) {
        val density = LocalDensity.current
        val widthPx = with(density) { maxWidth.toPx() }
        val heightPx = with(density) { maxHeight.toPx() }
        val maxRevealRadiusPx = remember(widthPx, heightPx) {
            hypot(widthPx / 2f, heightPx / 2f) * 1.12f
        }

        // Expanding exact uploaded gradient background radiating from screen center
        if (gradientReveal.value > 0f) {
            Image(
                painter = painterResource(id = R.drawable.splash_gradient_bg),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(
                        CenterCircleRevealShape(
                            radiusPx = maxRevealRadiusPx * gradientReveal.value,
                        ),
                    ),
            )
        }

        // Center mid-size GO logo stack (locked to identical bounds so morph stays steady)
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .width(184.dp)
                .height(72.dp)
                .graphicsLayer {
                    scaleX = logoScale.value
                    scaleY = logoScale.value
                },
            contentAlignment = Alignment.Center,
        ) {
            // Uploaded Coloured GO Logo (shown first on white)
            Image(
                painter = painterResource(id = R.drawable.splash_logo_coloured),
                contentDescription = "Netwerk Go logo",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { alpha = colouredLogoAlpha.value },
            )

            // Uploaded Colourless White GO Logo (revealed as colours move to background)
            Image(
                painter = painterResource(id = R.drawable.splash_logo_white),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { alpha = whiteLogoAlpha.value },
            )
        }

        // Subtle controls shown only after the animation settles so splash stays pure
        AnimatedVisibility(
            visible = animationSettled,
            enter = fadeIn(animationSpec = tween(350)),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .statusBarsPadding()
                .padding(top = 8.dp, end = 8.dp),
        ) {
            IconButton(
                onClick = { replayTrigger += 1 },
                modifier = Modifier.testTag("splash_replay_button"),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Refresh,
                    contentDescription = "Replay splash animation",
                    tint = Color.White.copy(alpha = 0.9f),
                )
            }
        }

        // Bottom Instagram / Meta-inspired "from DEXAZ" lockup + subtle Next pill after settle
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(bottom = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AnimatedVisibility(
                visible = animationSettled,
                enter = fadeIn(animationSpec = tween(420)),
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.16f),
                    modifier = Modifier
                        .padding(bottom = 22.dp)
                        .clip(RoundedCornerShape(50))
                        .border(
                            width = 1.dp,
                            color = Color.White.copy(alpha = 0.35f),
                            shape = RoundedCornerShape(50),
                        )
                        .clickable(onClick = onNext)
                        .testTag("step_1_next"),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 22.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = "Next",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White,
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Continue to Step 2",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
            }

            FromDexazFooter(
                alpha = footerAlpha.value,
                whiteBlend = footerWhiteBlend.value,
            )
        }
    }
}

/**
 * Circular clip shape centered on the screen that expands outward from the GO logo.
 */
private class CenterCircleRevealShape(
    private val radiusPx: Float,
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        val centerX = size.width / 2f
        val centerY = size.height / 2f
        val path = Path().apply {
            addOval(
                Rect(
                    left = centerX - radiusPx,
                    top = centerY - radiusPx,
                    right = centerX + radiusPx,
                    bottom = centerY + radiusPx,
                ),
            )
        }
        return Outline.Generic(path)
    }
}

/**
 * Instagram / Meta-inspired bottom attribution lockup reading "from DEXAZ".
 * On white it tints with the uploaded logo's exact warm-to-blue gradient; once the
 * uploaded gradient fills the screen it smoothly blends to crisp white.
 */
@Composable
private fun FromDexazFooter(
    alpha: Float,
    whiteBlend: Float,
) {
    // Gradient stops sampled directly from the user-uploaded GO logo & gradient background
    val logoGradientBrush = remember {
        Brush.horizontalGradient(
            colors = listOf(
                Color(0xFFFF7A00),
                Color(0xFFFF006B),
                Color(0xFF7B16FF),
                Color(0xFF00A8FF),
            ),
        )
    }
    val whiteBrush = remember {
        Brush.horizontalGradient(
            colors = listOf(Color.White, Color.White),
        )
    }

    val fromColor = Color(
        red = lerpFloat(0x64 / 255f, 1f, whiteBlend),
        green = lerpFloat(0x74 / 255f, 1f, whiteBlend),
        blue = lerpFloat(0x8B / 255f, 1f, whiteBlend),
        alpha = lerpFloat(0.95f, 0.82f, whiteBlend),
    )

    Column(
        modifier = Modifier.graphicsLayer { this.alpha = alpha },
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "from",
            fontSize = 13.sp,
            fontWeight = FontWeight.Normal,
            letterSpacing = 0.6.sp,
            color = fromColor,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(7.dp),
        ) {
            Box(modifier = Modifier.size(width = 24.dp, height = 14.dp)) {
                // Coloured infinity/Meta-style mark (fades out as background becomes gradient)
                InfinityMark(
                    brush = logoGradientBrush,
                    alpha = 1f - whiteBlend,
                    modifier = Modifier.fillMaxSize(),
                )
                // White mark (fades in smoothly over the gradient)
                InfinityMark(
                    brush = whiteBrush,
                    alpha = whiteBlend,
                    modifier = Modifier.fillMaxSize(),
                )
            }

            Box {
                Text(
                    text = "DEXAZ",
                    style = TextStyle(
                        brush = logoGradientBrush,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.6.sp,
                    ),
                    modifier = Modifier.graphicsLayer { this.alpha = 1f - whiteBlend },
                )
                Text(
                    text = "DEXAZ",
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.6.sp,
                    ),
                    modifier = Modifier.graphicsLayer { this.alpha = whiteBlend },
                )
            }
        }
    }
}

/**
 * Clean continuous infinity-loop ribbon mark inspired by the Meta attribution icon.
 */
@Composable
private fun InfinityMark(
    brush: Brush,
    alpha: Float,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.graphicsLayer { this.alpha = alpha }) {
        val w = size.width
        val h = size.height
        val cy = h / 2f
        val strokeWidth = h * 0.22f

        val path = Path().apply {
            moveTo(w * 0.5f, cy)
            cubicTo(
                w * 0.36f, h * 0.08f,
                w * 0.06f, h * 0.12f,
                w * 0.06f, cy,
            )
            cubicTo(
                w * 0.06f, h * 0.88f,
                w * 0.36f, h * 0.92f,
                w * 0.5f, cy,
            )
            cubicTo(
                w * 0.64f, h * 0.08f,
                w * 0.94f, h * 0.12f,
                w * 0.94f, cy,
            )
            cubicTo(
                w * 0.94f, h * 0.88f,
                w * 0.64f, h * 0.92f,
                w * 0.5f, cy,
            )
            close()
        }

        drawPath(
            path = path,
            brush = brush,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
        )
    }
}

private fun lerpFloat(start: Float, stop: Float, fraction: Float): Float =
    start + (stop - start) * fraction
