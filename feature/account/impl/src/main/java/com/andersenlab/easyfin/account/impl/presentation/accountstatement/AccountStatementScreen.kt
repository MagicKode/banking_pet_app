package com.andersenlab.easyfin.account.impl.presentation.accountstatement

import ObserveEffects
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.account.api.presentation.component.EFMyAccountDetails
import com.andersenlab.easyfin.account.api.presentation.component.EFMyAccountDetailsPlaceholder
import com.andersenlab.easyfin.account.api.presentation.component.MonthlyStatementComponent
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.account.api.R as ApiR
import com.andersenlab.easyfin.uikit.buttons.EFHeaderWithBackButton
import com.andersenlab.easyfin.uikit.other_elements.NavigationItem
import com.andersenlab.easyfin.uikit.systemelements.EFNotificationDialog
import com.andersenlab.easyfin.uikit.systemelements.NetworkErrorDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle

@Composable
fun AccountStatementScreen(
    accountNumber: String,
    navigateBack: () -> Unit,
    navigateToGenerateNewStatement: () -> Unit,
) {

    val viewModel: AccountStatementViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        if (accountNumber.isNotEmpty()) {
            viewModel.handleEvent(AccountStatementEvent.OnLoadAccount(accountNumber))
        }
    }

    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            is AccountStatementEffect.NavigateBack -> navigateBack()

            is AccountStatementEffect.NavigateToGenerateNewStatement -> navigateToGenerateNewStatement()
        }
    }

    AccountStatementContent(uiState = uiState, eventEmitter = viewModel::handleEvent)
}

@Composable
private fun AccountStatementContent(
    uiState: AccountStatementState,
    eventEmitter: (AccountStatementEvent) -> Unit,
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainPageBackground)
            .padding(horizontal = 16.dp)
    ) {

        EFHeaderWithBackButton(
            onClick = { eventEmitter.invoke(AccountStatementEvent.OnNavigateBackButton) },
            title = stringResource(ApiR.string.accounts),
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Text(
            text = stringResource(ApiR.string.account_statement_header),
            style = h3HeadlineMediumTextStyle,
            modifier = Modifier.padding(vertical = 24.dp)
        )

        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(neutralWhite)
                .padding(16.dp)
        ) {

            when (val state = uiState.accountState) {
                is AccountUiState.Loading -> {
                    EFMyAccountDetailsPlaceholder()

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = accentYellowPrimary,
                            trackColor = accentGrayTetriary,
                        )
                    }
                }

                is AccountUiState.Success -> {
                    SetSuccessContent(state, uiState, eventEmitter)
                }

                is AccountUiState.Error -> {
                    EFMyAccountDetailsPlaceholder()
                }
            }
        }

        if (uiState.isShowErrorDialog) {
            NetworkErrorDialog(
                onCloseDialog = { eventEmitter.invoke(AccountStatementEvent.OnDismissErrorDialog) }
            )
        }

        if (uiState.isShowActivatedDialog) {
            EFNotificationDialog(
                titleText = stringResource(ApiR.string.account_statement_activated_dialog_title),
                bodyText = stringResource(ApiR.string.account_statement_activated_dialog_body),
                buttonText = stringResource(R.string.ok),
                onCloseDialog = { eventEmitter.invoke(AccountStatementEvent.OnCloseActivatedDialog) },
            )
        }

        if (uiState.isShowDeactivatedDialog) {
            EFNotificationDialog(
                titleText = stringResource(ApiR.string.account_statement_deactivated_dialog_title),
                bodyText = stringResource(ApiR.string.account_statement_deactivated_dialog_body),
                buttonText = stringResource(R.string.ok),
                onCloseDialog = { eventEmitter.invoke(AccountStatementEvent.OnCloseDeactivatedDialog) },
            )
        }
    }
}

@Composable
private fun SetSuccessContent(
    state: AccountUiState.Success,
    uiState: AccountStatementState,
    eventEmitter: (AccountStatementEvent) -> Unit
) {
    EFMyAccountDetails(account = state.account)

    Spacer(modifier = Modifier.height(16.dp))

    MonthlyStatementComponent(
        isChecked = uiState.isChecked,
        onToggle = { eventEmitter(AccountStatementEvent.OnToggle(it, state.account)) }
    )

    Spacer(modifier = Modifier.height(16.dp))

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(neutralWhite)
    ) {
        NavigationItem(
            title = stringResource(ApiR.string.account_statement_generate_statement_navigation_item),
            onItemClick = { eventEmitter.invoke(AccountStatementEvent.OnGenerateNewStatementClick) }
        )
    }
}

@Composable
@Preview(backgroundColor = 0xFFF7F7F7, showBackground = true)
private fun AccountStatementPreview() {
    AccountStatementContent(
        uiState = AccountStatementState(),
        eventEmitter = { }
    )
}
