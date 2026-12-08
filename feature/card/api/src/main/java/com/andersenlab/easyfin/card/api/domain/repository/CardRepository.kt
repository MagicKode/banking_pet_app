package com.andersenlab.easyfin.card.api.domain.repository

import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError

interface CardRepository {

    suspend fun fetchCardsByAccountNumber(accountNumber: String): Result<List<Card>, RootError>
}
