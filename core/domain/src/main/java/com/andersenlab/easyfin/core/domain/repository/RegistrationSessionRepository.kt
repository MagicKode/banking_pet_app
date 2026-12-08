package com.andersenlab.easyfin.core.domain.repository

import com.andersenlab.easyfin.core.domain.model.User

interface RegistrationSessionRepository {
    fun updateUser(update: User.() -> User)
    fun getUser(): User?
    fun clear()
}
