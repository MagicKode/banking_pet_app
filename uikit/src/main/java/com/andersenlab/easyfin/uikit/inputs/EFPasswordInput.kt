package com.andersenlab.easyfin.uikit.inputs

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemError
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicSecureTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.helpTextStyle
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

@Composable
fun EFPasswordInput(
    state: TextFieldState,
    label: String = "",
    placeholder: String = "",
    supportingText: String = "",
    isEnabled: Boolean = true,
    isError: Boolean = false,
    inputTransformation: InputTransformation? = null,
    keyboardOptions: KeyboardOptions? = null,
    onKeyboardAction: KeyboardActionHandler? = null,
    onTextLayout: (Density.(() -> TextLayoutResult?) -> Unit)? = null,
    interactionSource: MutableInteractionSource? = null,
    modifier: Modifier = Modifier
) {
    var isPassVisible by rememberSaveable { mutableStateOf(false) }

    Column {
        BasicSecureTextField(
            state = state,
            enabled = isEnabled,
            textStyle = body1TextStyle,
            inputTransformation = inputTransformation,
            keyboardOptions = keyboardOptions ?: KeyboardOptions(),
            onKeyboardAction = onKeyboardAction,
            onTextLayout = onTextLayout,
            interactionSource = interactionSource,
            decorator = { innerTextField ->
                Box {
                    Column(
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = label,
                            style = s2SubtitleTextStyle,
                            color = if (isError) systemError else accentGrayPrimary,
                        )

                        Spacer(
                            modifier = Modifier
                                .padding(vertical = 7.dp)
                                .height(with(LocalDensity.current) { 16.sp.toDp() })
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(if (isError) systemError else accentGrayTetriary)
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .offset(0.dp, 6.dp)
                    ) {
                        Box(
                            modifier = Modifier.weight(1f)
                        ) {
                            if (state.text.isEmpty()) {
                                Text(
                                    text = placeholder,
                                    style = body1TextStyle,
                                    color = accentGraySecondary
                                )
                            }

                            innerTextField()
                        }

                        val icon = if (isPassVisible) R.drawable.visibility else R.drawable.visibility_off
                        val description = if (isPassVisible) {
                            stringResource(R.string.hide_password)
                        } else {
                            stringResource(R.string.show_password)
                        }

                        IconButton(
                            onClick = { isPassVisible = !isPassVisible },
                            modifier = Modifier
                                .requiredSize(48.dp)
                                .offset(8.dp, 0.dp)
                                .padding(bottom = if (isPassVisible) 2.dp else 0.dp)
                        ) {
                            Icon(
                                painter = painterResource(icon),
                                contentDescription = description,
                                tint = accentGraySecondary
                            )
                        }
                    }
                }
            },
            textObfuscationMode = if (isPassVisible) TextObfuscationMode.Visible else TextObfuscationMode.Hidden,
            modifier = modifier
                .width(TextFieldDefaults.MinWidth)
                .heightIn(min = 48.dp)
        )

        Text(
            // invisible character reserves height for appearing supporting text
            text = if (isError) supportingText else "ㅤ",
            style = helpTextStyle,
            color = systemError,
            modifier = Modifier.width(TextFieldDefaults.MinWidth)
        )
    }
}
