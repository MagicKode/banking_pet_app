package com.andersenlab.easyfin.reset_password.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.andersenlab.easyfin.core.domain.model.OtpPayload
import com.andersenlab.easyfin.reset_password.presentation.composable.NewPasswordScreen
import com.andersenlab.easyfin.reset_password.presentation.composable.PeselScreen
import com.andersenlab.easyfin.reset_password.presentation.viewmodel.ResetPasswordViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun ResetPasswordNavScreen(
    otpPayload: OtpPayload? = null,
    onPasswordReset: () -> Unit,
    onNavigateToOtp: (otp: String) -> Unit,
) {
    val navController = rememberNavController()
    val viewModel: ResetPasswordViewModel = hiltViewModel()

    LaunchedEffect(viewModel.navMessages) {
        viewModel.navMessages.collectLatest { navRoute ->
            if (navController.currentBackStackEntry?.destination?.route != navRoute) {
                navController.navigate(navRoute)
            }
        }
    }

    LaunchedEffect(otpPayload != null) {
        otpPayload?.let {
            viewModel.onPeselUpdated(otpPayload.pesel)
            viewModel.onOtpStateUpdate(otpPayload.otp)
            viewModel.navigateToRoute(ResetPasswordNavRoutes.NEW_PASSWORD_SCREEN.name)
        }
    }

    NavHost(
        navController = navController,
        startDestination = ResetPasswordNavRoutes.PESEL_SCREEN.name
    ) {
        composable(ResetPasswordNavRoutes.PESEL_SCREEN.name) {
            PeselScreen(viewModel = viewModel) {
                onNavigateToOtp(viewModel.state.value.pesel)
            }
        }

        composable(ResetPasswordNavRoutes.NEW_PASSWORD_SCREEN.name) {
            NewPasswordScreen(viewModel = viewModel) { onPasswordReset() }
        }
    }
}
