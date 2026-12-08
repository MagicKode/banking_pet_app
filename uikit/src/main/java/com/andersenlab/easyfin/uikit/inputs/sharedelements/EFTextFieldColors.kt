package com.andersenlab.easyfin.uikit.inputs.sharedelements

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemError
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val efTextFieldColors: TextFieldColors
@Composable
get() = TextFieldDefaults.colors(
    focusedTextColor = neutralBlack,
    unfocusedTextColor = neutralBlack,
    disabledTextColor = accentGrayTetriary,
    errorTextColor = neutralBlack,
    focusedContainerColor = Color.Transparent,
    unfocusedContainerColor = Color.Transparent,
    disabledContainerColor = Color.Transparent,
    errorContainerColor = Color.Transparent,
    cursorColor = neutralBlack,
    errorCursorColor = neutralBlack,
//    selectionColors = , // Currently we have no design guide for it, but here it is if needed.
    focusedIndicatorColor = accentGrayTetriary,
    unfocusedIndicatorColor = accentGrayTetriary,
    disabledIndicatorColor = accentGrayTetriary,
    errorIndicatorColor = systemError,
    focusedLeadingIconColor = accentGraySecondary,
    unfocusedLeadingIconColor = accentGraySecondary,
    disabledLeadingIconColor = accentGrayTetriary,
    errorLeadingIconColor = accentGraySecondary,
    focusedTrailingIconColor = accentGraySecondary,
    unfocusedTrailingIconColor = accentGraySecondary,
    disabledTrailingIconColor = accentGrayTetriary,
    errorTrailingIconColor = accentGraySecondary,
    focusedLabelColor = accentGrayPrimary,
    unfocusedLabelColor = accentGrayPrimary,
    disabledLabelColor = accentGrayTetriary,
    errorLabelColor = systemError,
    focusedPlaceholderColor = accentGraySecondary,
    unfocusedPlaceholderColor = accentGraySecondary,
    disabledPlaceholderColor = accentGrayTetriary,
    errorPlaceholderColor = accentGraySecondary,
    focusedSupportingTextColor = accentGrayPrimary,
    unfocusedSupportingTextColor = accentGrayPrimary,
    disabledSupportingTextColor = Color.Transparent,
    errorSupportingTextColor = systemError,
    focusedPrefixColor = neutralBlack,
    unfocusedPrefixColor = neutralBlack,
    disabledPrefixColor = accentGrayTetriary,
    errorPrefixColor = neutralBlack,
    focusedSuffixColor = neutralBlack,
    unfocusedSuffixColor = neutralBlack,
    disabledSuffixColor = accentGrayTetriary,
    errorSuffixColor = neutralBlack,
)
