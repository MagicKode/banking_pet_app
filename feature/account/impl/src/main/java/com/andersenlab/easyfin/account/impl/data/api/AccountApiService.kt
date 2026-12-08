package com.andersenlab.easyfin.account.impl.data.api

import com.andersenlab.easyfin.core.data.network.model.ApiResult
import com.andersenlab.easyfin.account.impl.data.model.AccountDetailsResponse
import com.andersenlab.easyfin.account.impl.data.model.AccountsResponse
import com.andersenlab.easyfin.account.impl.data.model.CreateAccountRequestBody
import com.andersenlab.easyfin.account.impl.data.model.CreateAccountResponse
import com.andersenlab.easyfin.account.impl.data.model.UpdateAccountRequestBody
import com.andersenlab.easyfin.account.impl.data.model.UpdateAccountResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

internal interface AccountApiService {

    @GET("product-service/api/v1/accounts/{clientId}/accounts")
    suspend fun fetchUserAccountsById(
        @Path("clientId") userId: String
    ): ApiResult<AccountsResponse>

    @GET("product-service/api/v1/accounts/{accountNumber}")
    suspend fun getAccountDetailsByAccountNumber(
        @Path("accountNumber") accountNumber: String
    ): ApiResult<AccountDetailsResponse>

    @PATCH("product-service/api/v1/accounts/{accountNumber}")
    suspend fun updateAccountDetails(
        @Path("accountNumber") accountNumber: String,
        @Body request: UpdateAccountRequestBody
    ): ApiResult<UpdateAccountResponse>

    @POST("product-service/api/v1/accounts")
    suspend fun createAccount(
        @Body request: CreateAccountRequestBody
    ): ApiResult<CreateAccountResponse>
}
