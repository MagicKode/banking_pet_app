package com.andersenlab.easyfin.reset_password.presentation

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
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.core.presentation.validators.PasswordRequirements
import com.andersenlab.easyfin.uikit.R.drawable.checkmark_button
import com.andersenlab.easyfin.uikit.R.drawable.check_small
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemSuccess
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemWarning2
import com.andersenlab.easyfin.uikit.theme.helpTextStyle

@Composable
fun PasswordInstructions(passwordRequirements: PasswordRequirements) {
    Column(modifier = Modifier) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(bottom = 4.dp)
        ) {
            when {
                passwordRequirements.isPasswordStrong -> Text(
                    text = stringResource(R.string.password_strength_strong),
                    style = helpTextStyle,
                    color = systemSuccess
                )
                passwordRequirements.isPasswordWeak -> Text(
                    text = stringResource(R.string.password_strength_weak),
                    style = helpTextStyle,
                    color = systemWarning2
                )
                else -> Text(
                    text = stringResource(R.string.please_note_that_the_password_should_contain),
                    style = helpTextStyle,
                    color = accentGrayPrimary
                )
            }
        }

        PasswordRequirement(
            message = stringResource(R.string.password_requirement_at_least_one_number),
            isFulfilled = passwordRequirements.hasNumber
        )
        PasswordRequirement(
            message = stringResource(R.string.password_requirement_at_least_one_uppercase_character),
            isFulfilled = passwordRequirements.hasUppercase
        )
        PasswordRequirement(
            message = stringResource(R.string.password_requirement_at_least_one_lowercase_character),
            isFulfilled = passwordRequirements.hasLowercase
        )
        PasswordRequirement(
            message = stringResource(R.string.password_requirement_at_least_one_special_symbol),
            isFulfilled = passwordRequirements.hasSpecialChar
        )
        PasswordRequirement(
            message = stringResource(R.string.password_requirement_only_latin_characters),
            isFulfilled = passwordRequirements.hasOnlyLatin
        )
        PasswordRequirement(
            message = stringResource(R.string.password_requirement_from_8_to_22_characters),
            isFulfilled = passwordRequirements.isValidLength
        )
    }
}

@Composable
private fun PasswordRequirement(
    message: String,
    isFulfilled: Boolean,
) {
    Row(
        modifier = Modifier.padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = if (isFulfilled) painterResource(check_small) else painterResource(checkmark_button),
            contentDescription = if (isFulfilled) {
                "Requirement met: $message"
            } else {
                "Requirement not met: $message"
            },
            tint = if (isFulfilled) systemSuccess else accentGrayPrimary,
            modifier = Modifier
                .size(12.dp)
                .padding(horizontal = 4.dp)
        )

        Text(
            text = message,
            style = helpTextStyle,
            color = accentGrayPrimary
        )
    }
}
