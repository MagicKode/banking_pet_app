package com.andersenlab.easyfin.uikit.inputs.menus.dropdown

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.inputs.menus.shared.EFDropdownInteractionSource
import com.andersenlab.easyfin.uikit.inputs.sharedelements.EFBaseTextInput

/**
 * Variation of [EFDropdownMenu] to use with custom external list implementation (e.g. Bottom Sheet)
 *
 * Usage example:
 *
 *     val state = rememberTextFieldState()
 *     var isDropdownOpen by remember { mutableStateOf(false) }
 *     fun onClickDropdownButton() { isDropdownOpen = !isDropdownOpen }
 *
 *     if (isDropdownOpen) show your custom dropdown list
 */

@Composable
fun EFDropdownMenuExternal(
    state: TextFieldState,
    isDropdownOpen: Boolean,
    onClickDropdownButton: () -> Unit,
    label: String = "",
    placeholder: String = "",
    supportingText: String = "",
    isError: Boolean = false,
    isEnabled: Boolean = true,
    keyboardOptions: KeyboardOptions? = null,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { EFDropdownInteractionSource(onClickDropdownButton) }

    EFBaseTextInput(
        state = state,
        label = label,
        placeholder = placeholder,
        supportingText = supportingText,
        isEnabled = isEnabled,
        isError = isError,
        isReadOnly = true,
        trailingIconContent = {
            IconButton(
                onClick = onClickDropdownButton,
                modifier = Modifier
                    .requiredSize(48.dp)
                    .offset(8.dp, 0.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.arrow_drop_down),
                    contentDescription = if (isDropdownOpen) {
                        stringResource(R.string.close_menu)
                    } else {
                        stringResource(R.string.open_menu)
                    },
                    tint = accentGraySecondary,
                    modifier = Modifier.rotate(if (isDropdownOpen) 180f else 0f)
                )
            }
        },
        keyboardOptions = keyboardOptions,
        interactionSource = interactionSource,
        modifier = modifier
            .width(TextFieldDefaults.MinWidth)
            .heightIn(min = 48.dp)
    )
}
