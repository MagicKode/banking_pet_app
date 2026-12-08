package com.andersenlab.easyfin.card.impl.data.repository

import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.card.api.domain.repository.CardRepository
import com.andersenlab.easyfin.card.impl.data.mapper.toCard
import com.andersenlab.easyfin.card.impl.data.model.AccountCardsResponse
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import javax.inject.Inject

internal class FakeCardRepository @Inject constructor() : CardRepository {
    override suspend fun fetchCardsByAccountNumber(accountNumber: String): Result<List<Card>, RootError> {
        val cardResponse = when (accountNumber) {
            "US123" -> listOf(
                AccountCardsResponse(
                    cardType = "VIRTUAL",
                    cardStatus = "ACTIVE",
                    paymentSystem = "VISA",
                    lastFourDigits = "1234",
                    expiryDate = "2025-08"
                ),
                AccountCardsResponse(
                    cardType = "VIRTUAL",
                    cardStatus = "ORDERED",
                    paymentSystem = "MASTERCARD",
                    lastFourDigits = "5678",
                    expiryDate = "2024-11"
                ),
                AccountCardsResponse(
                    cardType = "VIRTUAL",
                    cardStatus = "ACTIVE",
                    paymentSystem = "VISA",
                    lastFourDigits = "4321",
                    expiryDate = "2025-08"
                ),
            )

            "US456" -> listOf(
                AccountCardsResponse(
                    cardType = "VIRTUAL",
                    cardStatus = "ACTIVE",
                    paymentSystem = "VISA",
                    lastFourDigits = "3344",
                    expiryDate = "2025-11"
                ),
                AccountCardsResponse(
                    cardType = "VIRTUAL",
                    cardStatus = "ACTIVE",
                    paymentSystem = "VISA",
                    lastFourDigits = "4455",
                    expiryDate = "2025-12"
                ),
                AccountCardsResponse(
                    cardType = "VIRTUAL",
                    cardStatus = "ACTIVE",
                    paymentSystem = "VISA",
                    lastFourDigits = "8888",
                    expiryDate = "2026-04"
                ),
                AccountCardsResponse(
                    cardType = "VIRTUAL",
                    cardStatus = "ACTIVE",
                    paymentSystem = "VISA",
                    lastFourDigits = "7777",
                    expiryDate = "2025-11"
                ),
                AccountCardsResponse(
                    cardType = "VIRTUAL",
                    cardStatus = "ACTIVE",
                    paymentSystem = "VISA",
                    lastFourDigits = "6666",
                    expiryDate = "2025-08"
                ),
            )

            "US789" -> listOf(
                AccountCardsResponse(
                    cardType = "VIRTUAL",
                    cardStatus = "ACTIVE",
                    paymentSystem = "VISA",
                    lastFourDigits = "5555",
                    expiryDate = "2026-07"
                )
            )

            else -> return Result.Error(RootError.NetworkError.DATA_NOT_FOUND)
        }
        return Result.Success(cardResponse.map { it.toCard() })
    }
}
