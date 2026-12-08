package com.andersenlab.easyfin.uikit.playbook

import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import com.andersenlab.easyfin.uikit.inputs.EFPasswordInput
import com.andersenlab.easyfin.uikit.inputs.EFPhoneInput
import com.andersenlab.easyfin.uikit.inputs.EFSearchInput
import com.andersenlab.easyfin.uikit.inputs.EFStandardInput

@Composable
fun TextInputs(
    isError: Boolean,
) {
    val textFieldState = rememberTextFieldState()
    EFStandardInput(
        state = textFieldState,
        label = "Standard input",
        placeholder = "Enter text",
        supportingText = "Error",
        isEnabled = true,
        isError = isError,
    )

    val passwordState = rememberTextFieldState()
    EFPasswordInput(
        state = passwordState,
        label = "Password",
        placeholder = "Enter password",
        supportingText = "Hints",
        isEnabled = true,
        isError = isError,
    )

    val phoneInputState = rememberTextFieldState()
    EFPhoneInput(
        state = phoneInputState,
        label = "Phone",
        placeholder = "Enter phone number",
        supportingText = "Hints",
        isError = isError,
    )

    val searchFieldState = rememberTextFieldState()
    EFSearchInput(
        state = searchFieldState,
        placeholder = "Search",
        supportingText = "Hints",
        isError = isError,
        isEnabled = true,
    )
}
