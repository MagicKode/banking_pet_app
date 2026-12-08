package com.andersenlab.easyfin.authorization.presentation.compose.camera

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import android.annotation.SuppressLint
import android.graphics.Matrix
import android.graphics.RectF
import android.text.TextUtils
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.asComposePath
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.toAndroidRectF
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun SelfiePreviewOverlay() {
    BoxWithConstraints(
        contentAlignment = Alignment.Center
    ) {
        val faceMask = stringResource(R.string.camera_face_path)

        Canvas(modifier = Modifier.fillMaxSize()) {
            val faceMaskPath = faceMask.toPath(Size(size.width / 1.5f, size.width))
            val clippedPath = Path().apply {
                addPath(
                    path = faceMaskPath ?: Path(),
                    offset = Offset(
                        x = (size.width - size.width / 1.5f) / 2,
                        y = (size.height) / 5
                    ),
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

        Text(
            text = stringResource(R.string.camera_please_keep_your_face),
            style = s2SubtitleTextStyle,
            color = neutralWhite,
            modifier = Modifier
                .offset(x = 0.dp, y = (maxHeight.value / 4).dp)
        )
    }
}

private fun String?.toPath(size: Size?, pathDestination: Path? = null): Path? {
    this?.let {
        size?.let {
            if (!TextUtils.isEmpty(this)) {
                val pathDestinationResult = pathDestination ?: run { Path() }
                val scaleMatrix = Matrix()
                val rectF = RectF()
                val path = PathParser().parsePathString(this).toPath(pathDestinationResult)
                val rectPath = path.getBounds().toAndroidRectF()
                val scaleXFactor = size.width / rectPath.width().toFloat()
                val scaleYFactor = size.height / rectPath.height().toFloat()
                val androidPath = path.asAndroidPath()
                scaleMatrix.setScale(scaleXFactor, scaleYFactor, rectF.centerX(), rectF.centerY())
                androidPath.computeBounds(rectF, true)
                androidPath.transform(scaleMatrix)
                return androidPath.asComposePath()
            }
        }
    }
    return null
}
