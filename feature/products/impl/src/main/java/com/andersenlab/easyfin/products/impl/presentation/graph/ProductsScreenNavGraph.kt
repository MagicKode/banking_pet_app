package com.andersenlab.easyfin.products.impl.presentation.graph

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import com.andersenlab.easyfin.account.impl.presentation.accountdetails.AccountDetailsScreen
import com.andersenlab.easyfin.core_navigation.screens.DashboardScreens
import com.andersenlab.easyfin.core_navigation.screens.ProductsNavGraphScreens
import com.andersenlab.easyfin.products.impl.presentation.ProductsScreen

fun NavGraphBuilder.productsScreenNavGraph(
    localNavController: NavController,
    navigateToChooseAccountType: () -> Unit,
    navigateToAccountStatement: (String) -> Unit,
    navigateToLogoutScreen: () -> Unit,
) {

    navigation<DashboardScreens.Products>(
        startDestination = ProductsNavGraphScreens.Products
    ) {
        composable<ProductsNavGraphScreens.Products> {
            ProductsScreen(
                navigateToAccountDetails = { accountNumber ->
                    localNavController.navigate(
                        ProductsNavGraphScreens.AccountDetails(accountNumber = accountNumber)
                    )
                },
                navigateToAccountCreation = navigateToChooseAccountType,
                navigateToLoginScreen = navigateToLogoutScreen,
            )
        }
        composable<ProductsNavGraphScreens.AccountDetails> { backStackEntry ->
            val navArguments = backStackEntry.toRoute<ProductsNavGraphScreens.AccountDetails>()
            AccountDetailsScreen(
                accountNumber = navArguments.accountNumber,
                navigateBack = { localNavController.popBackStack() },
                navigateToAccountStatementScreen = { accountNumber ->
                    navigateToAccountStatement(accountNumber)
                },
                navigateToMainPage = {
                    localNavController.navigate(DashboardScreens.MainPage) {
                        popUpTo(DashboardScreens.MainPage) { inclusive = true }
                    }
                }
            )
        }
    }
}
