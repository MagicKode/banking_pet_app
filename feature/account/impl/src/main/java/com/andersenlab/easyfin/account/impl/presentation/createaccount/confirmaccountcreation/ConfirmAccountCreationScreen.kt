package com.andersenlab.easyfin.account.impl.presentation.createaccount.confirmaccountcreation

import ObserveEffects
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.account.api.presentation.EFAccountTypeCard
import com.andersenlab.easyfin.account.impl.R
import com.andersenlab.easyfin.authorization.presentation.privacypolicy.ui.compose.CustomAmberCheckbox
import com.andersenlab.easyfin.authorization.presentation.privacypolicy.ui.compose.PrivacyPolicyAndTermsText
import com.andersenlab.easyfin.core.domain.model.LoadingState
import com.andersenlab.easyfin.uikit.buttons.EFHeaderWithBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.systemelements.EFNotificationDialog
import com.andersenlab.easyfin.uikit.systemelements.NetworkErrorDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayExtraLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle
import com.andersenlab.easyfin.account.api.R as ApiR
import com.andersenlab.easyfin.uikit.R as UiKitR

@Composable
internal fun ConfirmAccountCreationScreen(
    navigateToPreviousScreen: () -> Unit,
    onSuccessDialogClick: (String) -> Unit,
    navigateToPrivacyPolicy: () -> Unit,
    navigateToMain: () -> Unit,
) {
    val viewModel: ConfirmAccountCreationViewModel = hiltViewModel()
    val uiState: ConfirmAccountCreationState by viewModel.uiState.collectAsStateWithLifecycle()

    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            is ConfirmAccountCreationEffect.NavigateBack -> navigateToPreviousScreen()
            is ConfirmAccountCreationEffect.NavigateToAccountDetails -> onSuccessDialogClick(effect.accountNumber)
            is ConfirmAccountCreationEffect.NavigateToPrivacyPolicyText -> navigateToPrivacyPolicy()
            is ConfirmAccountCreationEffect.NavigateToMain -> navigateToMain()
        }
    }

    ConfirmAccountCreationContent(uiState = uiState, eventEmitter = viewModel::handleEvent)
}

@Composable
private fun ConfirmAccountCreationContent(
    uiState: ConfirmAccountCreationState,
    eventEmitter: (ConfirmAccountCreationEvent) -> Unit,
) {
    if (uiState.isNotificationAfterCreationActive) {
        EFNotificationDialog(
            titleText = stringResource(R.string.confirm_account_creation_success_notification_header),
            bodyText = stringResource(R.string.confirm_account_creation_success_notification_body),
            buttonText = stringResource(UiKitR.string.ok),
            onCloseDialog = { eventEmitter.invoke(ConfirmAccountCreationEvent.OnSuccessNotificationDialogClick) },
            spacerSize = 24.dp
        )
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainPageBackground)
            .padding(16.dp)
    ) {
        when (uiState.loadingState) {
            LoadingState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = accentYellowPrimary,
                        trackColor = accentGrayTetriary,
                    )
                }
            }
            LoadingState.OnError -> {
                NetworkErrorDialog { eventEmitter.invoke(ConfirmAccountCreationEvent.OnDismissErrorDialog) }
            }
            LoadingState.OnSuccess -> {
                EFHeaderWithBackButton(
                    onClick = { eventEmitter.invoke(ConfirmAccountCreationEvent.OnNavigateBackButton) },
                    title = stringResource(ApiR.string.create_an_account_header),
                    modifier = Modifier,
                )
                Column(modifier = Modifier.padding(bottom = 12.dp)) {
                    Text(
                        text = stringResource(R.string.choose_account_type_header),
                        style = h3HeadlineMediumTextStyle,
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(neutralWhite)
                            .padding(16.dp)
                    ) {
                        EFAccountTypeCard(
                            onAccountTypeCardClick = {},
                            accountType = uiState.accountOptions,
                            isSelected = false,
                            isClickable = false,
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(accentGrayExtraLight)
                            .padding(16.dp)
                    ) {
                        CustomAmberCheckbox(
                            checked = uiState.isPolicyAccepted,
                            onCheckedChange = {
                                eventEmitter.invoke(
                                    ConfirmAccountCreationEvent.OnAcceptPrivacyPolicyCheckboxClick
                                )
                            },
                        )
                        PrivacyPolicyAndTermsText(
                            onPrivacyPolicyClick = {
                                eventEmitter.invoke(
                                    ConfirmAccountCreationEvent.OnPrivacyPolicyTextClick
                                )
                            },
                            onTermsOfUseClick = {
                                eventEmitter.invoke(
                                    ConfirmAccountCreationEvent.OnPrivacyPolicyTextClick
                                )
                            },
                            startOfText = R.string.confirm_account_creation_i_agree_to_the,
                        )
                    }
                    EFPrimaryButton(
                        buttonText = stringResource(UiKitR.string.common_continue),
                        isEnabled = uiState.isContinueButtonEnabled,
                        onClick = {
                            eventEmitter.invoke(ConfirmAccountCreationEvent.OnContinueButtonClick)
                        },
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun ConfirmAccountCreationScreenPreview() {
    ConfirmAccountCreationScreen(
        navigateToPreviousScreen = {},
        onSuccessDialogClick = {},
        navigateToPrivacyPolicy = {},
        navigateToMain = {},
    )
}
