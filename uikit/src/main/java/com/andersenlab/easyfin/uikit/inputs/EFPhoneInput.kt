package com.andersenlab.easyfin.uikit.inputs

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.insert
import androidx.compose.foundation.text.input.maxLength
import androidx.compose.foundation.text.input.then
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.text.isDigitsOnly
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.inputs.sharedelements.EFClearButton
import com.andersenlab.easyfin.uikit.inputs.sharedelements.EFBaseTextInput
import com.andersenlab.easyfin.uikit.theme.body1TextStyle

@Composable
fun EFPhoneInput(
    state: TextFieldState,
    label: String = "",
    placeholder: String = "",
    supportingText: String = "",
    isError: Boolean = false,
    isEnabled: Boolean = true,
    keyboardOptions: KeyboardOptions? = KeyboardOptions(keyboardType = KeyboardType.Number),
    modifier: Modifier = Modifier
) {
    EFBaseTextInput(
        state = state,
        label = label,
        placeholder = placeholder,
        supportingText = supportingText,
        isEnabled = isEnabled,
        isError = isError,
        leadingIconContent = {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // this (and other icons) should be replaced with a proper icon once the RML-59 will be merged
                Column(
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .border(
                            width = 1.dp,
                            color = accentGrayTetriary.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(2.dp)
                        )
                        .clip(RoundedCornerShape(2.dp))
                ) {
                    Icon(
                        painter = painterResource(R.drawable.rectangle_2),
                        contentDescription = null,
                        tint = neutralWhite,
                        modifier = Modifier
                            .rotate(180f)
                    )
                    Icon(
                        painter = painterResource(R.drawable.rectangle_2),
                        contentDescription = null,
                        tint = Color(0xFFEB2A50),
                    )
                }

                Text(
                    text = "+48",
                    style = body1TextStyle,
                    color = neutralBlack,
                    modifier = Modifier.padding(end = 8.dp),
                )
            }
        },
        trailingIconContent = { EFClearButton(state) },
        keyboardOptions = keyboardOptions,
        inputTransformation = InputTransformation.maxLength(9).then {
            if (!this.asCharSequence().isDigitsOnly()) {
                revertAllChanges()
            }
        },
        outputTransformation = {
            if (length > 3) insert(3, " ")
            if (length > 6) insert(7, " ")
        },
        modifier = modifier
            .width(TextFieldDefaults.MinWidth)
            .heightIn(min = 48.dp)
    )
}
