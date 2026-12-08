package com.andersenlab.easyfin.uikit.inputs

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.inputs.sharedelements.EFClearButton
import com.andersenlab.easyfin.uikit.inputs.sharedelements.EFBaseTextInput

@Composable
fun EFSearchInput(
    state: TextFieldState,
    placeholder: String = stringResource(R.string.search),
    supportingText: String = "",
    isError: Boolean = false,
    isEnabled: Boolean = true,
    keyboardOptions: KeyboardOptions? = null,
    modifier: Modifier = Modifier
) {
    EFBaseTextInput(
        state = state,
        placeholder = placeholder,
        supportingText = supportingText,
        isEnabled = isEnabled,
        isError = isError,
        leadingIconContent = {
            Icon(
                painter = painterResource(R.drawable.search),
                contentDescription = null,
                tint = accentGraySecondary,
                modifier = Modifier.padding(end = 8.dp)
            )
        },
        trailingIconContent = { EFClearButton(state) },
        keyboardOptions = keyboardOptions,
        modifier = modifier
            .width(TextFieldDefaults.MinWidth)
            .heightIn(min = 48.dp)
    )
}
