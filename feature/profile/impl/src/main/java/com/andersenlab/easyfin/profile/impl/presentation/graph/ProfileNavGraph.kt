package com.andersenlab.easyfin.profile.impl.presentation.graph

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.andersenlab.easyfin.core_navigation.screens.ProfileScreens
import com.andersenlab.easyfin.core_navigation.screens.WelcomeScreens
import com.andersenlab.easyfin.profile.impl.domain.model.MenuItem
import com.andersenlab.easyfin.profile.impl.presentation.editpersonalinfo.EditPersonalInfoScreen
import com.andersenlab.easyfin.profile.impl.presentation.personaldata.PersonalDataScreen
import com.andersenlab.easyfin.profile.impl.presentation.usermenu.UserMenuScreen

fun NavGraphBuilder.profileNavGraph(navController: NavController) {
    composable<ProfileScreens.Profile> {
        UserMenuScreen(
            navigateBack = { navController.popBackStack() },
            navigateToMenuItem = { menuItem ->
                when (menuItem) {
                    MenuItem.PERSONAL_DATA -> {
                        navController.navigate(ProfileScreens.PersonalData)
                    }

                    MenuItem.CHANGE_PASSWORD -> {
                        // TODO: Handle navigation to Change Password screen
                    }

                    MenuItem.CHANGE_PASSCODE -> {
                        // TODO: Handle navigation to Change Passcode screen
                    }

                    MenuItem.FAQ -> {
                        // TODO: Handle navigation to FAQ screen
                    }

                    MenuItem.GENERAL_INFORMATION -> {
                        // TODO: Handle navigation to General Information screen
                    }
                }
            },
            onSignOut = {
                navController.navigate(WelcomeScreens.Welcome) {
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    launchSingleTop = true
                }
            }
        )
    }
    composable<ProfileScreens.PersonalData> {
        PersonalDataScreen(
            navigateBack = { navController.popBackStack() },
            navigateToSubgroup = { subgroup ->
                // TODO: Navigate to subgroup screen
            }
        )
    }
    composable<ProfileScreens.EditPersonalInfo> {
        EditPersonalInfoScreen(
            {}
        ) { }
    }
}
