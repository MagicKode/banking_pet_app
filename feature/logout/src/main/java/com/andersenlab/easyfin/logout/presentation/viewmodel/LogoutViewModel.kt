package com.andersenlab.easyfin.logout.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.core.domain.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LogoutViewModel @Inject constructor(
    private val sessionManager: SessionManager
) : ViewModel() {

    fun logoutUser(onLogoutSuccess: () -> Unit) {
        viewModelScope.launch {
            sessionManager.endSession()
            onLogoutSuccess()
        }
    }
}
