package com.andersenlab.easyfin.logout.di

import androidx.navigation.NavController

interface LogoutNavigator {
    fun navigateFromLogoutToWelcome(navController: NavController)
}
