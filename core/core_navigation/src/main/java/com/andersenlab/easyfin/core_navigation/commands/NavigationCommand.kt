package com.andersenlab.easyfin.core_navigation.commands

import android.os.Bundle
import androidx.annotation.IdRes
import androidx.navigation.NavOptions
import com.andersenlab.easyfin.core_navigation.deeplinks.InternalDeepLink

sealed class NavigationCommand {

    data class ToDirection(
        @IdRes val id: Int,
        val args: Bundle? = null,
        val navOptions: NavOptions? = null,
    ) : NavigationCommand()

    data object Back : NavigationCommand()

    data class BackTo(
        @IdRes val destinationId: Int,
        val inclusive: Boolean,
    ) : NavigationCommand()

    data class ToInternalDeepLink(val deepLink: InternalDeepLink) : NavigationCommand()
}
