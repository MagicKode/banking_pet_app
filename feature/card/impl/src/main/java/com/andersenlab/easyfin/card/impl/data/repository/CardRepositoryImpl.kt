package com.andersenlab.easyfin.card.impl.data.repository

import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.card.api.domain.repository.CardRepository
import com.andersenlab.easyfin.card.impl.data.api.CardApiService
import com.andersenlab.easyfin.card.impl.data.mapper.toCard
import com.andersenlab.easyfin.core.data.utils.apiExecute
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import javax.inject.Inject

internal class CardRepositoryImpl @Inject constructor(
    private val apiService: CardApiService,
) : CardRepository {

    override suspend fun fetchCardsByAccountNumber(accountNumber: String): Result<List<Card>, RootError> =
        apiExecute { apiService.fetchCardsByAccountNumber(accountNumber) }
            .map { it.map { accountCardsResponse -> accountCardsResponse.toCard() } }
}
