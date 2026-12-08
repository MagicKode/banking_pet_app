package com.andersenlab.easyfin.uikit.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack

private val LightColors = lightColorScheme(
    primary = accentGrayPrimary,
    onPrimary = neutralBlack,
    secondary = accentGraySecondary,
    surfaceVariant = accentGrayLight
)

private val DarkColors = darkColorScheme()

@Composable
fun EasyFinTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}
