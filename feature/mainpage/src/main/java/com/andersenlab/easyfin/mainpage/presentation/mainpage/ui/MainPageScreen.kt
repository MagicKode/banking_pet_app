package com.andersenlab.easyfin.mainpage.presentation.mainpage.ui

import ObserveEffects
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.account.api.presentation.EFMyAccountsPager
import com.andersenlab.easyfin.core.domain.model.LoadingState
import com.andersenlab.easyfin.mainpage.presentation.compose.TemplatesComponent
import com.andersenlab.easyfin.mainpage.presentation.mainpage.MainPageViewModel
import com.andersenlab.easyfin.mainpage.presentation.mainpage.state.MainPageEffect
import com.andersenlab.easyfin.mainpage.presentation.mainpage.state.MainPageEvent
import com.andersenlab.easyfin.mainpage.presentation.mainpage.state.MainPageState
import com.andersenlab.easyfin.mainpage.presentation.model.TemplateItem
import com.andersenlab.easyfin.transaction.api.presentation.compose.LastTransactionsComponent
import com.andersenlab.easyfin.transaction.api.presentation.getFakeTransactions
import com.andersenlab.easyfin.uikit.other_elements.EFTopBar
import com.andersenlab.easyfin.uikit.systemelements.NetworkErrorDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground
import com.andersenlab.easyfin.account.api.R as accountR
import com.andersenlab.easyfin.uikit.R as UiKitR

private const val PAGER_STATE = 3

@Composable
internal fun MainPageScreen(
    onLogout: () -> Unit,
    onProfileClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onChatClick: () -> Unit,
    onCreateAccountClick: () -> Unit,
    onSeeAllTemplatesClick: () -> Unit,
    onAccountClick: (String) -> Unit,
) {

    val viewModel: MainPageViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.handleEvent(MainPageEvent.OnLoadAccounts)
//        viewModel.handleEvent(MainPageEvent.OnLoadExchangeRates)
    }

    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            is MainPageEffect.NavigateToNotificationScreen -> onNotificationClick()
            is MainPageEffect.NavigateToChatScreen -> onChatClick()
            is MainPageEffect.NavigateToProfileScreen -> onProfileClick()
            is MainPageEffect.NavigateToLogoutScreen -> {}
            is MainPageEffect.NavigateToCreateAccountScreen -> onCreateAccountClick()
            is MainPageEffect.NavigateToTemplatesDetailsScreen -> onSeeAllTemplatesClick()
            is MainPageEffect.NavigateToAccountDetailsScreen -> onAccountClick(effect.accountNumber)
        }
    }
    MainPageContent(uiState = uiState, eventEmitter = viewModel::handleEvent)
}

@Composable
private fun MainPageContent(
    uiState: MainPageState,
    eventEmitter: (MainPageEvent) -> Unit,
) {

    // Remove when implementing BE replacement for Templates data
    val mockTemplates = listOf(
        TemplateItem(id = 1, iconResId = UiKitR.drawable.card_transfer, label = "Grandma"),
        TemplateItem(id = 2, iconResId = UiKitR.drawable.type_phone, label = "Phone"),
        TemplateItem(id = PAGER_STATE, iconResId = UiKitR.drawable.school, label = "Education"),
        TemplateItem(id = 4, iconResId = UiKitR.drawable.percent, label = "For car"),
        TemplateItem(id = 5, iconResId = UiKitR.drawable.percent, label = "For car")
    )

    // Remove when implementing BE replacement for Informational pager data
//    val infoBanner = InformationalBanner(
//        imageRes = UiKitR.drawable.advertising_banner,
//        title = stringResource(UiKitR.string.attention_text),
//        description = stringResource(UiKitR.string.attention_description)
//    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainPageBackground)
    ) {
        EFTopBar(
            onProfileClick = { eventEmitter.invoke(MainPageEvent.OnProfileClick) },
            onNotificationClick = { eventEmitter.invoke(MainPageEvent.OnNotificationClick) },
            onChatClick = { eventEmitter.invoke(MainPageEvent.OnChatClick) }
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .padding(horizontal = 12.dp)
                .padding(top = 12.dp)
                .verticalScroll(rememberScrollState())
        ) {
            when (uiState.loadingState) {
                is LoadingState.OnError -> {
                    NetworkErrorDialog(
                        onCloseDialog = { eventEmitter.invoke(MainPageEvent.OnDismissErrorDialog) }
                    )
                }

                is LoadingState.Loading -> {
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

                is LoadingState.OnSuccess -> {
                    EFMyAccountsPager(
                        title = stringResource(accountR.string.my_accounts),
                        clickableText = stringResource(accountR.string.create_an_account),
                        accounts = uiState.accountsWithCards,
                        onClickableTextClick = { eventEmitter.invoke(MainPageEvent.OnCreateAccountClick) },
                        onAccountCardClick = { accountNumber ->
                            eventEmitter.invoke(MainPageEvent.OnAccountClick(accountNumber = accountNumber))
                        }
                    )
                }
            }

            TemplatesComponent(
                templates = mockTemplates,
                onTemplateClick = { },
                clickableText = stringResource(UiKitR.string.templates_see_all),
                onClickableTextClick = { eventEmitter.invoke(MainPageEvent.OnSeeAllTemplatesClick) }
            )

            // TODO Replace with real data when fetching data from BE
            LastTransactionsComponent(
                transactionItems = getFakeTransactions()
            )

            // Directly instructed by PO on 09.06.2025 to comment for right now
            // CurrencyExchangeRateComponent and EFInformationalPager

            /*CurrencyExchangeRateComponent(
                timestamp = System.currentTimeMillis(),
                rates = uiState.currencyRate
            )

            EFInformationalPager(
                pagerState = rememberPagerState { PAGER_STATE },
                banners = listOf(infoBanner, infoBanner, infoBanner)
            )*/
        }
    }
}

@Preview
@Composable
private fun PreviewMainPageScreen() {
    MainPageContent(
        uiState = MainPageState(),
        eventEmitter = {}
    )
}
