package com.andersenlab.easyfin.core.domain.model

enum class NetworkError : Error {
    DATA_NOT_FOUND,
    DATA_CONFLICT,
    VALIDATION_FAILED,
    UNKNOWN,
    UNAUTHORIZED,
    INCORRECT_FORMAT,
    SERVICE_UNAVAILABLE,
}
