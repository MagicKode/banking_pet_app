package com.andersenlab.easyfin.card.api.domain.model

enum class CardStatus(val stringValue: String) {
    ORDERED("ORDERED"),
    DISPATCHED("DISPATCHED"),
    ACTIVE("ACTIVE"),
    BLOCKED("BLOCKED"),
    EXPIRED("EXPIRED"),
    CLOSED("CLOSED")
}
