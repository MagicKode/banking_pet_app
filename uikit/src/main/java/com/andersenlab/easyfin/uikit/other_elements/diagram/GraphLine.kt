package com.andersenlab.easyfin.uikit.other_elements.diagram

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.copy
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
internal fun GraphLine(
    pointsList: List<EFGraphEntry>,
    sourceMin: Int,
    sourceMax: Int,
    color: Color,
    graphWidth: Float,
    maxDate: Long,
    targetMax: Float = 100.dp.toPx,
    stepDistance: Float = 100f,
    smoothFactor: Float = 0.16f,
    showCircles: Boolean = true,
    showGradient: Boolean = false,
) {

    val initAmount = targetMax - pointsList[0].amount.scaleToRange(sourceMin, sourceMax, 0f, targetMax)

    // first bezier control point
    var points = listOf(
        Point(graphWidth - stepDistance, initAmount)
    )
    // actual data
    points += pointsList.map {
        Point(
            x = graphWidth - ((maxDate - it.date).roundToDay + 1) * stepDistance,
            y = targetMax - it.amount.scaleToRange(sourceMin, sourceMax, 0f, targetMax)
        )
    }
    // last bezier control point
    points += Point(points[points.lastIndex].x, points[points.lastIndex].y)

    Canvas(modifier = Modifier.fillMaxSize()) {

        val linePath = Path()

        linePath.moveTo(points[1].x, points[1].y)

        for (i in 1 until points.lastIndex - 1) {
            val prevPoint = points[i - 1]
            val currentPoint = points[i]
            val nextPoint = points[i + 1]
            val secondNextPoint = points[i + 2]

            val controlPoint1 = if (currentPoint.isPeakingFrom(prevPoint, nextPoint)) {
                currentPoint.copy(x = currentPoint.x - stepDistance * smoothFactor * 2)
            } else {
                (nextPoint minus prevPoint) scaledBy smoothFactor plus currentPoint
            }

            val controlPoint2 = if (nextPoint.isPeakingFrom(currentPoint, secondNextPoint)) {
                nextPoint.copy(x = nextPoint.x + stepDistance * smoothFactor * 2)
            } else {
                (currentPoint minus secondNextPoint) scaledBy smoothFactor plus nextPoint
            }

            linePath.cubicTo(
                controlPoint1.x,
                controlPoint1.y,
                controlPoint2.x,
                controlPoint2.y,
                nextPoint.x,
                nextPoint.y
            )
        }

        if (showGradient) {
            drawGradientPath(
                linePath = linePath,
                color = color,
                lastPointX = points[points.lastIndex].x,
                firstPointX = points[1].x,
                y = targetMax
            )
        }

        drawPath(
            path = linePath,
            color = color,
            style = Stroke(width = 4f)
        )

        if (showCircles) drawCircles(points, color)
    }
}

private fun DrawScope.drawGradientPath(linePath: Path, color: Color, lastPointX: Float, firstPointX: Float, y: Float) {
    val gradientFillPath = linePath.copy().apply {
        lineTo(lastPointX, y)
        lineTo(firstPointX, y)
        close()
    }
    val gradientBrush = Brush.verticalGradient(
        colors = listOf(color, neutralWhite),
    )
    drawPath(
        path = gradientFillPath,
        brush = gradientBrush,
    )
}

private fun DrawScope.drawCircles(points: List<Point>, color: Color) {
    for (i in 1 until points.lastIndex) {
        drawCircle(
            color = Color.White,
            radius = 8f,
            center = Offset(points[i].x, points[i].y),
            style = Fill,
        )

        drawCircle(
            color = color,
            radius = 8f,
            center = Offset(points[i].x, points[i].y),
            style = Stroke(width = 4f),
        )
    }
}
