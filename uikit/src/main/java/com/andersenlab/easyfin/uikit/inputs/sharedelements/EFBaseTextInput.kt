package com.andersenlab.easyfin.uikit.inputs.sharedelements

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
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.helpTextStyle
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

/**
 * This composable is intended to replace standard TextField composable because:
 *
 * - it fixes a known bug of temporarily changing height during label animation on focus
 *
 * - it allows to implement our project UI requirements like static focus indicator thickness,
 * placeholder showing not only when focused, lack of start padding, etc..
 */
@Composable
fun EFBaseTextInput(
    state: TextFieldState,
    label: String = "",
    placeholder: String = "",
    supportingText: String = "",
    isEnabled: Boolean = true,
    isError: Boolean = false,
    isReadOnly: Boolean = false,
    leadingIconContent: @Composable (() -> Unit)? = null,
    trailingIconContent: @Composable (() -> Unit)? = null,
    inputTransformation: InputTransformation? = null,
    outputTransformation: OutputTransformation? = null,
    keyboardOptions: KeyboardOptions? = null,
    onKeyboardAction: KeyboardActionHandler? = null,
    onTextLayout: (Density.(() -> TextLayoutResult?) -> Unit)? = null,
    interactionSource: MutableInteractionSource? = null,
    lineLimits: TextFieldLineLimits = TextFieldLineLimits.SingleLine,
    modifier: Modifier = Modifier
) {
    Column {
        BasicTextField(
            state = state,
            enabled = isEnabled,
            readOnly = isReadOnly,
            textStyle = body1TextStyle,
            inputTransformation = inputTransformation,
            outputTransformation = outputTransformation,
            keyboardOptions = keyboardOptions ?: KeyboardOptions(),
            onKeyboardAction = onKeyboardAction,
            lineLimits = lineLimits,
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
                        leadingIconContent?.invoke()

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

                        trailingIconContent?.invoke()
                    }
                }
            },
            modifier = modifier
        )
        Text(
            // invisible character reserves height for appearing supporting text
            text = if (isError) supportingText else "ㅤ",
            style = helpTextStyle.copy(textAlign = TextAlign.Justify),
            color = systemError,
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 4.dp,
                    vertical = 8.dp
                )
                .defaultMinSize(minWidth = TextFieldDefaults.MinWidth)
        )
    }
}
