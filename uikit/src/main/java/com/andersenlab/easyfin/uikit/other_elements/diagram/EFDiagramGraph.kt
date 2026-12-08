package com.andersenlab.easyfin.uikit.other_elements.diagram

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayExtraLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.core.DateFormat
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.theme.overlineTextStyle
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

@Composable
fun EFDiagramGraph(
    graphs: List<EFGraph>,
    yMarks: Int = 4,
    graphHeight: Dp = 100.dp,
    verticalPadding: Dp = 8.dp,
    stepDistance: Float = 125f,
    smoothFactor: Float = 0.16f,
    showCircles: Boolean = true,
    showGradient: Boolean = false,
) {
    val combinedList = graphs.flatMap { it.graph }

    if (combinedList.isEmpty()) {
        Text(
            text = stringResource(R.string.analytics_no_analytics_yet),
            style = s2SubtitleTextStyle,
            color = accentGraySecondary,
        )
    } else {
        val zeroIndexedYMarks = yMarks - 1

        val minAmount = combinedList.minOf { it.amount }
        val maxAmount = combinedList.maxOf { it.amount }
        val maxDate = combinedList.maxOf { it.date }
        val minDate = combinedList.minOf { it.date }
        val xMarks = (maxDate - minDate).roundToDay + 1
        val graphWidth = stepDistance.toDp * (xMarks + 1)

        Column {
            Row {
                YLabels(
                    minAmount = minAmount,
                    maxAmount = maxAmount,
                    zeroIndexedYMarks = zeroIndexedYMarks,
                    verticalPadding = verticalPadding,
                    graphHeight = graphHeight
                )

                Box(
                    modifier = Modifier
                        .height(verticalPadding * 2 + graphHeight)
                        .padding(vertical = verticalPadding)
                ) {
                    repeat(yMarks) {
                        HorizontalDivider(
                            color = accentGrayExtraLight,
                            modifier = Modifier.offset(0.dp, (graphHeight * it / zeroIndexedYMarks))
                        )
                    }

                    val scrollState = rememberScrollState(Int.MAX_VALUE)
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .horizontalScroll(scrollState)
                    ) {
                        XLabels(
                            xMarks = xMarks,
                            stepDistance = stepDistance,
                            graphHeight = graphHeight,
                            minDate = minDate
                        )

                        // this additional wrapper box fixes gradients not showing when the direct parent is scrollable.
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .width(graphWidth)
                        ) {
                            repeat(graphs.size) {
                                val reversedIndex = graphs.lastIndex - it
                                if (graphs[reversedIndex].graph.isNotEmpty()) {
                                    GraphLine(
                                        pointsList = graphs[reversedIndex].graph,
                                        sourceMin = minAmount,
                                        sourceMax = maxAmount,
                                        color = graphs[reversedIndex].color,
                                        graphWidth = graphWidth.toPx,
                                        targetMax = graphHeight.toPx,
                                        stepDistance = stepDistance,
                                        smoothFactor = smoothFactor,
                                        showCircles = showCircles,
                                        showGradient = showGradient,
                                        maxDate = maxDate,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .padding(top = 32.dp)
                    .fillMaxWidth()
            ) {
                repeat(graphs.size) {
                    GraphLegendItem(graphs[it].color, graphs[it].name)
                }
            }
        }
    }
}

@SuppressLint("DefaultLocale")
@Composable
fun YLabels(
    minAmount: Int,
    maxAmount: Int,
    zeroIndexedYMarks: Int,
    verticalPadding: Dp,
    graphHeight: Dp
) {
    Box {
        repeat(zeroIndexedYMarks + 1) {
            val amount = minAmount + (maxAmount - minAmount) / zeroIndexedYMarks * (zeroIndexedYMarks - it)
            val text = if (maxAmount < 1000) {
                amount.toString()
            } else {
                String.format("%.1f", amount.toFloat() / 1000) + "k"
            }
            Text(
                text = text,
                style = overlineTextStyle,
                color = accentGraySecondary,
                modifier = Modifier
                    .offset(0.dp, verticalPadding - 5.dp + (graphHeight * it / zeroIndexedYMarks))
                    .padding(end = 8.dp)
            )
        }
    }
}

@Composable
fun XLabels(xMarks: Int, stepDistance: Float, graphHeight: Dp, minDate: Long) {

    val shortDateFormatter = remember { DateFormat().shortDateFormat }

    repeat(xMarks) { iteration ->
        Column(
            modifier = Modifier.offset(stepDistance.toDp * (iteration + 1), graphHeight - 3.dp)
        ) {
            Box(
                modifier = Modifier
                    .height(6.dp)
                    .width(1.dp)
                    .background(accentGrayExtraLight)
            )

            Text(
                text = shortDateFormatter.format(minDate + (MILLISECONDS_IN_DAY * iteration)),
                style = overlineTextStyle,
                color = accentGraySecondary,
                modifier = Modifier.offset((-12).dp, 9.dp)
            )
        }
    }
}
