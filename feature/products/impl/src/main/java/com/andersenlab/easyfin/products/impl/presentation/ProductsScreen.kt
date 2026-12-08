package com.andersenlab.easyfin.products.impl.presentation

import ObserveEffects
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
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
import com.andersenlab.easyfin.account.api.presentation.AccountsListViewType
import com.andersenlab.easyfin.account.api.presentation.EFMyAccountsPager
import com.andersenlab.easyfin.core.domain.model.LoadingState
import com.andersenlab.easyfin.products.impl.R
import com.andersenlab.easyfin.uikit.systemelements.NetworkErrorDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemLink
import com.andersenlab.easyfin.uikit.theme.body2TextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle

@Composable
internal fun ProductsScreen(
    navigateToAccountCreation: () -> Unit,
    navigateToAccountDetails: (String) -> Unit,
    navigateToLoginScreen: () -> Unit,
) {
    val viewModel: ProductsScreenViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            is ProductsScreenEffect.NavigateToCreateAccountScreen -> navigateToAccountCreation()
            is ProductsScreenEffect.NavigateToAccountDetailsScreen -> navigateToAccountDetails(effect.accountNumber)
            is ProductsScreenEffect.NavigateToLoginScreen -> navigateToLoginScreen()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.handleEvent(ProductsScreenEvent.OnLoadAccounts)
    }

    ProductsContent(
        uiState = uiState,
        eventEmitter = viewModel::handleEvent
    )
}

@Composable
private fun ProductsContent(
    uiState: ProductsScreenState,
    eventEmitter: (ProductsScreenEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainPageBackground)
    ) {
        Box {
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(accentGrayLight)
                    .align(Alignment.BottomCenter)
            )
            Column(
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Text(
                    text = stringResource(R.string.products_screen_header),
                    style = h3HeadlineMediumTextStyle,
                    modifier = Modifier.padding(top = 16.dp)
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(top = 24.dp)
                ) {
                    uiState.tabs.forEachIndexed { index, tab ->
                        Box(
                            modifier = Modifier
                                .width(IntrinsicSize.Min)
                                .clickable { eventEmitter.invoke(ProductsScreenEvent.OnProductsNavTabClick(index)) },
                        ) {
                            Text(
                                text = stringResource(tab.titleRes),
                                style = body2TextStyle,
                                modifier = Modifier
                                    .padding(8.dp),
                            )
                            if (index == uiState.selectedTabIndex) {
                                Spacer(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(2.dp)
                                        .background(systemLink)
                                        .align(Alignment.BottomCenter)
                                )
                            }
                        }
                    }
                }
            }
        }
        Box(
            modifier = Modifier.padding(start = 16.dp, top = 24.dp, end = 16.dp)
        ) {
            when (uiState.selectedTabIndex) {
                0 -> when (uiState.loadingState) {
                    LoadingState.Loading -> {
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
                    LoadingState.OnError -> {
                        NetworkErrorDialog { eventEmitter.invoke(ProductsScreenEvent.OnDismissErrorDialog) }
                    }
                    LoadingState.OnSuccess -> {
                        EFMyAccountsPager(
                            title = stringResource(R.string.products_screen_my_account_title),
                            clickableText = stringResource(R.string.products_screen_clickable_text),
                            accountsListViewType = AccountsListViewType.EXPANDED_IN_COLUMN,
                            accounts = uiState.accounts,
                            onClickableTextClick = { eventEmitter.invoke(ProductsScreenEvent.OnCreateAccountClick) },
                            onAccountCardClick = { accountNumber ->
                                eventEmitter.invoke(
                                    ProductsScreenEvent.OnAccountCardClick(accountNumber = accountNumber)
                                )
                            }
                        )
                    }
                }

                else -> {
                    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
                        Text(text = stringResource(R.string.page_in_development))
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun ProductsScreenPreview() {
    ProductsScreen(
        navigateToAccountCreation = {},
        navigateToAccountDetails = {},
        navigateToLoginScreen = {},
    )
}
