package com.andersenlab.easyfin.authorization.presentation.firstlogin.widgets

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemSuccess
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemWarning
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.R.drawable.check_small
import com.andersenlab.easyfin.uikit.R.drawable.checkmark_button
import com.andersenlab.easyfin.uikit.theme.helpTextStyle
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.core.presentation.validators.PasswordRequirements

@Composable
fun PasswordInstructions(
    passwordProperties: PasswordRequirements
) {
    Column(
        modifier = Modifier
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(bottom = 4.dp)
        ) {
            when {
                passwordProperties.isPasswordStrong -> Text(
                    text = stringResource(R.string.signup_password_strength_strong),
                    style = helpTextStyle,
                    color = systemSuccess
                )
                passwordProperties.isPasswordWeak -> Text(
                    text = stringResource(R.string.signup_password_strength_weak),
                    style = helpTextStyle,
                    color = systemWarning
                )
                else -> Text(
                    text = stringResource(R.string.signup_please_note_that_the_password),
                    style = helpTextStyle,
                    color = accentGrayPrimary
                )
            }
        }
        PasswordRequirement(
            isFulfilled = passwordProperties.hasNumber,
            text = stringResource(
            R.string.signup_at_least_one_number
            )
        )
        PasswordRequirement(
            isFulfilled = passwordProperties.hasUppercase,
            text = stringResource(
            R.string.signup_at_least_one_uppercase_character
            )
        )
        PasswordRequirement(
            isFulfilled = passwordProperties.hasLowercase,
            text = stringResource(
            R.string.signup_at_least_one_lowercase_character
            )
        )
        PasswordRequirement(
            isFulfilled = passwordProperties.hasSpecialChar,
            text = stringResource(
            R.string.signup_at_least_one_special_symbol
            )
        )
        PasswordRequirement(
            isFulfilled = passwordProperties.hasOnlyLatin,
            text = stringResource(
            R.string.signup_only_latin_characters
            )
        )
        PasswordRequirement(
            isFulfilled = passwordProperties.isValidLength,
            text = stringResource(
            R.string.signup_from_8_to_22_characters
            )
        )
    }
}

@Composable
private fun PasswordRequirement(isFulfilled: Boolean, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Icon(
            painter = painterResource(if (isFulfilled) check_small else checkmark_button),
            contentDescription = if (isFulfilled) "Condition matched: $text" else "Match the condition: $text",
            tint = if (isFulfilled) systemSuccess else accentGrayPrimary,
            modifier = Modifier
                .size(12.dp)
                .padding(horizontal = 4.dp)
        )

        Text(
            text = text,
            style = helpTextStyle,
            color = accentGrayPrimary,
        )
    }
}
