package com.andersenlab.easyfin.uikit.inputs.otp

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemError
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.theme.helpTextStyle

/**
 * @param getOTPText
 * This function allows to get OTP string outside of composable into business logic.
 *
 * It executes everytime all the digits are filled / changed.
 *
 * Usage example:
 *
 *     { otp -> println(otp) }
 */
@Composable
fun EF_OTP_Group(
    size: Int,
    getOTPText: (otpText: String) -> Unit,
    isError: Boolean,
    supportingText: String = "",
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current
    val list = rememberSaveable { MutableList(size) { "" } }

    Box(
        contentAlignment = Center,
        modifier = modifier
    ) {
        Column {
            Row {
                repeat(size) { i ->

                    EF_OTP_Element(
                        borderColor = if (isError) systemError else accentGrayTetriary,
                        onValueChange = { digit ->
                            list[i] = digit

                            val allFilled = list.all { it.isNotEmpty() }
                            if (allFilled) {
                                getOTPText(list.joinToString(""))
                            }

                            when {
                                digit.isEmpty() -> {}
                                i < size - 1 && !allFilled -> focusManager.moveFocus(FocusDirection.Next)
                                i == size - 1 && allFilled -> focusManager.clearFocus()
                            }
                        },
                    )
                }
            }

            Text(
                // invisible character reserves height for appearing supporting text
                text = if (isError) supportingText else "ㅤ",
                style = helpTextStyle,
                color = systemError,
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }
    }
}
