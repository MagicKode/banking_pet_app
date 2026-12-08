package com.andersenlab.easyfin.authorization.data.api

import com.andersenlab.easyfin.authorization.data.model.CountryResponse
import com.andersenlab.easyfin.authorization.data.model.PasswordRequest
import com.andersenlab.easyfin.authorization.data.model.RegisterUserRequest
import com.andersenlab.easyfin.authorization.data.model.RegisterUserResponse
import com.andersenlab.easyfin.authorization.data.model.SetPasscodeRequest
import com.andersenlab.easyfin.authorization.data.model.UserIdResponse
import com.andersenlab.easyfin.authorization.data.model.dto.PhotoResponse
import com.andersenlab.easyfin.authorization.data.model.dto.RemainingLockTimeResponse
import com.andersenlab.easyfin.authorization.data.model.dto.ResetPasswordCredentialsRequest
import com.andersenlab.easyfin.authorization.data.model.dto.SendEmailOTPCredentialsRequest
import com.andersenlab.easyfin.authorization.data.model.dto.SetPasswordCredentialsRequest
import com.andersenlab.easyfin.authorization.data.model.dto.UserLogInCredentialsRequest
import com.andersenlab.easyfin.authorization.data.model.dto.UserResponse
import com.andersenlab.easyfin.core.data.network.model.ApiResult
import okhttp3.MultipartBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

internal interface AuthorizationService {
    @POST("user-service/api/v1/clients/login")
    suspend fun postUserLogInCredentials(
        @Body credentials: UserLogInCredentialsRequest,
    ): ApiResult<UserResponse>

    @GET("user-service/api/v1/countries")
    suspend fun getCountries(): ApiResult<CountryResponse>

    @GET("user-service/api/v1/clients/{pesel}/block-status")
    suspend fun getRemainingLockTime(
        @Path("pesel") pesel: String,
    ): ApiResult<RemainingLockTimeResponse>

    @POST("user-service/api/v1/clients/email/{pesel}")
    suspend fun getUserIdByLoginData(
        @Path("pesel") pesel: String,
        @Body request: PasswordRequest
    ): ApiResult<UserIdResponse>

    @POST("user-service/api/v1/clients/reset-password/send-otp")
    suspend fun postSendOtp(
        @Query("pesel") pesel: String
    ): ApiResult<Unit>

    @PATCH("user-service/api/v1/clients/reset-password")
    suspend fun sendNewPassword(
        @Body credentials: ResetPasswordCredentialsRequest,
    ): ApiResult<Unit>

    @Multipart
    @POST("user-service/api/v1/photos/front")
    suspend fun postFrontDocumentPhoto(
        @Part photoFile: MultipartBody.Part
    ): ApiResult<PhotoResponse>

    @Multipart
    @POST("user-service/api/v1/photos/back")
    suspend fun postBackDocumentPhoto(
        @Part photoFile: MultipartBody.Part
    ): ApiResult<PhotoResponse>

    @Multipart
    @POST("user-service/api/v1/photos/selfie")
    suspend fun postSelfiePhoto(
        @Part photoFile: MultipartBody.Part
    ): ApiResult<PhotoResponse>

    @GET("user-service/api/v1/clients/validate/pesel/{pesel}")
    suspend fun getIsPeselValid(
        @Path("pesel") pesel: String,
    ): ApiResult<Unit>

    @GET("user-service/api/v1/clients/exists/pesel/{pesel}")
    suspend fun getIsUserWithPeselRegistered(
        @Path("pesel") pesel: String,
    ): ApiResult<Unit>

    @GET("user-service/api/v1/clients/exists/document/{document-number}")
    suspend fun getIsUserWithDocumentIdRegistered(
        @Path("document-number") documentNumber: String,
    ): ApiResult<Unit>

    @GET("user-service/api/v1/clients/exists/phone/{phone-number}")
    suspend fun getIsUserWithPhoneNumberRegistered(
        @Path("phone-number") phone: String,
    ): ApiResult<Unit>

    @GET("user-service/api/v1/clients/exists/email/{email}")
    suspend fun getIsUserWithEmailRegistered(
        @Path("email") email: String,
    ): ApiResult<Unit>

    @PATCH("user-service/api/v1/clients/set-password")
    suspend fun sendPassword(
        @Body credentials: SetPasswordCredentialsRequest,
    ): ApiResult<Unit>

    @POST("user-service/api/v1/clients/confirm-email/send-otp")
    suspend fun postSendEmailOtp(
        @Body credentials: SendEmailOTPCredentialsRequest
    ): ApiResult<Unit>

    @POST("user-service/api/v1/clients/register-client")
    suspend fun registerUser(
        @Body request: RegisterUserRequest
    ): ApiResult<RegisterUserResponse>

    @POST("user-service//api/v1/clients/set-passcode")
    suspend fun setPasscode(
        @Body request: SetPasscodeRequest
    ): ApiResult<Unit>
}
