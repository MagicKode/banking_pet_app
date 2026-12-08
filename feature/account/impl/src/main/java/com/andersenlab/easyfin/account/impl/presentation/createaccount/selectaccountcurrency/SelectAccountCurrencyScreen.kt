package com.andersenlab.easyfin.account.impl.presentation.createaccount.selectaccountcurrency

import ObserveEffects
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.account.impl.R
import com.andersenlab.easyfin.uikit.buttons.EFHeaderWithBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle
import kotlin.enums.EnumEntries
import com.andersenlab.easyfin.account.api.R as ApiR
import com.andersenlab.easyfin.uikit.R as UiKitR

@Composable
internal fun SelectAccountCurrencyScreen(
    onNavigateBackButtonClick: () -> Unit,
    onContinueButtonClick: () -> Unit,
) {
    val viewmodel: SelectAccountCurrencyViewModel = hiltViewModel()
    val uiState by viewmodel.uiState.collectAsStateWithLifecycle()

    ObserveEffects(viewmodel.effectsFlow) { effect ->
        when (effect) {
            SelectAccountCurrencyEffect.OnNavigateBackButton -> {
                onNavigateBackButtonClick()
            }

            SelectAccountCurrencyEffect.OnContinueButton -> {
                onContinueButtonClick()
            }
        }
    }

    SelectAccountCurrencyContent(
        uiState = uiState,
        eventEmitter = viewmodel::handleEvent,
    )
}

@Composable
private fun SelectAccountCurrencyContent(
    uiState: SelectAccountCurrencyState,
    eventEmitter: (SelectAccountCurrencyEvent) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainPageBackground)
            .padding(16.dp)
    ) {
        EFHeaderWithBackButton(
            onClick = { eventEmitter.invoke(SelectAccountCurrencyEvent.OnNavigateBackButton) },
            title = stringResource(ApiR.string.create_an_account_header),
            modifier = Modifier,
        )
        Column(modifier = Modifier.padding(bottom = 12.dp)) {
            Text(
                text = stringResource(R.string.select_account_currency_header),
                style = h3HeadlineMediumTextStyle,
                modifier = Modifier.padding(vertical = 16.dp)
            )
            RadioButtonsBlock(
                currencyOptions = uiState.currencyOptions,
                selectedCurrency = uiState.selectedCurrency,
                onRadioButtonClick = { currency ->
                    eventEmitter.invoke(
                        SelectAccountCurrencyEvent.SelectCurrency(currency = currency)
                    )
                }
            )
            Spacer(modifier = Modifier.weight(1f))
            EFPrimaryButton(
                buttonText = stringResource(UiKitR.string.common_continue),
                isEnabled = uiState.isContinueButtonEnabled,
                onClick = { eventEmitter.invoke(SelectAccountCurrencyEvent.OnContinueButton) },
            )
        }
    }
}

@Composable
private fun RadioButtonsBlock(
    currencyOptions: EnumEntries<CurrencyOptions>,
    selectedCurrency: CurrencyOptions?,
    onRadioButtonClick: (CurrencyOptions) -> Unit,
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(neutralWhite)
            .padding(vertical = 16.dp)
            .selectableGroup()
    ) {
        currencyOptions.forEach { currency ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .selectable(
                        selected = (currency == selectedCurrency),
                        onClick = { onRadioButtonClick(currency) },
                        role = Role.RadioButton
                    )
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (currency == selectedCurrency),
                    onClick = { onRadioButtonClick(currency) },
                    colors = RadioButtonColors(
                        selectedColor = accentYellowPrimary,
                        unselectedColor = accentYellowPrimary,
                        disabledSelectedColor = accentGrayPrimary,
                        disabledUnselectedColor = accentGrayPrimary,
                    )
                )
                Text(
                    text = stringResource(currency.title),
                    style = body1TextStyle,
                )
            }
        }
    }
}

@Preview
@Composable
private fun SelectAccountCurrencyScreenPreview() {
    SelectAccountCurrencyScreen(
        onNavigateBackButtonClick = {},
        onContinueButtonClick = {},
    )
}
