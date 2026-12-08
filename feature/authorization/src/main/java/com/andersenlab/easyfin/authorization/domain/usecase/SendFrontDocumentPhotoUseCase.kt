package com.andersenlab.easyfin.authorization.domain.usecase

import com.andersenlab.easyfin.datastore.domain.repository.PhotoCacheManager
import com.andersenlab.easyfin.core.domain.model.Photo
import com.andersenlab.easyfin.authorization.domain.repository.AuthorizationRepository
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import okhttp3.MultipartBody
import javax.inject.Inject

class SendFrontDocumentPhotoUseCase @Inject constructor(
    private val repository: AuthorizationRepository,
    private val photoCacheManager: PhotoCacheManager
) {

    suspend fun invoke(photoFile: MultipartBody.Part): Result<Photo, RootError> {
        return repository.sendFrontDocumentPhoto(photoFile).also { result ->
            if (result is Result.Success) {
                photoCacheManager.savePhotoToCache(result.data)
            }
        }
    }
}
