package com.andersenlab.easyfin.uikit.other_elements

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import android.annotation.SuppressLint
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.theme.EasyFinColors
import com.andersenlab.easyfin.uikit.theme.helpTextStyle
import com.andersenlab.easyfin.uikit.theme.tagMediumTextStyle

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun EFSegmentToggle(
    segments: List<String>,
    onSelect: (Int) -> Unit,
    initSelectedIndex: Int = 0,
    modifier: Modifier = Modifier
) {
    var selectedSegmentIndex by remember { mutableIntStateOf(initSelectedIndex) }

    BoxWithConstraints(
        modifier = modifier
            .height(30.dp)
            .background(accentGrayLight, CircleShape)
    ) {
        var xOffset = animateDpAsState(
            targetValue = (maxWidth / segments.size) * selectedSegmentIndex,
            label = "X offset"
        )

        Box(
            modifier = Modifier
                .offset(xOffset.value, 0.dp)
                .fillMaxHeight()
                .width(maxWidth / segments.size)
                .padding(2.dp)
                .background(neutralWhite, CircleShape)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxHeight()
        ) {
            repeat(segments.size) { segmentIndex ->
                val isSelected = segmentIndex == selectedSegmentIndex

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(1f)
                        .clip(CircleShape)
                        .clickable {
                            onSelect(segmentIndex)
                            selectedSegmentIndex = segmentIndex
                        }
                ) {
                    Text(
                        text = segments[segmentIndex],
                        color = if (isSelected) EasyFinColors.neutralBlack else EasyFinColors.accentGrayPrimary,
                        style = if (isSelected) tagMediumTextStyle else helpTextStyle
                    )
                }
            }
        }
    }
}

@Preview(widthDp = 400, showBackground = true)
@Composable
private fun SegmentedTogglePreview() {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(12.dp)
    ) {
        EFSegmentToggle(
            segments = listOf("First", "Second", "Third"),
            onSelect = { }
        )

        EFSegmentToggle(
            segments = listOf("First", "Second"),
            onSelect = { },
            initSelectedIndex = 1
        )

        EFSegmentToggle(
            segments = listOf("First", "Second", "Third", "Fourth"),
            onSelect = { },
            initSelectedIndex = 1
        )
    }
}
