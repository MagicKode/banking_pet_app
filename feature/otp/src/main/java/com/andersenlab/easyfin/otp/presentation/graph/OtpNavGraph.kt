package com.andersenlab.easyfin.otp.presentation.graph

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.andersenlab.easyfin.core.domain.model.FeatureType
import com.andersenlab.easyfin.core.domain.model.OtpPayload
import com.andersenlab.easyfin.core_navigation.screens.AuthorizationScreens
import com.andersenlab.easyfin.core_navigation.screens.OtpScreens
import com.andersenlab.easyfin.otp.presentation.OTPScreen

fun NavGraphBuilder.otpNavGraph(navController: NavController) {

    composable<OtpScreens.Otp> {
        val screenData: OtpScreens.Otp = it.toRoute<OtpScreens.Otp>()
        OTPScreen(
            pesel = screenData.pesel,
            feature = screenData.featureType,
            onClickBack = { navController.navigateUp() },
            onFillOTP = { payload ->
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.set(key = OtpPayload::class.java.simpleName, payload)
                when (screenData.featureType) {
                    FeatureType.RESET_PASSWORD -> navController.navigateUp()
                    FeatureType.SIGNUP -> { navController.navigate(AuthorizationScreens.Password) }
                }
            }
        )
    }
}
