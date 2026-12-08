package com.andersenlab.easyfin.authorization.presentation.firstlogin.screens

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.buttons.EFSecondaryButton
import com.andersenlab.easyfin.uikit.inputs.EFStandardInput
import com.andersenlab.easyfin.uikit.other_elements.EFDialog
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle
import com.andersenlab.easyfin.authorization.R

@Composable
fun FirstEntranceScreen(
    onClickBack: () -> Unit,
    onClickConfirm: () -> Unit,
    onClickUpdateEmail: () -> Unit,
) {
    var isEmailUnconfirmed by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(bottom = 16.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { focusManager.clearFocus() }
    ) {
        EFBackButton(
            onClick = onClickBack,
            modifier = Modifier.offset(x = (-16).dp)
        )

        Text(
            text = stringResource(R.string.signup_first_entrance),
            style = h3HeadlineMediumTextStyle,
            color = neutralBlack,
            modifier = Modifier.padding(top = 24.dp)
        )

        Text(
            text = stringResource(R.string.signup_please_enter_your_pesel_number),
            style = body1TextStyle,
            color = neutralBlack,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 32.dp)
        )

        val peselState = rememberTextFieldState()
        EFStandardInput(
            state = peselState,
            label = stringResource(R.string.signup_pesel_number),
            placeholder = stringResource(R.string.signup_enter_pesel_number),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
            ),
            onKeyboardAction = KeyboardActionHandler { onClickConfirm() },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.weight(1f)
        )

        EFSecondaryButton(
            buttonText = "[TEMP] Simulate unconfirmed email",
            isEnabled = true,
            onClick = { isEmailUnconfirmed = true },
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )

        EFPrimaryButton(
            buttonText = stringResource(R.string.signup_confirm),
            isEnabled = true,
            onClick = onClickConfirm,
        )
    }

    if (isEmailUnconfirmed) {
        EFDialog(
            titleText = stringResource(R.string.signup_your_email_is_not_confirmed),
            bodyText = stringResource(R.string.signup_please_check_your_inbox),
            buttonDeclineText = stringResource(R.string.signup_cancel),
            onDecline = { isEmailUnconfirmed = false },
            buttonAcceptText = stringResource(R.string.signup_update_email),
            onAccept = onClickUpdateEmail
        )
    }
}
