package com.andersenlab.easyfin.presentation.graph

import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.toRoute
import com.andersenlab.easyfin.authorization.presentation.CameraNavScreen
import com.andersenlab.easyfin.authorization.presentation.compose.LogInScreen
import com.andersenlab.easyfin.authorization.presentation.compose.SignUpScreen
import com.andersenlab.easyfin.authorization.presentation.email.ui.EmailScreen
import com.andersenlab.easyfin.authorization.presentation.firstlogin.screens.FirstLoginNavScreen
import com.andersenlab.easyfin.authorization.presentation.idinformation.ui.IDInformationScreen
import com.andersenlab.easyfin.authorization.presentation.phonenumber.ui.PhoneNumberScreen
import com.andersenlab.easyfin.authorization.presentation.privacypolicy.ui.compose.PrivacyPolicyScreen
import com.andersenlab.easyfin.authorization.presentation.residentialaddress.ui.ResidentialAddressScreen
import com.andersenlab.easyfin.authorization.presentation.setpasscode.firstpasscode.FirstPasscodeScreen
import com.andersenlab.easyfin.authorization.presentation.setpasscode.repeatpasscode.RepeatPasscodeScreen
import com.andersenlab.easyfin.authorization.presentation.setpassword.ui.compose.PasswordScreen
import com.andersenlab.easyfin.authorization.presentation.successsignup.SuccessSignUpScreen
import com.andersenlab.easyfin.authorization.presentation.viewmodel.SignUpViewModel
import com.andersenlab.easyfin.core.domain.model.FeatureType
import com.andersenlab.easyfin.core.domain.model.OtpPayload
import com.andersenlab.easyfin.core_navigation.extensions.sharedViewModel
import com.andersenlab.easyfin.core_navigation.screens.AuthorizationScreens
import com.andersenlab.easyfin.core_navigation.screens.DashboardScreens
import com.andersenlab.easyfin.core_navigation.screens.OtpScreens
import com.andersenlab.easyfin.core_navigation.screens.WelcomeScreens
import com.andersenlab.easyfin.reset_password.presentation.ResetPasswordNavScreen

fun NavGraphBuilder.authorizationNavGraph(navController: NavController) {
    composable<AuthorizationScreens.Login> {
        LogInScreen(
            onReset = { navController.navigate(AuthorizationScreens.ResetPassword) },
            navigateToMainPage = { navController.navigate(DashboardScreens.Dashboard) },
            onBackToWelcome = { navController.navigateToWelcome() }
        )
    }

    composable<AuthorizationScreens.ResetPassword> {
        val otpPayload = navController.currentBackStackEntry
            ?.savedStateHandle
            ?.getLiveData<OtpPayload>(key = OtpPayload::class.java.simpleName)
            ?.observeAsState()

        ResetPasswordNavScreen(
            otpPayload = otpPayload?.value,
            onPasswordReset = { navController.popBackStack() },
            onNavigateToOtp = {
                navController.navigate(
                    OtpScreens.Otp(pesel = it, featureType = FeatureType.RESET_PASSWORD)
                )
            }
        )
    }

    // TODO delete this part in future
    /*// Sign Up
    composable<AuthorizationScreens.SignUp> {
        val otpPayload = navController.currentBackStackEntry
            ?.savedStateHandle
            ?.getLiveData<OtpPayload>(key = OtpPayload::class.java.simpleName)
            ?.observeAsState()

        val screenData: AuthorizationScreens.SignUp = it.toRoute<AuthorizationScreens.SignUp>()
        val startDestination = remember { screenData.startDestination ?: "SignUpNavRoutes.USER_INFORMATION_SCREEN.name" }
        SignUpNavScreen(
            otpPayload = otpPayload?.value,
            startDestination = startDestination,
            globalNavController = navController,
            onNavigateToOtp = { pesel, email ->
                navController.navigate(
                    OtpScreens.Otp(pesel = pesel, featureType = FeatureType.SIGNUP, email = screenData.email)
                )
            },
            onBackToWelcome = { navController.navigateToWelcome() }
        )
    }*/

    /*// Camera
    composable<AuthorizationScreens.Camera> {
        CameraNavScreen(
            globalNavController = navController,
            // doesn't work, doesn't fall back into the nested SigUp graph
            onClickBack = { navController.popBackStack() }
        )
    }*/

    // FirstEntrance
    // Old implementation should be refactor in future or delete
    composable<AuthorizationScreens.FirstEntrance> {
        val otpPayload = navController.currentBackStackEntry
            ?.savedStateHandle
            ?.getLiveData<OtpPayload>(key = OtpPayload::class.java.simpleName)
            ?.observeAsState()

        FirstLoginNavScreen(
            onNavigateOtp = {
                // Old implementation should be refactor in future
                /*componentStore.component.navigator.openOtp(
                    navController,
                    lifecycleOwner = this@FirstEntranceFragment,
                    bundle = Bundle(),
                    onResult = {
                            viewModel.navigateToRoute(FirstLoginNavRoutes.PASSWORD.name)
                    },
                )*/
            },
            onBack = { navController.navigateUp() }
        )
    }
    navigation<AuthorizationScreens.SignUpGraph>(startDestination = AuthorizationScreens.UserInformation) {
        composable<AuthorizationScreens.UserInformation> {
            val viewModel: SignUpViewModel = it.sharedViewModel(navController = navController)
            SignUpScreen(
                viewModel = viewModel,
                onClickBack = { navController.popBackStack() },
                onContinue = { navController.navigate(AuthorizationScreens.ResidentialAddress) },
                onPrivacyClicked = { navController.navigate(AuthorizationScreens.PrivacyPolicy) }
            )
        }

        composable<AuthorizationScreens.ResidentialAddress> {
            val viewModel: SignUpViewModel = it.sharedViewModel(navController = navController)
            ResidentialAddressScreen(
                onClickBack = { navController.navigateUp() },
                onContinue = { navController.navigate(AuthorizationScreens.IDInformation) }
            )
        }

        composable<AuthorizationScreens.IDInformation> {
            val viewModel: SignUpViewModel = it.sharedViewModel(navController = navController)
            IDInformationScreen(
                onClickBack = { navController.navigateUp() },
                onContinue = { navController.navigate(AuthorizationScreens.Camera) }
            )
        }

        // Camera
        composable<AuthorizationScreens.Camera> {
            CameraNavScreen(
                onClickBack = { navController.popBackStack() },
                onNavigateToPhone = { navController.navigate(AuthorizationScreens.PhoneNumber) }
            )
        }

        composable<AuthorizationScreens.PhoneNumber> {
            val viewModel: SignUpViewModel = it.sharedViewModel(navController = navController)
            PhoneNumberScreen(
                onClickBack = { navController.navigateUp() },
                onContinue = { navController.navigate(AuthorizationScreens.Email) }
            )
        }

        composable<AuthorizationScreens.Email> {
            val viewModel: SignUpViewModel = it.sharedViewModel(navController = navController)
            EmailScreen(
                onClickBack = { navController.navigateUp() },
                onContinue = {
                    navController.navigate(
                        OtpScreens.Otp(featureType = FeatureType.SIGNUP)
                    )
                }
            )
        }

        composable<AuthorizationScreens.Password> {
            val viewModel: SignUpViewModel = it.sharedViewModel(navController = navController)
            PasswordScreen(
                onClickBack = { navController.navigateUp() },
                onContinue = { navController.navigate(AuthorizationScreens.FirstPasscode) },
            )
        }

        composable<AuthorizationScreens.PrivacyPolicy> {
            val viewModel: SignUpViewModel = it.sharedViewModel(navController = navController)
            PrivacyPolicyScreen(
                onClickBack = { navController.navigateUp() },
                onAccept = {
                    viewModel.onPrivacyUpdated()
                    navController.popBackStack()
                }
            )
        }
    }

    composable<AuthorizationScreens.FirstPasscode> {
        FirstPasscodeScreen(
            navigateToPreviousScreen = { navController.popBackStack() },
            navigateToRepeatPasscodeScreen = { firstPasscode ->
                navController.navigate(AuthorizationScreens.RepeatPasscode(firstPasscode = firstPasscode))
            },
        )
    }

    composable<AuthorizationScreens.RepeatPasscode> { backStackEntry ->
        val navArguments = backStackEntry.toRoute<AuthorizationScreens.RepeatPasscode>()
        RepeatPasscodeScreen(
            firstPasscode = navArguments.firstPasscode,
            navigateToPreviousScreen = { navController.popBackStack() },
            navigateToSuccessSignUpScreen = { navController.navigate(AuthorizationScreens.SuccessSignUp) }
        )
    }

    composable<AuthorizationScreens.SuccessSignUp> {
        SuccessSignUpScreen(
            navigateToLoginScreen = {
                navController.navigate(AuthorizationScreens.Login) {
                    popUpTo(WelcomeScreens.Welcome)
                }
            }
        )
    }
}

private fun NavController.navigateToWelcome() {
    this.navigate(WelcomeScreens.Welcome) {
        popUpTo(this@navigateToWelcome.graph.startDestinationId) {
            inclusive = true
        }
    }
}
