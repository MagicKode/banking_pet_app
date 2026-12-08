package com.andersenlab.easyfin.uikit.other_elements.diagram

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

const val MILLISECONDS_IN_DAY = 1000L * 60 * 60 * 24

val Long.roundToDay
    get() = ((this + MILLISECONDS_IN_DAY / 2) / MILLISECONDS_IN_DAY.toDouble()).toInt()

val Dp.toPx
    @Composable
    get() = (this.value * LocalDensity.current.density)

val Float.toDp
    @Composable
    get() = (this / LocalDensity.current.density).dp

fun Int.scaleToRange(sourceMin: Int, sourceMax: Int, targetMin: Float, targetMax: Float): Float {
    return targetMin + (this - sourceMin) * (targetMax - targetMin) / (sourceMax - sourceMin)
}

data class EFGraphEntry(val amount: Int, val date: Long)
data class EFGraph(val graph: List<EFGraphEntry>, val name: String, val color: Color)

internal data class Point(val x: Float, val y: Float) {
    fun isPeakingFrom(prev: Point, next: Point) =
        (prev.y > this.y && next.y > this.y) || (prev.y < this.y && next.y < this.y)
}

internal infix fun Point.minus(other: Point) = Point(this.x - other.x, this.y - other.y)
internal infix fun Point.plus(other: Point) = Point(this.x + other.x, this.y + other.y)
internal infix fun Point.scaledBy(factor: Float) = Point(this.x * factor, this.y * factor)
