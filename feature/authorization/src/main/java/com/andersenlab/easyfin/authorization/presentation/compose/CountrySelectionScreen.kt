package com.andersenlab.easyfin.authorization.presentation.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.domain.model.Country
import com.andersenlab.easyfin.uikit.inputs.EFSearchInput
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.informationGray
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemLink
import com.andersenlab.easyfin.uikit.theme.body2TextStyle
import com.andersenlab.easyfin.uikit.theme.buttonMediumTextStyle
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountrySelectionScreen(
    countryList: List<Country>,
    isValidQuery: Boolean,
    onCountrySearchQueryChanged: (String) -> Unit,
    onCountrySelected: (Country) -> Unit,
    onDismissRequest: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    val coroutineScope = rememberCoroutineScope()

    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = {
            coroutineScope.launch {
                sheetState.hide()
                onDismissRequest()
            }
        },
        content = {
            CountryDropDownMenu(
                countryList = countryList,
                isValidQuery = isValidQuery,
                onCountrySearchQueryChanged = onCountrySearchQueryChanged,
                onCountrySelected = { selectedCountry ->
                    onCountrySelected(selectedCountry)
                    coroutineScope.launch {
                        sheetState.hide()
                        onDismissRequest()
                    }
                }
            )
        },
        containerColor = neutralWhite,
    )
}

@Composable
fun CountryDropDownMenu(
    countryList: List<Country>,
    isValidQuery: Boolean,
    onCountrySearchQueryChanged: (String) -> Unit,
    onCountrySelected: (Country) -> Unit,
) {
    val searchQuery = rememberTextFieldState()

    LaunchedEffect(searchQuery.text) {
        onCountrySearchQueryChanged(searchQuery.text.toString())
    }

    Column(
        modifier = Modifier
            .fillMaxHeight(0.9f)
            .background(neutralWhite)
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.country_list_id_document_issuing_country),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        EFSearchInput(
            state = searchQuery,
            isEnabled = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            keyboardOptions = KeyboardOptions
                .Default.copy(keyboardType = KeyboardType.Text),
            supportingText = if (!isValidQuery) stringResource(R.string.country_list_allowed_characters) else "",
            isError = !isValidQuery
        )

        Text(
            text = stringResource(R.string.country_list_available_countries),
            style = s2SubtitleTextStyle,
            color = accentGrayPrimary,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        val filteredList = if (isValidQuery) {
            countryList
                .filter { it.name?.startsWith(searchQuery.text, ignoreCase = true) == true }
                .sortedBy { it.name?.lowercase() }
        } else {
            emptyList()
        }

        if (filteredList.isEmpty()) {
            NoCountriesFound(isValidQuery)
        } else {
            LazyColumn {
                items(filteredList) { country ->
                    CountryItem(
                        country = country,
                        onClick = {
                            onCountrySelected(country)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun CountryItem(
    country: Country,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(country.flagUrl)
                .decoderFactory(SvgDecoder.Factory())
                .crossfade(true)
                .build(),
            contentDescription = "Flag of ${country.name}",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .size(24.dp)
                .padding(end = 12.dp)
        )

        country.name?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
private fun NoCountriesFound(
    isValidQuery: Boolean
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.no_countries_background),
            contentDescription = stringResource(R.string.country_list_no_countries),
            modifier = Modifier
                .aspectRatio(2f)
                .padding(top = 64.dp)
        )
        Text(
            text = stringResource(R.string.country_list_no_results_found),
            style = s2SubtitleTextStyle,
            color = neutralBlack,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = stringResource(R.string.country_list_adjust_search),
            style = body2TextStyle,
            color = informationGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 64.dp)
        )
        Spacer(modifier = Modifier.weight(1f))

        if (isValidQuery) {
            Text(
                text = stringResource(R.string.country_list_need_help_contact_us),
                style = buttonMediumTextStyle,
                color = systemLink,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCountrySelector() {
    MaterialTheme {
        Surface {
            val sampleCountries = listOf(
                Country("Albania", flagUrl = "https://flagcdn.com/w320/al.png"),
                Country("Austria", flagUrl = "https://flagcdn.com/w320/at.png"),
                Country("Belarus", flagUrl = "https://example.com/flags/by.png"),
                Country("Bulgaria", flagUrl = "https://example.com/flags/bg.png")
            )

            CountryDropDownMenu(
                countryList = sampleCountries,
                onCountrySearchQueryChanged = { },
                isValidQuery = true,
                onCountrySelected = { }
            )
        }
    }
}
