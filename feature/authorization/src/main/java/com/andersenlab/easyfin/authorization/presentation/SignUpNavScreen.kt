package com.andersenlab.easyfin.authorization.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.andersenlab.easyfin.authorization.presentation.idinformation.CountryViewModel
import com.andersenlab.easyfin.authorization.presentation.viewmodel.SignUpViewModel
import com.andersenlab.easyfin.core.domain.model.OtpPayload

@Composable
fun SignUpNavScreen(
    startDestination: String,
    otpPayload: OtpPayload? = null,
    globalNavController: NavController,
    onNavigateToOtp: (pesel: String, email: String) -> Unit,
    onBackToWelcome: () -> Unit,
) {
    val countryViewModel: CountryViewModel = hiltViewModel()

    LaunchedEffect(Unit) {
        countryViewModel.clearCache()
        countryViewModel.fetchCountries()
    }

    val viewModel: SignUpViewModel = hiltViewModel()
    val navController = rememberNavController()

    /*LaunchedEffect(otpPayload != null) {
        viewModel.navigateToRoute(SignUpNavRoutes.PASSWORD_SCREEN.name)
    }

    NavHost(
        navController = navController,
        startDestination = remember { startDestination }
    ) {
        composable(SignUpNavRoutes.USER_INFORMATION_SCREEN.name) {
            SignUpScreen(
                viewModel = viewModel,
                onClickBack = onBackToWelcome,
                onContinue = { navController.navigate(SignUpNavRoutes.RESIDENTIAL_ADDRESS_SCREEN.name) },
                onPrivacyClicked = { navController.navigate(SignUpNavRoutes.PRIVACY_POLICY_SCREEN.name) }
            )
        }

        composable(SignUpNavRoutes.RESIDENTIAL_ADDRESS_SCREEN.name) {
            ResidentialAddressScreen(
                onUpdateUserData = { data -> viewModel.updateUserData(data) },
                onClickBack = { navController.navigateUp() },
                onContinue = { navController.navigate(SignUpNavRoutes.ID_INFORMATION_SCREEN.name) }
            )
        }

        composable(SignUpNavRoutes.ID_INFORMATION_SCREEN.name) {
            IDInformationScreen(
                onUpdateUserData = { data -> viewModel.updateUserData(data) },
                onClickBack = { navController.navigateUp() },
                onContinue = { navController.navigate(SignUpNavRoutes.ID_DOCUMENT_VERIFICATION_SCREEN.name) }
            )
        }

        composable(SignUpNavRoutes.ID_DOCUMENT_VERIFICATION_SCREEN.name) {
            globalNavController.navigate(AuthorizationScreens.Camera)
        }

        composable(SignUpNavRoutes.PHONE_NUMBER_SCREEN.name) {
            PhoneNumberScreen(
                onUpdateUserData = { data -> viewModel.updateUserData(data) },
                onClickBack = { navController.navigateUp() },
                onContinue = { navController.navigate(SignUpNavRoutes.EMAIL_SCREEN.name) }
            )
        }

        composable(SignUpNavRoutes.EMAIL_SCREEN.name) {
            EmailScreen(
                onUpdateUserData = { data -> viewModel.updateUserData(data) },
                onUpdateLocalUserData = { viewModel.getUserData() },
                onClickBack = { navController.navigateUp() },
                onContinue = { email -> onNavigateToOtp(viewModel.state.value.user.pesel, email) }
            )
        }

        composable(SignUpNavRoutes.PASSWORD_SCREEN.name) {
            PasswordScreen(
                onClickBack = { globalNavController.navigateUp() },
                onUpdateLocalUserData = { viewModel.getUserData() },
                onContinue = { globalNavController.navigate(AuthorizationScreens.Login) },
                onUpdateUserData = { data -> viewModel.updateUserData(data) },
            )
        }

        composable(SignUpNavRoutes.PRIVACY_POLICY_SCREEN.name) {
            PrivacyPolicyScreen(
                onClickBack = { navController.navigateUp() },
                onAccept = {
                    navController.popBackStack(SignUpNavRoutes.USER_INFORMATION_SCREEN.name, false)
                    viewModel.onPrivacyUpdated()
                }
            )
        }
    }*/
}
