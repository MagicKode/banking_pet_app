package com.andersenlab.easyfin.account.impl.presentation.createaccount.chooseaccounttype

import ObserveEffects
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.account.api.presentation.EFAccountTypeCard
import com.andersenlab.easyfin.account.impl.R
import com.andersenlab.easyfin.uikit.buttons.EFHeaderWithBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle
import com.andersenlab.easyfin.account.api.R as AccountApiR
import com.andersenlab.easyfin.uikit.R as UiKitR

@Composable
internal fun ChooseAccountTypeScreen(
    navigateBack: () -> Unit,
    navigateToSelectCurrency: () -> Unit,
    navigateToConfirmCreation: () -> Unit,
) {
    val viewmodel: ChooseAccountTypeViewModel = hiltViewModel()
    val uiState by viewmodel.uiState.collectAsStateWithLifecycle()

    ObserveEffects(viewmodel.effectsFlow) { effect ->
        when (effect) {
            ChooseAccountTypeEffect.OnNavigateBackButton -> navigateBack()
            ChooseAccountTypeEffect.NavigateToSelectCurrencyScreen -> navigateToSelectCurrency()
            ChooseAccountTypeEffect.NavigateToConfirmAccountCreationScreen -> navigateToConfirmCreation()
        }
    }

    ChooseAccountTypeContent(
        uiState = uiState,
        eventEmitter = viewmodel::handleEvent,
    )
}

@Composable
private fun ChooseAccountTypeContent(
    uiState: ChooseAccountTypeState,
    eventEmitter: (ChooseAccountTypeEvent) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainPageBackground)
            .padding(16.dp)
    ) {
        EFHeaderWithBackButton(
            onClick = { eventEmitter.invoke(ChooseAccountTypeEvent.OnNavigateBackButton) },
            title = stringResource(AccountApiR.string.create_an_account_header),
            modifier = Modifier,
        )
        Column(modifier = Modifier.padding(bottom = 12.dp)) {
            Text(
                text = stringResource(R.string.choose_account_type_header),
                style = h3HeadlineMediumTextStyle,
                modifier = Modifier.padding(vertical = 16.dp)
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(neutralWhite)
                    .padding(16.dp)
            ) {
                uiState.accountTypes.forEach { accountType ->
                    EFAccountTypeCard(
                        onAccountTypeCardClick = {
                            eventEmitter.invoke(
                                ChooseAccountTypeEvent.ChooseAccount(
                                    newAccountType = accountType
                                )
                            )
                        },
                        accountType = accountType,
                        isSelected = uiState.selectedAccountType == accountType
                    )
                }
            }
            Spacer(modifier = Modifier.weight(1f))

            EFPrimaryButton(
                buttonText = stringResource(UiKitR.string.common_continue),
                isEnabled = uiState.isContinueButtonEnabled,
                onClick = { eventEmitter.invoke(ChooseAccountTypeEvent.OnContinueButton) }
            )
        }
    }
}

@Preview
@Composable
private fun ChooseAccountTypePreview() {
    ChooseAccountTypeScreen(
        navigateBack = {},
        navigateToSelectCurrency = {},
        navigateToConfirmCreation = {},
    )
}
