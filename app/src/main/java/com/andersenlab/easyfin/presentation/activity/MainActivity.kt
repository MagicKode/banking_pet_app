package com.andersenlab.easyfin.presentation.activity

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.andersenlab.easyfin.core.domain.SessionManager
import com.andersenlab.easyfin.core.domain.model.SessionState
import com.andersenlab.easyfin.core_navigation.screens.DashboardScreens
import com.andersenlab.easyfin.core_navigation.screens.WelcomeScreens
import com.andersenlab.easyfin.presentation.NavigationHost
import com.andersenlab.easyfin.presentation.viewmodel.MainViewModel
import com.andersenlab.easyfin.uikit.theme.EasyFinTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    @Inject
    lateinit var sessionManager: SessionManager

    private val mainViewModel by lazy {
        ViewModelProvider(
            this,
            MainViewModel.MainViewModelFactory(sessionManager)
        )[MainViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        initSplashScreen()
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            EasyFinTheme {
                Box {
                    NavigationHost(navController = navController)
                }
            }
            initializeSession(navController = navController)
        }
    }

    override fun onPause() {
        super.onPause()
        if (mainViewModel.sessionState.value is SessionState.LoggedIn) {
            autoLogoutOnInvalidSession()
        }
    }

    override fun onUserInteraction() {
        super.onUserInteraction()
        sessionManager.refreshSession()
    }

    private fun initSplashScreen() {
        installSplashScreen().apply {
            setKeepOnScreenCondition {
                mainViewModel.splashScreenState.value
            }
        }
    }

    @SuppressLint("RestrictedApi")
    private fun initializeSession(navController: NavHostController) {
        lifecycleScope.launch {
            mainViewModel.sessionState.collect { state ->
                when (state) {
                    is SessionState.LoggedIn -> {
                        Timber.tag("SessionManager").d("User is logged in. Navigating to Main Screen.")
                        navController.navigate(DashboardScreens.Dashboard) {
                            popUpTo(WelcomeScreens.Welcome) { inclusive = true }
                            launchSingleTop = true
                        }
                    }

                    is SessionState.LoggedOut -> {
                        Timber.tag("SessionManager").d("User is logged out. Navigating to Login Screen.")
                        autoLogoutOnInvalidSession(navController = navController)
                    }
                }
            }
        }
    }

    private fun autoLogoutOnInvalidSession(navController: NavHostController? = null) {
        lifecycleScope.launch {
            sessionManager.endSession()
            navController?.navigate(WelcomeScreens.Welcome)
        }
    }
}
