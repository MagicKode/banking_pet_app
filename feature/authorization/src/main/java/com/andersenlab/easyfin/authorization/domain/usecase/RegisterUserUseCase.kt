package com.andersenlab.easyfin.authorization.domain.usecase

import com.andersenlab.easyfin.datastore.domain.repository.PhotoCacheManager
import com.andersenlab.easyfin.core.domain.model.User
import com.andersenlab.easyfin.authorization.domain.model.UserData
import com.andersenlab.easyfin.authorization.domain.repository.AuthorizationRepository
import com.andersenlab.easyfin.core.domain.model.NetworkError
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.datastore.data.database.entitiy.PhotoType
import javax.inject.Inject

class RegisterUserUseCase @Inject constructor(
    private val repository: AuthorizationRepository,
    private val photoCacheManager: PhotoCacheManager
) {

    suspend fun invoke(user: User): Result<UserData, RootError> {
        val photos = listOf(
            photoCacheManager.getCachedPhotoByType(PhotoType.SELFIE),
            photoCacheManager.getCachedPhotoByType(PhotoType.FRONT),
            photoCacheManager.getCachedPhotoByType(PhotoType.BACK)
        )

        if (photos.any { it == null }) {
            return Result.Error(RootError.NetworkError.VALIDATION_FAILED)
        }

        val (selfiePhoto, frontPhoto, backPhoto) = photos.filterNotNull()
        return repository.registerUser(user, selfiePhoto, frontPhoto, backPhoto)
    }
}
