package com.andersenlab.easyfin.profile.impl.presentation.editpersonalinfo

import ObserveEffects
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.profile.impl.R
import com.andersenlab.easyfin.uikit.buttons.EFHeaderWithBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.inputs.EFDateInput
import com.andersenlab.easyfin.uikit.inputs.EFStandardInput
import com.andersenlab.easyfin.uikit.theme.EasyFinColors
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.authorization.R as AuthR

@Composable
fun EditPersonalInfoScreen(
    navigateBack: () -> Unit,
    saveChanges: () -> Unit
) {
    val viewModel: EditPersonalInfoViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            EditPersonalInfoEffect.NavigateBack -> navigateBack()
            is EditPersonalInfoEffect.SaveChanges -> saveChanges()
        }
    }
    EditPersonalInfoContent(
        uiState = uiState,
        eventEmitter = viewModel::handleEvent,

        )
}

@Composable
private fun EditPersonalInfoContent(
    uiState: EditPersonalInfoState,
    eventEmitter: (EditPersonalInfoEvent) -> Unit
) {
    val firstNameState = rememberTextFieldState()
    val middleNameState = rememberTextFieldState()
    val lastNameState = rememberTextFieldState()
    val selectedDateState = rememberTextFieldState()
    val peselState = rememberTextFieldState()

    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainPageBackground)
            .padding(horizontal = 16.dp)
    ) {
        EFHeaderWithBackButton(
            onClick = { eventEmitter.invoke(EditPersonalInfoEvent.OnNavigateBackButton) },
            title = (stringResource(R.string.edit_personal_info_header)),
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(AuthR.string.signup_details),
            style = body1TextStyle,
            color = EasyFinColors.neutralBlack
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(neutralWhite)
        ) {
            EFStandardInput(
                state = firstNameState,
                label = stringResource(AuthR.string.signup_first_name),
                placeholder = "",  // todo First name should be here from previous page
                supportingText = stringResource(uiState.errorText),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                isEnabled = true,
                isError = uiState.isInputFirstNameValid.not(),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
                    .padding(start = 16.dp, end = 16.dp, top = 16.dp)
            )

            EFStandardInput(
                state = middleNameState,
                label = stringResource(AuthR.string.signup_middle_name),
                placeholder = "",  // todo Middle name should be here from previous page
                supportingText = stringResource(uiState.errorText),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                isEnabled = true,
                isError = uiState.isInputMiddleNameValid.not(),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
                    .padding(start = 16.dp, end = 16.dp)
            )

            EFStandardInput(
                state = lastNameState,
                label = stringResource(AuthR.string.signup_last_name),
                placeholder = "",  // todo Last name should be here from previous page
                supportingText = stringResource(uiState.errorText),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                isEnabled = true,
                isError = uiState.isInputLastNameValid.not(),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
                    .padding(start = 16.dp, end = 16.dp)
            )

            Column {
                EFStandardInput(
                    state = selectedDateState,
                    label = stringResource(id = AuthR.string.signup_date_of_birth),
                    placeholder = "",  // todo Data should be here from previous page
                    isEnabled = false,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp)
                )
            }

            EFStandardInput(
                state = peselState,
                label = stringResource(id = AuthR.string.authorization_pesel_number),
                placeholder = "",  // todo Pesel should be here from previous page
                isEnabled = false,
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
                    .padding(start = 16.dp, end = 16.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(mainPageBackground)
                .padding(bottom = 16.dp)
        ) {
            EFPrimaryButton(
                buttonText = stringResource(R.string.save_btn),
                isEnabled = true,
                onClick = {},   // todo Save data by update api request
            )
        }
    }
}
