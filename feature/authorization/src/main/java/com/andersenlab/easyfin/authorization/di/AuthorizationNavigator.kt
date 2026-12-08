package com.andersenlab.easyfin.authorization.di

import android.os.Bundle
import androidx.lifecycle.LifecycleOwner
import androidx.navigation.NavController
import com.andersenlab.easyfin.core.domain.model.OtpPayload

interface AuthorizationNavigator {
    fun openOtp(
        navController: NavController,
        lifecycleOwner: LifecycleOwner,
        bundle: Bundle,
        onResult: (OtpPayload) -> Unit
    )
    fun navigateToMainpage(navController: NavController)
    fun navigateToCamera(navController: NavController)
}
