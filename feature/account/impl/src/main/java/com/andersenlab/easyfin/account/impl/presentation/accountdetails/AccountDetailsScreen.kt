package com.andersenlab.easyfin.account.impl.presentation.accountdetails

import ObserveEffects
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.account.api.presentation.DialogWithNotification
import com.andersenlab.easyfin.account.api.presentation.EFMyAccountsPager
import com.andersenlab.easyfin.account.api.presentation.NotificationSnackbar
import com.andersenlab.easyfin.account.impl.R
import com.andersenlab.easyfin.account.impl.presentation.accountdetails.tabs.AccountDetailsScreenNavTabs
import com.andersenlab.easyfin.account.impl.presentation.accountdetails.tabs.HistoryTab
import com.andersenlab.easyfin.account.impl.presentation.accountdetails.tabs.InformationTab
import com.andersenlab.easyfin.account.impl.presentation.accountdetails.tabs.SettingsTab
import com.andersenlab.easyfin.core.domain.model.LoadingState
import com.andersenlab.easyfin.uikit.buttons.EFHeaderWithBackButton
import com.andersenlab.easyfin.uikit.systemelements.DialogWithCancelAndConfirm
import com.andersenlab.easyfin.uikit.systemelements.EFNotificationDialog
import com.andersenlab.easyfin.uikit.systemelements.NetworkErrorDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.graySelectedTab
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.grayUnselectedTab
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.transparent
import com.andersenlab.easyfin.uikit.theme.captionTextStyle
import kotlinx.coroutines.delay
import com.andersenlab.easyfin.account.api.R as ApiR
import com.andersenlab.easyfin.uikit.R as UikitR

@Composable
fun AccountDetailsScreen(
    navigateBack: () -> Unit,
    navigateToAccountStatementScreen: (String) -> Unit,
    accountNumber: String,
    navigateToMainPage: () -> Unit,
) {

    val viewModel: AccountDetailsViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        if (accountNumber.isNotEmpty()) {
            viewModel.handleEvent(AccountDetailsEvent.OnLoadAccounts(accountNumber))
        }
    }

    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            AccountDetailsEffect.OnNavigateBackButton -> navigateBack()

            is AccountDetailsEffect.NavigateToAccountStatementScreen ->
                navigateToAccountStatementScreen(accountNumber)

            AccountDetailsEffect.NavigateToMainPageScreen -> navigateToMainPage()
        }
    }

    AccountDetailsContent(uiState = uiState, eventEmitter = viewModel::handleEvent, accountNumber = accountNumber)
}

@Composable
private fun AccountDetailsContent(
    uiState: AccountDetailsState,
    eventEmitter: (AccountDetailsEvent) -> Unit,
    accountNumber: String,
) {
    var snackbarMessage by remember { mutableStateOf<String?>(null) }
    var snackbarIsSuccess by remember { mutableStateOf(true) }

    LaunchedEffect(snackbarMessage) {
        if (snackbarMessage != null) {
            delay(2000)
            snackbarMessage = null
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainPageBackground)
    ) {

        EFHeaderWithBackButton(
            onClick = { eventEmitter.invoke(AccountDetailsEvent.OnNavigateBackButton) },
            title = stringResource(ApiR.string.accounts),
            modifier = Modifier.padding(vertical = 16.dp)
        )

        AccountDetailsHeader(uiState, eventEmitter)

        AccountDetailsSnackBar(uiState, eventEmitter, snackbarMessage, snackbarIsSuccess)

        AccountDetailsDialogs(uiState, eventEmitter, accountNumber)
    }
}

@Composable
private fun AccountDetailsHeader(
    uiState: AccountDetailsState,
    eventEmitter: (AccountDetailsEvent) -> Unit,
) {
    when (uiState.loadingState) {

        is LoadingState.OnSuccess -> {
            EFMyAccountsPager(
                title = stringResource(ApiR.string.my_account),
                clickableText = stringResource(ApiR.string.issue_a_card),
                accounts = uiState.accountWithCards,
                onClickableTextClick = {},
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        is LoadingState.Loading -> {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = accentYellowPrimary,
                    trackColor = accentGrayTetriary,
                )
            }
        }

        is LoadingState.OnError -> {
            NetworkErrorDialog(
                onCloseDialog = { eventEmitter.invoke(AccountDetailsEvent.OnCloseErrorDialog) }
            )
        }
    }
}

@Composable
private fun AccountDetailsSnackBar(
    uiState: AccountDetailsState,
    eventEmitter: (AccountDetailsEvent) -> Unit,
    snackbarMessage: String?,
    snackbarIsSuccess: Boolean
) {
    var snackbarMessage1 = snackbarMessage
    var snackbarIsSuccess1 = snackbarIsSuccess
    Box {
        AccountTabs(
            uiState = uiState,
            onClickTab = { index ->
                eventEmitter.invoke(AccountDetailsEvent.OnClickTab(index))
            },
            eventEmitter = eventEmitter,
            showSnackbar = { message, isSuccess ->
                snackbarMessage1 = message
                snackbarIsSuccess1 = isSuccess
            }
        )

        snackbarMessage1?.let {
            NotificationSnackbar(
                message = it,
                isSuccess = snackbarIsSuccess1,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
            )
        }
    }
}

@Composable
private fun AccountDetailsDialogs(
    uiState: AccountDetailsState,
    eventEmitter: (AccountDetailsEvent) -> Unit,
    accountNumber: String
) {
    if (uiState.isMakeAccountMajorDialogActive) {
        DialogWithCancelAndConfirm(
            titleText = stringResource(R.string.account_details_make_account_major_dialog_header),
            bodyText = stringResource(R.string.account_details_make_account_major_dialog_body),
            onCloseDialog = { eventEmitter.invoke(AccountDetailsEvent.ToggleMakeAccountMajorDialog) },
            onConfirmButton = {
                eventEmitter.invoke(AccountDetailsEvent.MakeAccountMajor(accountNumber = accountNumber))
            }
        )
    }
    if (uiState.isMakeAccountMajorSuccessNotificationActive) {
        DialogWithNotification(
            bodyText = stringResource(R.string.account_details_make_account_major_notification_body),
            onCloseDialog = {
                eventEmitter.invoke(AccountDetailsEvent.ToggleMakeAccountMajorNotification)
            }
        )
    }
    if (uiState.isCloseAccountDialogActive) {
        DialogWithCancelAndConfirm(
            titleText = stringResource(ApiR.string.close_an_account_title),
            bodyText = stringResource(ApiR.string.close_an_account_body_text),
            onCloseDialog = { eventEmitter.invoke(AccountDetailsEvent.OnCloseAccountDialog) },
            onConfirmButton = {
                eventEmitter.invoke(AccountDetailsEvent.OnCloseAccountDialog)
                eventEmitter.invoke(AccountDetailsEvent.OnConfirmCloseAccountDialog(accountNumber))
            }
        )
    }

    if (uiState.isShowDeleteAccountProgress) {
        Dialog(onDismissRequest = { }) {
            CircularProgressIndicator(
                color = accentYellowPrimary,
                trackColor = accentGrayTetriary,
            )
        }
    }

    if (uiState.isConfirmAccountCloseDialogActive) {
        EFNotificationDialog(
            titleText = stringResource(ApiR.string.confirmation_close_an_account_title),
            bodyText = stringResource(ApiR.string.confirmation_close_an_account_body_text),
            buttonText = stringResource(UikitR.string.ok),
            onCloseDialog = { eventEmitter.invoke(AccountDetailsEvent.OnCloseConfirmDialog) },
            spacerSize = 24.dp
        )
    }
}

@Composable
private fun AccountTabs(
    uiState: AccountDetailsState,
    eventEmitter: (AccountDetailsEvent) -> Unit,
    onClickTab: (Int) -> Unit,
    showSnackbar: (String, Boolean) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainPageBackground)
    ) {

        Row(
            modifier = Modifier
                .padding(16.dp)
                .background(
                    color = mainPageBackground,
                    shape = RoundedCornerShape(50)
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            uiState.tabs.forEachIndexed { index, tab ->
                val isSelected = uiState.selectedTabIndex == index

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(32.dp)
                        .background(
                            color = if (isSelected) neutralWhite else transparent,
                            shape = RoundedCornerShape(50)
                        )
                        .clickable { onClickTab(index) }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(tab.titleResId),
                        color = if (isSelected) graySelectedTab else grayUnselectedTab,
                        style = captionTextStyle
                    )
                }
            }
        }

        if (uiState.loadingState is LoadingState.OnSuccess) {
            AccountDetailsTabsContent(uiState, showSnackbar, eventEmitter)
        }
    }
}

@Composable
private fun AccountDetailsTabsContent(
    uiState: AccountDetailsState,
    showSnackbar: (String, Boolean) -> Unit,
    eventEmitter: (AccountDetailsEvent) -> Unit
) {
    when (uiState.tabs[uiState.selectedTabIndex]) {
        AccountDetailsScreenNavTabs.INFORMATION -> {

            InformationTab(
                account = uiState.accountWithCards.keys.first(),
                showSnackbar = showSnackbar
            )
        }

        AccountDetailsScreenNavTabs.HISTORY -> {
            HistoryTab(transactionItems = uiState.transactions)
        }

        AccountDetailsScreenNavTabs.SETTINGS -> {
            SettingsTab(
                eventEmitter = eventEmitter,
            )
        }
    }
}

@Composable
@Preview
private fun AccountDetailsScreenPreview() {
    AccountDetailsContent(
        uiState = AccountDetailsState(),
        eventEmitter = { },
        accountNumber = ""
    )
}
