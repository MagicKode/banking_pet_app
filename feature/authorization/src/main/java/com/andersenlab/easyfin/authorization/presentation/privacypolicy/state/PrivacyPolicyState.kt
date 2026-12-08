package com.andersenlab.easyfin.authorization.presentation.privacypolicy.state

data class PrivacyPolicyState(
    val scrollValue: Int = 0,
    val totalContentHeight: Float = 0f,
    val screenHeight: Float = 0f,
    val wasButtonEnabledOnce: Boolean = false
) {
    val isButtonEnabled: Boolean
        get() {
            if (wasButtonEnabledOnce) return true
            val maxScroll = totalContentHeight - screenHeight
            val progress = (scrollValue.toFloat() / maxScroll).coerceIn(0f, 1f)
            return progress >= 1f
        }
}
