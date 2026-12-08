package com.andersenlab.easyfin.uikit.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

data object Gradients {
    val Box0 = Brush.horizontalGradient(
        colors = listOf(Color(0xFFEA742F), Color(0xFFFFD159)),
    )
    val Box1 = Brush.horizontalGradient(
        colors = listOf(Color(0xFFFF7676), Color(0xFFCE4A99))
    )
    val Box2 = Brush.horizontalGradient(
        colors = listOf(Color(0xFF29323C), Color(0xFF485563))
    )
    val Box3 = Brush.horizontalGradient(
        colors = listOf(Color(0xFF000000), Color(0xFF434343))
    )
    val Box4 = Brush.horizontalGradient(
        colors = listOf(Color(0xFF6964DE), Color(0xFFFCA6E9))
    )
}
