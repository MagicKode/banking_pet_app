package com.andersenlab.easyfin.authorization.domain.repository

import com.andersenlab.easyfin.authorization.domain.model.AuthResponse
import com.andersenlab.easyfin.authorization.domain.model.Country
import com.andersenlab.easyfin.core.domain.model.Photo
import com.andersenlab.easyfin.authorization.domain.model.RemainingLockTime
import com.andersenlab.easyfin.core.domain.model.User
import com.andersenlab.easyfin.authorization.domain.model.UserCredentials
import com.andersenlab.easyfin.authorization.domain.model.UserData
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import okhttp3.MultipartBody

interface AuthorizationRepository {
    suspend fun getUserRemote(pesel: String, password: String): Result<AuthResponse, RootError>
    suspend fun getCountries(): Result<List<Country>, RootError>
    suspend fun getRemainingLockTime(pesel: String): Result<RemainingLockTime, RootError>
    suspend fun getUserIdByLoginData(pesel: String, password: String): Result<UserCredentials, RootError>

    suspend fun requestOTP(pesel: String): Result<Unit, RootError>
    suspend fun sendNewPassword(pesel: String, otp: String, newPassword: String): Result<Unit, RootError>

    suspend fun sendFrontDocumentPhoto(photoFile: MultipartBody.Part): Result<Photo, RootError>
    suspend fun sendBackDocumentPhoto(photoFile: MultipartBody.Part): Result<Photo, RootError>
    suspend fun sendSelfiePhoto(photoFile: MultipartBody.Part): Result<Photo, RootError>

    suspend fun getIsPeselValid(pesel: String): Result<Unit, RootError>
    suspend fun getIsUserWithPeselRegistered(pesel: String): Result<Unit, RootError>
    suspend fun getIsUserWithDocumentNumberRegistered(documentNumber: String): Result<Unit, RootError>
    suspend fun getIsUserWithPhoneNumberRegistered(phone: String): Result<Unit, RootError>
    suspend fun getIsUserWithEmailRegistered(email: String): Result<Unit, RootError>

    suspend fun requestEmailOTP(email: String, pesel: String, name: String, surname: String): Result<Unit, RootError>
    suspend fun setPassword(pesel: String, password: String): Result<Unit, RootError>

    suspend fun setPasscode(pesel: String, passcode: String): Result<Unit, RootError>

    suspend fun registerUser(
        user: User,
        selfiePhoto: Photo,
        frontPhoto: Photo,
        backPhoto: Photo
    ): Result<UserData, RootError>
}
