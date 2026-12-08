package com.andersenlab.easyfin.authorization.presentation.residentialaddress.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.presentation.compose.SignUpContinueButton
import com.andersenlab.easyfin.authorization.presentation.residentialaddress.ResidentialAddressViewModel
import com.andersenlab.easyfin.authorization.presentation.residentialaddress.state.ResidentialAddressState
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.inputs.EFStandardInput
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite

@Composable
internal fun ResidentialAddressScreen(
    onClickBack: () -> Unit,
    onContinue: () -> Unit,
) {

    val viewModel: ResidentialAddressViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    ResidentialAddressContent(
        state = state,
        onPostcodeUpdated = { newPostcode -> viewModel.onPostcodeUpdated(newPostcode) },
        onStreetNameUpdated = { newStreetName -> viewModel.onStreetNameUpdated(newStreetName) },
        onBuildingNumberUpdated = { newBuildingNumber -> viewModel.onBuildingNumberUpdated(newBuildingNumber) },
        onApartmentNumberUpdated = { newApartmentNumber -> viewModel.onApartmentNumberUpdated(newApartmentNumber) },
        onCityUpdated = { newCity -> viewModel.onCityUpdated(newCity) },
        updateUserData = { viewModel.updateUserData() },
        onClickBack = onClickBack,
        onContinue = onContinue
    )
}

@Composable
private fun ResidentialAddressContent(
    state: ResidentialAddressState,
    onPostcodeUpdated: (newPostcode: String) -> Unit,
    onStreetNameUpdated: (newStreetName: String) -> Unit,
    onBuildingNumberUpdated: (newBuildingNumber: String) -> Unit,
    onApartmentNumberUpdated: (newApartmentNumber: String) -> Unit,
    onCityUpdated: (newCity: String) -> Unit,
    updateUserData: () -> Unit,
    onClickBack: () -> Unit,
    onContinue: () -> Unit,
) {
    val postcodeState = rememberTextFieldState(state.postcode)
    val streetNameState = rememberTextFieldState(state.streetName)
    val buildingNumberState = rememberTextFieldState(state.buildingNumber)
    val apartmentNumberState = rememberTextFieldState(state.apartmentNumber)
    val cityState = rememberTextFieldState(state.city)

    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = neutralWhite
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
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
                    ) {
                        focusManager.clearFocus()
                    }
            ) {

                Text(
                    text = stringResource(R.string.sign_up_residential_address),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(vertical = 16.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                EFStandardInput(
                    state = postcodeState,
                    label = stringResource(R.string.sign_up_postcode),
                    placeholder = stringResource(R.string.sign_up_postcode_placeholder),
                    supportingText = stringResource(R.string.sign_up_error_postcode),
                    isEnabled = true,
                    isError = state.isPostcodeValid.not(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                )

                LaunchedEffect(postcodeState.text) {
                    onPostcodeUpdated(postcodeState.text.toString())
                }

                Spacer(modifier = Modifier.height(16.dp))

                EFStandardInput(
                    state = streetNameState,
                    label = stringResource(R.string.sign_up_street_name),
                    placeholder = stringResource(R.string.sign_up_enter_street_name),
                    supportingText = stringResource(state.errorText),
                    isEnabled = true,
                    isError = state.isStreetNameValid.not(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                )

                LaunchedEffect(streetNameState.text) {
                    onStreetNameUpdated(streetNameState.text.toString())
                }

                Spacer(modifier = Modifier.height(16.dp))

                EFStandardInput(
                    state = buildingNumberState,
                    label = stringResource(R.string.sign_up_building_number),
                    placeholder = stringResource(R.string.sign_up_enter_building_number),
                    supportingText = stringResource(R.string.sign_up_error_building_number),
                    isEnabled = true,
                    isError = state.isBuildingNumberValid.not(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                )

                LaunchedEffect(buildingNumberState.text) {
                    onBuildingNumberUpdated(buildingNumberState.text.toString())
                }

                Spacer(modifier = Modifier.height(16.dp))

                EFStandardInput(
                    state = apartmentNumberState,
                    label = stringResource(R.string.sign_up_apartment_number),
                    placeholder = stringResource(R.string.sign_up_enter_apartment_number),
                    supportingText = stringResource(R.string.sign_up_error_apartment_number),
                    isEnabled = true,
                    isError = state.isApartmentNumberValid.not(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                )

                LaunchedEffect(apartmentNumberState.text) {
                    onApartmentNumberUpdated(apartmentNumberState.text.toString())
                }

                Spacer(modifier = Modifier.height(16.dp))

                EFStandardInput(
                    state = cityState,
                    label = stringResource(R.string.sign_up_city),
                    placeholder = stringResource(R.string.sign_up_enter_city_name),
                    supportingText = stringResource(R.string.sign_up_error_city),
                    isEnabled = true,
                    isError = state.isCityValid.not(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                )
                LaunchedEffect(cityState.text) {
                    onCityUpdated(cityState.text.toString())
                }

                Spacer(modifier = Modifier.weight(1f))
                SignUpContinueButton(
                    onClick = {
                        updateUserData()
                        onContinue()
                    },
                    isEnabled = state.isActiveButton
                )
            }
        }
    }
}

@Preview
@Composable
private fun PreviewResidentialAddressContent() {
    ResidentialAddressContent(
        state = ResidentialAddressState(),
        onPostcodeUpdated = { },
        onStreetNameUpdated = { },
        onBuildingNumberUpdated = { },
        onApartmentNumberUpdated = { },
        onCityUpdated = { },
        onClickBack = { },
        onContinue = { },
        updateUserData = { },
    )
}
