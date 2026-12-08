package com.andersenlab.easyfin.card.api.domain.model

data class Card(
    val cardType: CardType,
    val cardStatus: CardStatus,
    val paymentSystem: PaymentSystem,
    val lastFourDigits: String,
    val expiryDate: String
)
