package com.andersenlab.easyfin.authorization.presentation.idinformation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.domain.model.Country
import com.andersenlab.easyfin.authorization.presentation.compose.CountrySelectionScreen
import com.andersenlab.easyfin.authorization.presentation.compose.SignUpContinueButton
import com.andersenlab.easyfin.authorization.presentation.idinformation.IdDocumentType
import com.andersenlab.easyfin.authorization.presentation.idinformation.IdInformationViewModel
import com.andersenlab.easyfin.authorization.presentation.idinformation.state.IdInformationState
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.inputs.EFDateInput
import com.andersenlab.easyfin.uikit.inputs.EFStandardInput
import com.andersenlab.easyfin.uikit.inputs.menus.dropdown.EFDropdownMenu
import com.andersenlab.easyfin.uikit.inputs.menus.dropdown.EFDropdownMenuExternal
import com.andersenlab.easyfin.uikit.inputs.menus.shared.EFDropdownListItemClass
import com.andersenlab.easyfin.uikit.other_elements.getDatePickerCalendar
import com.andersenlab.easyfin.uikit.systemelements.EFNotificationDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite

@Composable
internal fun IDInformationScreen(
    onClickBack: () -> Unit,
    onContinue: () -> Unit,
) {
    val viewModel: IdInformationViewModel = hiltViewModel()

    val state = viewModel.state.collectAsState()
    val countries = viewModel.countries.collectAsState()
    IDInformationScreenContent(
        state = state.value,
        countries = countries.value,
        onDocumentUpdated = { index -> viewModel.onDocumentUpdated(index) },
        onIdNumberUpdated = { idNumber -> viewModel.onIdNumberUpdated(idNumber) },
        onCountryUpdated = { selectedCountry -> viewModel.onCountryUpdated(selectedCountry) },
        onCountrySearchQueryChanged = { query -> viewModel.onCountrySearchQueryChanged(query) },
        onDateUpdated = { date, isIssueDate -> viewModel.onDateUpdated(date, isIssueDate) },
        toggleDropdown = { viewModel.toggleDropdown() },
        onCheck = { value -> viewModel.onCheck(value) },
        onCloseNotification = { viewModel.onCloseNotification() },
        onClickBack = onClickBack,
        onContinue = onContinue,
    )
}

@Composable
private fun IDInformationScreenContent(
    state: IdInformationState,
    countries: List<Country>,
    onDocumentUpdated: (index: Int) -> Unit,
    onIdNumberUpdated: (idNumber: String) -> Unit,
    onCountryUpdated: (selectedCountry: String) -> Unit,
    onCountrySearchQueryChanged: (String) -> Unit,
    onDateUpdated: (date: String, isIssueDate: Boolean) -> Unit,
    toggleDropdown: () -> Unit,
    onCheck: (() -> Unit) -> Unit,
    onCloseNotification: () -> Unit,
    onClickBack: () -> Unit,
    onContinue: () -> Unit,
) {
    val idNumberState = rememberTextFieldState(state.documentNumber)
    val countryState = rememberTextFieldState(state.passportCountry)
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current
    val focusRequester = remember { FocusRequester() }
    val selectedItem = remember { mutableStateOf<String?>(null) }
    val issueDateState = rememberTextFieldState(state.issueDate)
    val expiryDateState = rememberTextFieldState(state.expiryDate)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = neutralWhite
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            EFBackButton(
                onClick = { onClickBack() },
                modifier = Modifier.padding(start = 8.dp, top = 8.dp)
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(neutralWhite)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        focusManager.clearFocus()
                    }
                    .padding(horizontal = 24.dp, vertical = 24.dp)
            ) {
                Text(
                    text = stringResource(R.string.sign_up_id_document_data),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(vertical = 16.dp)
                )

                val dropdownDocumentTypeItems = IdDocumentType.entries.map { documentType ->
                    EFDropdownListItemClass(
                        text = stringResource(documentType.text),
                        isSelected = documentType.name == selectedItem.value,
                        hasCheckBox = false
                    )
                }

                Column {
                    EFDropdownMenu(
                        itemsList = dropdownDocumentTypeItems,
                        onItemSelect = { index ->
                            selectedItem.value = IdDocumentType.entries[index].name
                            onDocumentUpdated(index)
                        },
                        label = stringResource(R.string.sign_up_document_type),
                        placeholder = stringResource(R.string.sign_up_select_document_type),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.padding(bottom = 5.dp))

                    EFStandardInput(
                        state = idNumberState,
                        label = stringResource(R.string.sign_up_id_number),
                        placeholder = stringResource(R.string.sign_up_enter_id_number),
                        supportingText = stringResource(R.string.sign_up_error_id_number),
                        isEnabled = true,
                        isError = state.isIdNumberValid.not(),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        onKeyboardAction = { focusManager.moveFocus(FocusDirection.Down) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(focusRequester)
                    )
                }

                LaunchedEffect(idNumberState.text) {
                    onIdNumberUpdated(idNumberState.text.toString())
                }

                LaunchedEffect(countryState.text) {
                    onCountryUpdated(countryState.text.toString())
                }

                Spacer(modifier = Modifier.padding(bottom = 5.dp))

                EFDropdownMenuExternal(
                    state = countryState,
                    isDropdownOpen = false,
                    onClickDropdownButton = { toggleDropdown() },
                    label = stringResource(R.string.sign_up_country),
                    placeholder = stringResource(R.string.sign_up_select_a_country),
                    supportingText = stringResource(R.string.sign_up_error_country_selection),
                    isEnabled = false,
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                )
                if (state.isDropdownOpen) {
                    CountrySelectionScreen(
                        countryList = countries,
                        isValidQuery = state.isSelectedCountryValid,
                        onCountrySearchQueryChanged = onCountrySearchQueryChanged,
                        onCountrySelected = { country ->
                            val selectedCountryName = country.name ?: ""
                            countryState.edit {
                                replace(0, countryState.text.length, selectedCountryName)
                            }
                            onCountryUpdated(selectedCountryName)
                            toggleDropdown()
                        },
                        onDismissRequest = { toggleDropdown() }
                    )
                }

                Spacer(modifier = Modifier.padding(bottom = 5.dp))

                EFDateInput(
                    state = issueDateState,
                    onClickDatePickerButton = {
                        getDatePickerCalendar(
                            context = context,
                            selectedDateState = issueDateState,
                            onDateUpdated = { date -> onDateUpdated(date, true) }
                        )
                    },
                    label = stringResource(R.string.sign_up_id_issue_date),
                    placeholder = stringResource(R.string.sign_up_enter_issue_date),
                    supportingText = stringResource(R.string.sign_up_error_issue_date),
                    isError = state.isIssueDateValid.not(),
                    modifier = Modifier.fillMaxWidth(),
                )

                LaunchedEffect(issueDateState.text) {
                    onDateUpdated(issueDateState.text.toString(), true)
                }

                Spacer(modifier = Modifier.padding(bottom = 5.dp))

                EFDateInput(
                    state = expiryDateState,
                    onClickDatePickerButton = {
                        getDatePickerCalendar(
                            context = context,
                            selectedDateState = expiryDateState,
                            onDateUpdated = { date -> onDateUpdated(date, false) }
                        )
                    },
                    label = stringResource(R.string.sign_up_id_expiry_date),
                    placeholder = stringResource(R.string.sign_up_enter_expiry_date),
                    supportingText = stringResource(R.string.sign_up_error_expiry_date),
                    isError = state.isExpiryDateValid.not(),
                    modifier = Modifier.fillMaxWidth(),
                )

                LaunchedEffect(expiryDateState.text) {
                    onDateUpdated(expiryDateState.text.toString(), false)
                }

                Spacer(modifier = Modifier.weight(1f))
                SignUpContinueButton(
                    onClick = { onCheck(onContinue) },
                    isEnabled = state.isActiveButton
                )
            }
        }
    }

    if (state.isShowDocIDNotification) {
        EFNotificationDialog(
            titleText = stringResource(R.string.pesel_validationnotification_title),
            bodyText = stringResource(R.string.document_id_validation_notification_title),
            buttonText = stringResource(R.string.authorization_notification_ok),
        ) {
            onCloseNotification()
        }
    }
}

@Preview
@Composable
private fun PreviewIDInformationScreenContent() {
    val sampleCountries = listOf(
        Country("United States", flagUrl = ""),
        Country("Canada", flagUrl = ""),
        Country("United Kingdom", flagUrl = "")
    )

    IDInformationScreenContent(
        state = IdInformationState(),
        countries = sampleCountries,
        onDocumentUpdated = { },
        onIdNumberUpdated = { },
        onCountryUpdated = { },
        onCountrySearchQueryChanged = { },
        toggleDropdown = { },
        onDateUpdated = { _, _ -> },
        onCheck = { },
        onCloseNotification = { },
        onClickBack = { },
        onContinue = { },
    )
}
