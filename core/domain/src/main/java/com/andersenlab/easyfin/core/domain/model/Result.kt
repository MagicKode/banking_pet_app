package com.andersenlab.easyfin.core.domain.model

sealed class Result<out T, out E> {
    data class Success<out T>(val data: T) : Result<T, Nothing>()
    data class Error<out E>(val error: E) : Result<Nothing, E>()

    fun <R> map(transform: (T) -> R): Result<R, E> {
        return when (this) {
            is Success -> Success(transform(data))
            is Error -> this
        }
    }
}

sealed class RootError {
    sealed class NetworkError : RootError() {
        data object VALIDATION_FAILED : NetworkError()
        data object UNAUTHORIZED : NetworkError()
        data object DATA_NOT_FOUND : NetworkError()
        data object DATA_CONFLICT : NetworkError()
        data object INCORRECT_FORMAT : NetworkError()
        data object SERVICE_UNAVAILABLE : NetworkError()
        data object UNKNOWN : NetworkError()
    }
}
