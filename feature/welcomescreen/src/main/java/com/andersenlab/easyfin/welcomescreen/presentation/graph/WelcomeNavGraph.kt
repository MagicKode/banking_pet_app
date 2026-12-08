package com.andersenlab.easyfin.welcomescreen.presentation.graph

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.andersenlab.easyfin.core_navigation.screens.AuthorizationScreens
import com.andersenlab.easyfin.core_navigation.screens.ProfileScreens
import com.andersenlab.easyfin.core_navigation.screens.WelcomeScreens
import com.andersenlab.easyfin.welcomescreen.presentation.WelcomeScreen

fun NavGraphBuilder.welcomeNavGraph(navController: NavController) {
    composable<WelcomeScreens.Welcome> {
        WelcomeScreen(
            onLoginClick = { navController.navigate(AuthorizationScreens.Login) },
//            onSignUpClick = { navController.navigate(AuthorizationScreens.SignUpGraph) },
            onSignUpClick = { navController.navigate(ProfileScreens.EditPersonalInfo) },
        )
    }
}
