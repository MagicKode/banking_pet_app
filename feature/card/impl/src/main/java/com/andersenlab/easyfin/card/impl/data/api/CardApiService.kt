package com.andersenlab.easyfin.card.impl.data.api

import com.andersenlab.easyfin.core.data.network.model.ApiResult
import com.andersenlab.easyfin.card.impl.data.model.AccountCardsResponse
import retrofit2.http.GET
import retrofit2.http.Path

internal interface CardApiService {

    @GET("product-service/api/v1/cards/account-cards/{accountNumber}")
    suspend fun fetchCardsByAccountNumber(
        @Path("accountNumber") accountNumber: String
    ): ApiResult<List<AccountCardsResponse>>
}
