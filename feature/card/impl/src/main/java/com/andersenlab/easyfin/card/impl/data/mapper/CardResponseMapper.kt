package com.andersenlab.easyfin.card.impl.data.mapper

import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.card.api.domain.model.CardStatus
import com.andersenlab.easyfin.card.api.domain.model.CardType
import com.andersenlab.easyfin.card.api.domain.model.PaymentSystem
import com.andersenlab.easyfin.card.impl.data.model.AccountCardsResponse
import com.andersenlab.easyfin.core.domain.model.parseToEnum

// TODO convert date to local date after repair BE
internal fun AccountCardsResponse.toCard(): Card {
    return Card(
        cardType = parseToEnum(cardType, CardType.PHYSICAL),
        cardStatus = parseToEnum(cardStatus, CardStatus.BLOCKED),
        paymentSystem = parseToEnum(paymentSystem, PaymentSystem.VISA),
        lastFourDigits = lastFourDigits.orEmpty(),
        expiryDate = expiryDate.orEmpty()
    )
}
