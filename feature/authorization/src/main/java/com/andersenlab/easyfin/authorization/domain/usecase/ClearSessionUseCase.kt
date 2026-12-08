package com.andersenlab.easyfin.authorization.domain.usecase

import com.andersenlab.easyfin.core.domain.repository.RegistrationSessionRepository
import com.andersenlab.easyfin.datastore.domain.repository.PhotoCacheManager
import javax.inject.Inject

class ClearSessionUseCase @Inject constructor(
    private val photoCacheManager: PhotoCacheManager,
    private val registrationSessionRepository: RegistrationSessionRepository
) {

    suspend fun invoke() {
        photoCacheManager.clearCachedPhotos()
        registrationSessionRepository.clear()
    }
}
