package com.andersenlab.easyfin.account.impl.presentation.graph

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.andersenlab.easyfin.account.impl.presentation.accountFilter.AccountFilterScreen
import com.andersenlab.easyfin.account.impl.presentation.accountstatement.AccountStatementScreen
import com.andersenlab.easyfin.account.impl.presentation.createaccount.chooseaccounttype.ChooseAccountTypeScreen
import com.andersenlab.easyfin.account.impl.presentation.createaccount.confirmaccountcreation.ConfirmAccountCreationScreen
import com.andersenlab.easyfin.account.impl.presentation.createaccount.selectaccountcurrency.SelectAccountCurrencyScreen
import com.andersenlab.easyfin.account.impl.presentation.newstatement.NewAccountStatementScreen
import com.andersenlab.easyfin.account.impl.presentation.search.AccountStatementSearchScreen
import com.andersenlab.easyfin.core_navigation.screens.AccountScreens
import com.andersenlab.easyfin.core_navigation.screens.AuthorizationScreens
import com.andersenlab.easyfin.core_navigation.screens.DashboardScreens
import com.andersenlab.easyfin.core_navigation.screens.WelcomeScreens

fun NavGraphBuilder.accountNavGraph(navController: NavController) {

    composable<AccountScreens.ChooseAccountType> {
        ChooseAccountTypeScreen(
            navigateBack = { navController.navigateUp() },
            navigateToSelectCurrency = { navController.navigate(AccountScreens.SelectAccountCurrency) },
            navigateToConfirmCreation = { navController.navigate(AccountScreens.ConfirmAccountCreation) }
        )
    }
    composable<AccountScreens.SelectAccountCurrency> {
        SelectAccountCurrencyScreen(
            onNavigateBackButtonClick = { navController.popBackStack() },
            onContinueButtonClick = { navController.navigate(AccountScreens.ConfirmAccountCreation) }
        )
    }
    composable<AccountScreens.ConfirmAccountCreation> {
        ConfirmAccountCreationScreen(
            navigateToPreviousScreen = { navController.popBackStack() },
            onSuccessDialogClick = { accountNumber ->
                navController.currentBackStackEntry
                    ?.savedStateHandle
                    ?.set("account_details_account_number", accountNumber)
                navController.navigate(DashboardScreens.Dashboard) {
                    popUpTo(WelcomeScreens.Welcome) { inclusive = true }
                }
            },
            navigateToPrivacyPolicy = { navController.navigate(AuthorizationScreens.PrivacyPolicy) },
            navigateToMain = {
                navController.navigate(DashboardScreens.Dashboard) {
                    popUpTo(WelcomeScreens.Welcome) { inclusive = true }
                }
            },
        )
    }

    composable<AccountScreens.AccountStatement> { backStackEntry ->
        val navArguments = backStackEntry.toRoute<AccountScreens.AccountStatement>()
        AccountStatementScreen(
            accountNumber = navArguments.accountNumber,
            navigateBack = { navController.popBackStack() },
            navigateToGenerateNewStatement = { navController.navigate(AccountScreens.NewStatement) },
        )
    }
    composable<AccountScreens.NewStatement> {
        NewAccountStatementScreen(
            navigateBack = { navController.popBackStack() },
            navigateOnFilter = { navController.navigate(AccountScreens.AccountFilter) },
        )
    }
    composable<AccountScreens.Search> {
        AccountStatementSearchScreen(
            onNavigateBack = { navController.popBackStack() },
        )
    }

    composable<AccountScreens.AccountFilter> {
        AccountFilterScreen(
            navigateBack = { navController.popBackStack() },
            navigateToSearchScreen = {
                navController.navigate(AccountScreens.Search)
            }
        )
    }
}
