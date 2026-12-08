package com.andersenlab.easyfin.core_navigation.extensions

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController

/**
 * Retrieves a ViewModel scoped to the parent navigation graph.
 * Returns a ViewModel tied to the parent graph's lifecycle.
 * Falls back to `hiltViewModel()` for the current screen if no parent exists.
 * - **Nested Navigation:** This function is designed for use within a
 *  nested navigation graph.
**/

@Composable
inline fun <reified T : ViewModel> NavBackStackEntry.sharedViewModel(navController: NavController): T {
    val navGraphRoute = destination.parent?.route ?: return hiltViewModel()
    val parentEntry = remember(this) {
        navController.getBackStackEntry(navGraphRoute)
    }
    return hiltViewModel(parentEntry)
}
