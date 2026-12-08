package com.andersenlab.easyfin.uikit.inputs

import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.inputs.sharedelements.EFBaseTextInput
import com.andersenlab.easyfin.uikit.inputs.sharedelements.EFClearButton

@Composable
fun EFStandardInput(
    state: TextFieldState,
    label: String = "",
    placeholder: String = "",
    supportingText: String = "",
    isError: Boolean = false,
    isEnabled: Boolean = true,
    trailingIconContent: @Composable () -> Unit = { EFClearButton(state) },
    keyboardOptions: KeyboardOptions? = null,
    onKeyboardAction: KeyboardActionHandler? = null,
    modifier: Modifier = Modifier
) {
    EFBaseTextInput(
        state = state,
        label = label,
        placeholder = placeholder,
        supportingText = supportingText,
        isEnabled = isEnabled,
        isError = isError,
        trailingIconContent = trailingIconContent,
        keyboardOptions = keyboardOptions,
        onKeyboardAction = onKeyboardAction,
        modifier = modifier
            .width(TextFieldDefaults.MinWidth)
            .heightIn(min = 48.dp)
    )
}
