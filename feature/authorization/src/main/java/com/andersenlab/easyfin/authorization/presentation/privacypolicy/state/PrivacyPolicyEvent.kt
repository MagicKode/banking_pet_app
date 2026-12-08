package com.andersenlab.easyfin.authorization.presentation.privacypolicy.state

sealed class PrivacyPolicyEvent {
    data class OnScroll(val scrollValue: Int) : PrivacyPolicyEvent()
    data class OnContentHeightChanged(val height: Float) : PrivacyPolicyEvent()
    data class OnScreenHeightDefined(val height: Float) : PrivacyPolicyEvent()
}
