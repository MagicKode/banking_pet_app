package com.andersenlab.easyfin.core_navigation.extensions

import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import androidx.navigation.NavDeepLinkRequest
import androidx.navigation.fragment.findNavController
import com.andersenlab.easyfin.core_navigation.commands.NavigationCommand

fun Fragment.handleNavigation(navCommand: NavigationCommand) {
    when (navCommand) {
        is NavigationCommand.ToDirection -> {
            findNavController().navigate(
                resId = navCommand.id,
                args = navCommand.args,
                navOptions = navCommand.navOptions,
            )
        }

        is NavigationCommand.Back -> findNavController().navigateUp()

        is NavigationCommand.BackTo -> findNavController().popBackStack(
            destinationId = navCommand.destinationId,
            inclusive = navCommand.inclusive,
        )

        is NavigationCommand.ToInternalDeepLink -> {
            val uriString = requireContext().getString(navCommand.deepLink.resId)
            val request = NavDeepLinkRequest.Builder
                .fromUri(uriString.toUri())
                .build()
            findNavController().navigate(request)
        }
    }
}
