package com.andersenlab.easyfin.core.data.repository

import com.andersenlab.easyfin.core.domain.model.User
import com.andersenlab.easyfin.core.domain.repository.RegistrationSessionRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class RegistrationSessionRepositoryImpl @Inject constructor() : RegistrationSessionRepository {

    private var user: User? = User()

    override fun updateUser(update: User.() -> User) {
        user = user?.update()
    }

    override fun getUser(): User? = user

    override fun clear() {
        user = null
    }
}
