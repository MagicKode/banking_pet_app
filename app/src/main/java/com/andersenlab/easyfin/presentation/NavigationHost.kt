package com.andersenlab.easyfin.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.andersenlab.easyfin.account.impl.presentation.graph.accountNavGraph
import com.andersenlab.easyfin.core_navigation.screens.WelcomeScreens
import com.andersenlab.easyfin.presentation.graph.authorizationNavGraph
import com.andersenlab.easyfin.logout.presentation.graph.logoutNavGraph
import com.andersenlab.easyfin.mainpage.presentation.graph.dashboardNavGraph
import com.andersenlab.easyfin.otp.presentation.graph.otpNavGraph
import com.andersenlab.easyfin.welcomescreen.presentation.graph.welcomeNavGraph
import com.andersenlab.easyfin.profile.impl.presentation.graph.profileNavGraph

@Composable
fun NavigationHost(navController: NavHostController = rememberNavController()) {

    NavHost(navController = navController, startDestination = WelcomeScreens.Welcome) {
        // please use alphabetical order
        authorizationNavGraph(navController = navController)
        accountNavGraph(navController = navController)
        dashboardNavGraph(navController = navController)
        logoutNavGraph(navController = navController)
        otpNavGraph(navController = navController)
        profileNavGraph(navController = navController)
        welcomeNavGraph(navController = navController)
    }
}
