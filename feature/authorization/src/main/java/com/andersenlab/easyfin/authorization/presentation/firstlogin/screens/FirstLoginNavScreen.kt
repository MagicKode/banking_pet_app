package com.andersenlab.easyfin.authorization.presentation.firstlogin.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.andersenlab.easyfin.authorization.presentation.firstlogin.routes.FirstLoginNavRoutes
import com.andersenlab.easyfin.authorization.presentation.firstlogin.viewmodels.FirstLogInViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun FirstLoginNavScreen(
    onNavigateOtp: () -> Unit,
    onBack: () -> Unit,
) {

    val viewModel: FirstLogInViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    val navController = rememberNavController()

    LaunchedEffect(viewModel.navMessages) {
        viewModel.navMessages.collectLatest { navRoute ->
            if (navController.currentBackStackEntry?.destination?.route != navRoute) {
                navController.navigate(navRoute)
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = FirstLoginNavRoutes.FIRST_ENTRANCE.name
    ) {

        composable(FirstLoginNavRoutes.FIRST_ENTRANCE.name) {
            FirstEntranceScreen(
                onClickBack = onBack,
                onClickConfirm = onNavigateOtp,
                onClickUpdateEmail = { navController.navigate(FirstLoginNavRoutes.UPDATE_EMAIL.name) }
            )
        }

        composable(FirstLoginNavRoutes.UPDATE_EMAIL.name) {
            UpdateEmailScreen(
                onClickBack = { navController.navigateUp() },
                onClickContinue = { navController.navigate(FirstLoginNavRoutes.FIRST_ENTRANCE.name) }
            )
        }

        composable(FirstLoginNavRoutes.PASSWORD.name) {
            PasswordScreen(
                onClickBack = { navController.navigateUp() },
                onClickContinue = { },
                events = viewModel,
                state = state,
            )
        }
    }
}
