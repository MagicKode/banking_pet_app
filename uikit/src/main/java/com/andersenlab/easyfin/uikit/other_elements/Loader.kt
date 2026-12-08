package com.andersenlab.easyfin.uikit.other_elements

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.core.ComposableInDevelopment
import com.andersenlab.easyfin.uikit.theme.EasyFinColors

@ComposableInDevelopment // for now use standard CircularProgressIndicator()
@Composable
fun CircularLoader(
    size: Dp = 40.dp,
    strokeWidth: Dp = 4.dp
) {
    val color = EasyFinColors.accentYellowPrimary
    val backgroundColor = EasyFinColors.accentGrayTetriary

    val infiniteTransition = rememberInfiniteTransition()

    val animatedSweepAngle = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "SweepAngleAnimation"
    )
    val gap: Dp = 2.dp

    Canvas(
        modifier = Modifier.size(size)
    ) {
        val gapPx = gap.toPx()
        val strokePx = strokeWidth.toPx()
        val adjustedSize = size.toPx() - 2 * gapPx

        drawCircle(
            color = backgroundColor,
            radius = (size.toPx() / 2) - (strokePx / 2),
            style = Stroke(width = strokePx)
        )

        drawArc(
            color = color,
            startAngle = -90f,
            sweepAngle = animatedSweepAngle.value,
            useCenter = false,
            style = Stroke(
                width = strokePx,
                cap = StrokeCap.Round
            ),
            size = Size(
                width = adjustedSize,
                height = adjustedSize
            ),
            topLeft = Offset(
                x = gapPx,
                y = gapPx
            )
        )
    }
}

@OptIn(ComposableInDevelopment::class)
@Preview(showBackground = true, backgroundColor = 0xFFF6F6F6, widthDp = 400, heightDp = 100)
@Composable
fun CircularLoaderPreview() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        repeat(6) {
            CircularLoader(size = 40.dp)
        }
    }
}
