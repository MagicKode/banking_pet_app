package com.andersenlab.easyfin.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.core.domain.SessionManager
import com.andersenlab.easyfin.core.domain.model.SessionState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val sessionManager: SessionManager
) : ViewModel() {

    init {
        viewModelScope.launch {
            delay(SPLASH_DURATION)
            _splashScreenState.value = false
            sessionManager.startSessionMonitor()
        }
    }

    private val _splashScreenState = MutableStateFlow(true)
    val splashScreenState: StateFlow<Boolean> = _splashScreenState

    val sessionState: StateFlow<SessionState> = sessionManager.sessionState

    companion object {
        private const val SPLASH_DURATION = 3000L
    }

    class MainViewModelFactory @Inject constructor(
        private val sessionManager: SessionManager
    ) : ViewModelProvider.Factory {

        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                return MainViewModel(sessionManager) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
