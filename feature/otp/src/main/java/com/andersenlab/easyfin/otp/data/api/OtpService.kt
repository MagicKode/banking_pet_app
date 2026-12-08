package com.andersenlab.easyfin.otp.data.api

import com.andersenlab.easyfin.core.data.network.model.ApiResult
import com.andersenlab.easyfin.otp.data.model.SendEmailOTPCredentialsRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface OtpService {
    @POST("user-service/api/v1/clients/reset-password/send-otp")
    suspend fun postSendOtp(
        @Query("pesel") pesel: String
    ): ApiResult<Unit>

    @GET("user-service/api/v1/clients/validate-otp")
    suspend fun getIsOtpValid(
        @Query("pesel") pesel: String,
        @Query("otp") otp: String
    ): ApiResult<Unit>

    @POST("user-service/api/v1/clients/confirm-email/send-otp")
    suspend fun postSendEmailOtp(
        @Body credentials: SendEmailOTPCredentialsRequest
    ): ApiResult<Unit>

    @POST("user-service/api/v1/clients/email-confirmation")
    suspend fun getIsEmailOtpValid(
        @Query("otp") otp: String,
        @Query("pesel") pesel: String
    ): ApiResult<Unit>
}
