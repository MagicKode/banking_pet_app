package com.andersenlab.easyfin.authorization.data.repository

import com.andersenlab.easyfin.authorization.data.api.AuthorizationService
import com.andersenlab.easyfin.authorization.data.cache_manager.CountryCacheManager
import com.andersenlab.easyfin.authorization.data.mapper.mapToUserRequest
import com.andersenlab.easyfin.authorization.data.mapper.toAuthResponse
import com.andersenlab.easyfin.authorization.data.mapper.toCountryList
import com.andersenlab.easyfin.authorization.data.mapper.toPhoto
import com.andersenlab.easyfin.authorization.data.mapper.toRemainingLockTime
import com.andersenlab.easyfin.authorization.data.mapper.toUserCredentials
import com.andersenlab.easyfin.authorization.data.mapper.toUserData
import com.andersenlab.easyfin.authorization.data.model.PasswordRequest
import com.andersenlab.easyfin.authorization.data.model.SetPasscodeRequest
import com.andersenlab.easyfin.authorization.data.model.dto.ResetPasswordCredentialsRequest
import com.andersenlab.easyfin.authorization.data.model.dto.SendEmailOTPCredentialsRequest
import com.andersenlab.easyfin.authorization.data.model.dto.SetPasswordCredentialsRequest
import com.andersenlab.easyfin.authorization.data.model.dto.UserLogInCredentialsRequest
import com.andersenlab.easyfin.authorization.domain.model.AuthResponse
import com.andersenlab.easyfin.authorization.domain.model.Country
import com.andersenlab.easyfin.core.domain.model.Photo
import com.andersenlab.easyfin.authorization.domain.model.RemainingLockTime
import com.andersenlab.easyfin.core.domain.model.User
import com.andersenlab.easyfin.authorization.domain.model.UserCredentials
import com.andersenlab.easyfin.authorization.domain.model.UserData
import com.andersenlab.easyfin.authorization.domain.repository.AuthorizationRepository
import com.andersenlab.easyfin.core.data.utils.apiExecute
import com.andersenlab.easyfin.core.data.utils.apiExecuteCached
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import okhttp3.MultipartBody
import javax.inject.Inject

internal class AuthorizationRepositoryImpl @Inject constructor(
    private val apiService: AuthorizationService,
    private val countryCacheManager: CountryCacheManager,
) : AuthorizationRepository {

    override suspend fun getUserRemote(pesel: String, password: String): Result<AuthResponse, RootError> =
        apiExecute { apiService.postUserLogInCredentials(UserLogInCredentialsRequest(pesel, password)) }
            .map { it.toAuthResponse() }

    override suspend fun getCountries(): Result<List<Country>, RootError> =
        apiExecuteCached(
            mapper = { it.countries.toCountryList() },
            apiCall = { apiService.getCountries() },
            cacheGetter = { countryCacheManager.getCachedCountries().takeIf { it.isNotEmpty() } },
            cacheCall = { countryCacheManager.saveCountriesToCache(it) }
        )

    override suspend fun getRemainingLockTime(pesel: String): Result<RemainingLockTime, RootError> =
        apiExecute { apiService.getRemainingLockTime(pesel) }
            .map { it.toRemainingLockTime() }

    override suspend fun getUserIdByLoginData(
        pesel: String,
        password: String
    ): Result<UserCredentials, RootError> =
        apiExecute { apiService.getUserIdByLoginData(pesel, PasswordRequest(password)) }
            .map { it.toUserCredentials() }

    override suspend fun requestOTP(pesel: String): Result<Unit, RootError> =
        apiExecute { apiService.postSendOtp(pesel) }

    override suspend fun sendNewPassword(pesel: String, otp: String, newPassword: String): Result<Unit, RootError> =
        apiExecute {
            apiService.sendNewPassword(ResetPasswordCredentialsRequest(pesel, otp, newPassword))
        }

    override suspend fun sendFrontDocumentPhoto(photoFile: MultipartBody.Part): Result<Photo, RootError> =
        apiExecute { apiService.postFrontDocumentPhoto(photoFile = photoFile) }
            .map { it.toPhoto() }

    override suspend fun sendBackDocumentPhoto(photoFile: MultipartBody.Part): Result<Photo, RootError> =
        apiExecute { apiService.postBackDocumentPhoto(photoFile = photoFile) }
            .map { it.toPhoto() }

    override suspend fun sendSelfiePhoto(photoFile: MultipartBody.Part): Result<Photo, RootError> =
        apiExecute { apiService.postSelfiePhoto(photoFile = photoFile) }
            .map { it.toPhoto() }

    override suspend fun getIsPeselValid(pesel: String): Result<Unit, RootError> =
        apiExecute { apiService.getIsPeselValid(pesel = pesel) }

    override suspend fun getIsUserWithPeselRegistered(pesel: String): Result<Unit, RootError> =
        apiExecute { apiService.getIsUserWithPeselRegistered(pesel = pesel) }

    override suspend fun getIsUserWithDocumentNumberRegistered(documentNumber: String): Result<Unit, RootError> =
        apiExecute { apiService.getIsUserWithDocumentIdRegistered(documentNumber = documentNumber) }

    override suspend fun getIsUserWithPhoneNumberRegistered(phone: String): Result<Unit, RootError> =
        apiExecute { apiService.getIsUserWithPhoneNumberRegistered(phone = phone) }

    override suspend fun getIsUserWithEmailRegistered(email: String): Result<Unit, RootError> =
        apiExecute { apiService.getIsUserWithEmailRegistered(email = email) }

    override suspend fun requestEmailOTP(
        email: String,
        pesel: String,
        name: String,
        surname: String,
    ): Result<Unit, RootError> =
        apiExecute {
            apiService.postSendEmailOtp(
                SendEmailOTPCredentialsRequest(
                    recipientEmail = email,
                    subject = null,
                    content = null,
                    pesel = pesel,
                    name = name,
                    surname = surname
                )
            )
        }

    override suspend fun setPassword(pesel: String, password: String): Result<Unit, RootError> =
        apiExecute { apiService.sendPassword(SetPasswordCredentialsRequest(pesel, password)) }

    override suspend fun setPasscode(pesel: String, passcode: String): Result<Unit, RootError> =
        apiExecute { apiService.setPasscode(request = SetPasscodeRequest(pesel = pesel, passcode = passcode)) }

    override suspend fun registerUser(
        user: User,
        selfiePhoto: Photo,
        frontPhoto: Photo,
        backPhoto: Photo
    ): Result<UserData, RootError> =
        apiExecute {
            apiService.registerUser(
                mapToUserRequest(user, frontPhoto, backPhoto, selfiePhoto)
            )
        }
            .map { it.toUserData() }
}
