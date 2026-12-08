package com.andersenlab.easyfin.authorization.presentation.compose.camera

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import android.annotation.SuppressLint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun IdPreviewOverlay(
    underlyingIconId: Int,
    underlyingTextId: Int,
) {
    BoxWithConstraints(
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cardWidth = size.width - 24.dp.toPx()
            val cardCornerRadius = 16.dp.toPx()

            val clippedPath = Path().apply {
                val rectSize = Size(cardWidth, cardWidth / 1.5f)
                val rect = Rect(
                    offset = Offset(
                        x = (size.width - rectSize.width) / 2,
                        y = (size.height - rectSize.height) / 2
                    ),
                    size = rectSize
                )

                addRoundRect(
                    roundRect = RoundRect(rect, CornerRadius(cardCornerRadius, cardCornerRadius))
                )
            }

            clipPath(clippedPath, clipOp = ClipOp.Difference) {
                drawRect(
                    color = neutralBlack.copy(alpha = 0.5f),
                )
            }

            drawPath(
                path = clippedPath,
                color = neutralWhite,
                style = Stroke(width = 8f)
            )
        }

        Row(
            modifier = Modifier
                .offset(x = 0.dp, y = (maxWidth.value / 3).dp + 36.dp)
        ) {
            Icon(
                painter = painterResource(underlyingIconId),
                contentDescription = null,
                tint = neutralWhite,
                modifier = Modifier.padding(end = 8.dp)
            )

            Text(
                text = stringResource(underlyingTextId),
                style = s2SubtitleTextStyle,
                color = neutralWhite
            )
        }
    }
}
