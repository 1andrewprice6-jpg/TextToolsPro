package com.aiwriter.free.ui.animations

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.runtime.*

val toolEnterTransition: EnterTransition = fadeIn(tween(300)) + slideInHorizontally(tween(300)) { it / 4 }
val toolExitTransition: ExitTransition = fadeOut(tween(200)) + slideOutHorizontally(tween(200)) { -it / 4 }

@Composable
fun ProcessingSpinnerAngle(): Float {
    val t = rememberInfiniteTransition(label = "spin")
    return t.animateFloat(0f, 360f, infiniteRepeatable(tween(800, easing = LinearEasing)), "spinner").value
}

@Composable
fun ToolbarReveal(visible: Boolean, modifier: androidx.compose.ui.Modifier = androidx.compose.ui.Modifier, content: @Composable AnimatedVisibilityScope.() -> Unit) {
    AnimatedVisibility(
        visible = visible,
        enter = expandHorizontally(spring(Spring.DampingRatioMediumBouncy)) + fadeIn(tween(250)),
        exit = shrinkHorizontally(tween(200)) + fadeOut(tween(200)),
        modifier = modifier, content = content
    )
}

@Composable
fun CopySuccessAnimation(visible: Boolean, modifier: androidx.compose.ui.Modifier = androidx.compose.ui.Modifier, content: @Composable AnimatedVisibilityScope.() -> Unit) {
    AnimatedVisibility(
        visible = visible,
        enter = scaleIn(spring(Spring.DampingRatioLowBouncy)) + fadeIn(tween(200)),
        exit = scaleOut(tween(300)) + fadeOut(tween(300)),
        modifier = modifier, content = content
    )
}
