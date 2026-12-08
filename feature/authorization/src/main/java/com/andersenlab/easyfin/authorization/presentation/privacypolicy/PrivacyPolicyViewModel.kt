package com.andersenlab.easyfin.authorization.presentation.privacypolicy

import androidx.lifecycle.ViewModel
import com.andersenlab.easyfin.authorization.presentation.privacypolicy.state.PrivacyPolicyEvent
import com.andersenlab.easyfin.authorization.presentation.privacypolicy.state.PrivacyPolicyState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class PrivacyPolicyViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(PrivacyPolicyState())
    val state: StateFlow<PrivacyPolicyState> = _state.asStateFlow()

    fun handleEvent(event: PrivacyPolicyEvent) {
        _state.update { currentState ->
            when (event) {
                is PrivacyPolicyEvent.OnScroll -> {
                    val scrollValue = event.scrollValue
                    handleScrollEvent(currentState, scrollValue)
                }

                is PrivacyPolicyEvent.OnContentHeightChanged -> {
                    currentState.copy(totalContentHeight = event.height)
                }

                is PrivacyPolicyEvent.OnScreenHeightDefined -> {
                    currentState.copy(screenHeight = event.height)
                }
            }
        }
    }

    private fun handleScrollEvent(
        currentState: PrivacyPolicyState,
        scrollValue: Int
    ): PrivacyPolicyState {
        val updatedState = currentState.copy(scrollValue = scrollValue)
        val wasButtonEnabledOnce = currentState.wasButtonEnabledOnce.not() && updatedState.isButtonEnabled

        return if (wasButtonEnabledOnce) {
            updatedState.copy(wasButtonEnabledOnce = true)
        } else {
            updatedState
        }
    }
}
