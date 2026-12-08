package com.andersenlab.easyfin.mainpage.presentation.dashboard

import ObserveEffects
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.andersenlab.easyfin.core_navigation.screens.DashboardScreens
import com.andersenlab.easyfin.core_navigation.screens.ProductsNavGraphScreens
import com.andersenlab.easyfin.mainpage.presentation.history.HistoryScreen
import com.andersenlab.easyfin.mainpage.presentation.mainpage.ui.MainPageScreen
import com.andersenlab.easyfin.mainpage.presentation.more.MoreScreen
import com.andersenlab.easyfin.mainpage.presentation.transactions.TransactionsScreen
import com.andersenlab.easyfin.products.impl.presentation.graph.productsScreenNavGraph

@Composable
internal fun DashboardScreen(
    globalNavController: NavController,
    navigateToChooseAccountType: () -> Unit,
    navigateToLogoutScreen: () -> Unit,
    navigateToAccountStatement: (String) -> Unit,
    navigateToProfileScreen: () -> Unit,
) {
    val viewModel: DashboardViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            is DashboardEffect.NavigateToChooseAccountType -> navigateToChooseAccountType()
            is DashboardEffect.NavigateToLogoutScreen -> navigateToLogoutScreen()
            is DashboardEffect.NavigateToAccountStatement -> navigateToAccountStatement(effect.accountNumber)
            is DashboardEffect.NavigateToProfileScreen -> navigateToProfileScreen()
        }
    }

    DashboardContent(
        globalNavController = globalNavController,
        uiState = uiState,
        eventEmitter = viewModel::handleEvent,
    )
}

@Composable
private fun DashboardContent(
    globalNavController: NavController,
    uiState: DashboardState,
    eventEmitter: (DashboardEvent) -> Unit,
) {

    val localNavController = rememberNavController()

    val savedStateHandle = globalNavController.previousBackStackEntry?.savedStateHandle

    LaunchedEffect(Unit) {
        val accountNumber = savedStateHandle?.get<String>("account_details_account_number")
        if (!accountNumber.isNullOrBlank()) {
            localNavController.navigate(ProductsNavGraphScreens.AccountDetails(accountNumber))
            savedStateHandle.remove<String>("account_details_account_number")
        }
    }

    Scaffold(
        bottomBar = { DashboardNavBar(navController = localNavController) }
    ) { innerPadding ->
        NavHost(
            navController = localNavController,
            startDestination = DashboardScreens.MainPage,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<DashboardScreens.Transactions> {
                TransactionsScreen()
            }

            productsScreenNavGraph(
                localNavController = localNavController,
                navigateToChooseAccountType = { eventEmitter.invoke(DashboardEvent.NavigateToChooseAccountType) },
                navigateToAccountStatement = { accountNumber ->
                    eventEmitter.invoke(DashboardEvent.NavigateToAccountStatement(accountNumber = accountNumber))
                },
                navigateToLogoutScreen = { eventEmitter.invoke(DashboardEvent.NavigateToLogoutScreen) }
            )

            composable<DashboardScreens.MainPage> {
                MainPageScreen(
                    onLogout = { eventEmitter.invoke(DashboardEvent.NavigateToLogoutScreen) },
                    onNotificationClick = {},
                    onChatClick = {},
                    onCreateAccountClick = { eventEmitter.invoke(DashboardEvent.NavigateToChooseAccountType) },
                    onSeeAllTemplatesClick = {},
                    onAccountClick = { accountNumber ->
                        localNavController.navigate(ProductsNavGraphScreens.AccountDetails(accountNumber))
                    },
                    onProfileClick = { eventEmitter.invoke(DashboardEvent.NavigateToProfileScreen) }
                )
            }
            composable<DashboardScreens.History> {
                HistoryScreen()
            }
            composable<DashboardScreens.More> {
                MoreScreen()
            }
        }
    }
}
