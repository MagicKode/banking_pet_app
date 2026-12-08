package com.andersenlab.easyfin.uikit.theme

import androidx.compose.ui.graphics.Color

data object EasyFinColors {
    // Neutral
    val neutralBlack = Color(0xFF1A120B)
    val neutralWhite = Color(0xFFFFFFFF)
    val neutralWhiteAlfa30 = Color(0x4DFFFFFF)
    val neutralBlackAlpha40 = Color(0x66000000)
    val transparent = Color(0x00FFFFFF)

    // Accent Yellow
    val accentYellowPrimary = Color(0xFFFFBC1F)
    val accentYellowSecondary = Color(0xFFFFE588)
    val accentYellowTetriary = Color(0xFFF09029)
    val accentYellowDark = Color(0xFF7B330C)
    val accentYellowExtraDark = Color(0xFF461902)

    // Gray
    val accentGrayPrimary = Color(0xFF545454)
    val accentGraySecondary = Color(0xFF999999)
    val accentGrayTetriary = Color(0xFFDDDDDD)
    val accentGrayLight = Color(0xFFE9E9E9)
    val accentGrayExtraLight = Color(0xFFF0F0F0)
    val accentGrayExtraLight2 = Color(0xFFF9F9F9)

    // System
    val systemError = Color(0xFFFF3B30)
    val systemSuccess = Color(0xFF4CAF50)
    val systemWarning = Color(0xFFFFBB33)
    val systemWarning2 = Color(0xFFEA7900)
    val systemLink = Color(0xFF007AFF)

    // Extra colors
    val mainPageBackground = Color(0xFFF7F7F7)
    val accountBackground = Color(0xFFF8F8F8)
    val informationGray = Color(0xFF4A4A4A)
    val snackbarColor = Color(0xFF322F35)

    // Tabs
    val graySelectedTab = Color(0xFF212529)
    val grayUnselectedTab = Color(0xFF616161)
    val grayIconForward = Color(0xFF49454F)

    // Transaction icon colors
    val greenTransactionIcon = Color(0xFFAEE0B8)
    val greyTransactionIcon = Color(0xFFB6C0C2)
    val yellowTransactionIcon = Color(0xFFF4E792)
    val blueTransactionIcon = Color(0xFF9CD6E1)
    val pinkTransactionIcon = Color(0xFFF89E9E)
}
