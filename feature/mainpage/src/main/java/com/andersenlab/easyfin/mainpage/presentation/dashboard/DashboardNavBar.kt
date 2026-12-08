package com.andersenlab.easyfin.mainpage.presentation.dashboard

import androidx.compose.foundation.layout.fillMaxWidth
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.BottomNavigation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.andersenlab.easyfin.uikit.other_elements.DashboardBottomNavItem
import com.andersenlab.easyfin.uikit.theme.EasyFinColors

@Composable
internal fun DashboardNavBar(navController: NavController) {

    BottomNavigation(
        backgroundColor = EasyFinColors.neutralWhite,
        modifier = Modifier.fillMaxWidth()
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination

        val menuItems = DashboardMenuItems.menuItems

        menuItems.forEach { item ->
            val selected = currentDestination?.hierarchy?.any { it.route == item.route::class.qualifiedName } == true

            DashboardBottomNavItem(
                titleResId = item.titleResId,
                iconResId = item.iconResId,
                isSelected = selected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = false
                        }
                        restoreState = false
                    }
                }
            )
        }
    }
}
