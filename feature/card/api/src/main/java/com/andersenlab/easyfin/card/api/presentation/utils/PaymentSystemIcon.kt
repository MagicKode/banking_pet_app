package com.andersenlab.easyfin.card.api.presentation.utils

import com.andersenlab.easyfin.card.api.domain.model.PaymentSystem
import com.andersenlab.easyfin.uikit.R as CoreUiR

fun PaymentSystem.toIconRes(): Int {
    return when (this) {
        PaymentSystem.VISA -> CoreUiR.drawable.ic_visa_payment
        PaymentSystem.MASTERCARD -> CoreUiR.drawable.ic_mastercard_payment
    }
}
