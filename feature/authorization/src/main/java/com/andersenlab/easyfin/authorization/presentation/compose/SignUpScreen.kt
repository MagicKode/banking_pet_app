package com.andersenlab.easyfin.authorization.presentation.compose

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.presentation.idinformation.CountryViewModel
import com.andersenlab.easyfin.authorization.presentation.privacypolicy.ui.compose.PrivacyAndPolicyCheckWidget
import com.andersenlab.easyfin.authorization.presentation.state.SignUpState
import com.andersenlab.easyfin.authorization.presentation.viewmodel.SignUpViewModel
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.inputs.EFDateInput
import com.andersenlab.easyfin.uikit.inputs.EFStandardInput
import com.andersenlab.easyfin.uikit.systemelements.EFNotificationDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle

@Composable
internal fun SignUpScreen(
    viewModel: SignUpViewModel,
    onClickBack: () -> Unit,
    onContinue: () -> Unit,
    onPrivacyClicked: () -> Unit
) {
    val countryViewModel: CountryViewModel = hiltViewModel()

    LaunchedEffect(Unit) {
        countryViewModel.clearCache()
        countryViewModel.fetchCountries()
    }

    val state = viewModel.state.collectAsState()
    SignUpContent(
        state = state.value,
        context = LocalContext.current,
        onFirstNameUpdated = { firstName -> viewModel.onFirstNameUpdated(firstName) },
        onMiddleNameUpdated = { middleName -> viewModel.onMiddleNameUpdated(middleName) },
        onLastNameUpdated = { lastName -> viewModel.onLastNameUpdated(lastName) },
        onDateOfBirthUpdated = { dateOfBirth -> viewModel.onDateOfBirthUpdated(dateOfBirth) },
        onPeselUpdated = { pesel -> viewModel.onPeselUpdated(pesel) },
        onCheckPesel = { value -> viewModel.checkPesel(value) },
        onClickBack = onClickBack,
        onContinue = onContinue,
        onClosePeselValidationNotification = { viewModel.closePeselValidationErrorNotification() },
        onCloseUserPeselRegisteredNotification = { viewModel.closeUserPeselRegisteredNotification() },
        onPrivacyClicked = onPrivacyClicked,
        onPrivacyUpdated = { viewModel.onPrivacyUpdated() }
    )
}

@Composable
private fun SignUpContent(
    state: SignUpState,
    context: Context,
    onFirstNameUpdated: (firstName: String,) -> Unit,
    onMiddleNameUpdated: (middleName: String,) -> Unit,
    onLastNameUpdated: (lastName: String,) -> Unit,
    onDateOfBirthUpdated: (dateOfBirth: String) -> Unit,
    onPeselUpdated: (pesel: String) -> Unit,
    onClickBack: () -> Unit,
    onContinue: () -> Unit,
    onCheckPesel: (() -> Unit) -> Unit,
    onClosePeselValidationNotification: () -> Unit,
    onCloseUserPeselRegisteredNotification: () -> Unit,
    onPrivacyClicked: () -> Unit,
    onPrivacyUpdated: () -> Unit,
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
            .fillMaxWidth()
            .fillMaxHeight()
            .background(neutralWhite)
    ) {
        EFBackButton(
            onClick = { onClickBack() }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(neutralWhite)
                .padding(16.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { focusManager.clearFocus() }
        ) {
            Text(
                text = stringResource(R.string.signup_title),
                style = h3HeadlineMediumTextStyle,
                color = EasyFinColors.neutralBlack
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(R.string.signup_details),
                style = body1TextStyle,
                color = EasyFinColors.neutralBlack
            )

            Spacer(modifier = Modifier.height(24.dp))

            EFStandardInput(
                state = firstNameState,
                label = stringResource(R.string.signup_first_name),
                placeholder = stringResource(R.string.signup_enter_first),
                supportingText = stringResource(state.errorText),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                isEnabled = true,
                isError = state.isInputFirstNameValid.not(),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            )

            LaunchedEffect(firstNameState.text) { onFirstNameUpdated(firstNameState.text.toString()) }

            Spacer(modifier = Modifier.height(16.dp))

            EFStandardInput(
                state = middleNameState,
                label = stringResource(R.string.signup_middle_name),
                placeholder = stringResource(R.string.signup_enter_middle),
                supportingText = stringResource(state.errorText),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                isEnabled = true,
                isError = state.isInputMiddleNameValid.not(),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            )

            LaunchedEffect(middleNameState.text) { onMiddleNameUpdated(middleNameState.text.toString()) }

            Spacer(modifier = Modifier.height(16.dp))

            EFStandardInput(
                state = lastNameState,
                label = stringResource(R.string.signup_last_name),
                placeholder = stringResource(R.string.signup_enter_last),
                supportingText = stringResource(state.errorText),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                isEnabled = true,
                isError = state.isInputLastNameValid.not(),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            )

            LaunchedEffect(lastNameState.text) { onLastNameUpdated(lastNameState.text.toString()) }

            Spacer(modifier = Modifier.height(16.dp))

            EFDateInput(
                state = selectedDateState,
                label = stringResource(id = R.string.signup_date_of_birth),
                placeholder = stringResource(id = R.string.signup_enter_date_of_birth),
                onClickDatePickerButton = {
                    getDatePickerCalendar(
                        context = context,
                        selectedDateState = selectedDateState,
                        onDateUpdated = { onDateOfBirthUpdated(selectedDateState.text.toString()) },
                    )
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                supportingText = stringResource(id = R.string.signup_incorrect_date_of_birth),
                isEnabled = true,
                isError = state.isInputSelectedDateValid.not(),
                modifier = Modifier
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            EFStandardInput(
                state = peselState,
                label = stringResource(id = R.string.authorization_pesel_number),
                placeholder = stringResource(id = R.string.authorization_enter_pesel_number),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                supportingText = stringResource(id = R.string.authorization_pesel_improper_format),
                isEnabled = true,
                isError = state.isInputPeselValid.not(),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            )

            LaunchedEffect(peselState.text) {
                onPeselUpdated(peselState.text.toString())
            }

            Spacer(modifier = Modifier.weight(1f))

            PrivacyAndPolicyCheckWidget(
                isPrivacyAccepted = state.isPrivacyAccepted,
                onPrivacyUpdated = onPrivacyUpdated,
                onPrivacyClicked = onPrivacyClicked,
            )

            SignUpContinueButton(
                onClick = { onCheckPesel(onContinue) },
                isEnabled = state.isActiveButton,
            )
        }
    }

    if (state.isShowPeselValidationNotification || state.isShowPeselAlreadyRegistered) {
        EFNotificationDialog(
            titleText = stringResource(R.string.pesel_validationnotification_title),
            bodyText = stringResource(R.string.pesel_validation_notification_body),
            buttonText = stringResource(R.string.authorization_notification_ok),
        ) {
            onClosePeselValidationNotification()
            onCloseUserPeselRegisteredNotification()
        }
    }
}

@Preview
@Composable
private fun SignUpPreview() {
    SignUpContent(
        state = SignUpState(),
        context = LocalContext.current,
        onFirstNameUpdated = { },
        onMiddleNameUpdated = { },
        onLastNameUpdated = { },
        onDateOfBirthUpdated = { },
        onPeselUpdated = { },
        onCheckPesel = { },
        onClickBack = { },
        onContinue = { },
        onClosePeselValidationNotification = { },
        onCloseUserPeselRegisteredNotification = { },
        onPrivacyClicked = { },
        onPrivacyUpdated = { }
    )
}
