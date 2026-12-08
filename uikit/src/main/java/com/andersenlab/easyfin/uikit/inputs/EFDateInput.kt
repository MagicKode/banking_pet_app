package com.andersenlab.easyfin.uikit.inputs

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.inputs.sharedelements.EFBaseTextInput

/**
 * @param onClickDatePickerButton
 * here provide Calendar picker
 */
@Composable
fun EFDateInput(
    state: TextFieldState,
    onClickDatePickerButton: () -> Unit,
    label: String = "",
    placeholder: String = "",
    supportingText: String = "",
    isError: Boolean = false,
    isEnabled: Boolean = true,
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
        trailingIconContent = {
            IconButton(
                onClick = onClickDatePickerButton,
                modifier = Modifier
                    .requiredSize(48.dp)
                    .offset(8.dp, 0.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.calendar),
                    contentDescription = stringResource(R.string.select_date),
                    tint = accentGraySecondary
                )
            }
                              },
        keyboardOptions = keyboardOptions,
        onKeyboardAction = onKeyboardAction,
        isReadOnly = true,
        modifier = modifier
            .width(TextFieldDefaults.MinWidth)
            .heightIn(min = 48.dp)
    )
}
