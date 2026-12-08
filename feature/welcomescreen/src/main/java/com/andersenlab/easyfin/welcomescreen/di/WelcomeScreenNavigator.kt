package com.andersenlab.easyfin.welcomescreen.di

import androidx.navigation.NavController

interface WelcomeScreenNavigator {
    fun navigateToLogin(navController: NavController)
    fun navigateFromWelcomeToSignup(navController: NavController)
    fun navigateFromWelcomeToFirstEntrance(navController: NavController)
    fun navigateToMainpage(navController: NavController)
}
