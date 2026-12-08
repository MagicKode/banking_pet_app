package com.andersenlab.easyfin.core.data.utils

import com.andersenlab.easyfin.core.data.network.model.ApiResult
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.core.domain.model.RootError.NetworkError
import timber.log.Timber

suspend fun <I : Any> apiExecute(apiCall: suspend () -> ApiResult<I>): Result<I, RootError> {
    return when (val result = apiCall()) {
        is ApiResult.Success -> Result.Success(result.data)
        is ApiResult.Error -> Result.Error(mapErrorCode(result.code))
        is ApiResult.ApiException -> {
            Timber.d("Exception: %s", result.throwable.message)
            Result.Error(NetworkError.UNKNOWN)
        }
    }
}

suspend fun <I : Any, O : Any> apiExecuteCached(
    mapper: (I) -> O,
    apiCall: suspend () -> ApiResult<I>,
    cacheGetter: suspend () -> O?,
    cacheCall: suspend (O) -> Unit,
): Result<O, RootError> {
    cacheGetter()?.let {
        return Result.Success(it)
    }

    val apiResult = apiExecute(apiCall)
    return when (apiResult) {
        is Result.Success -> {
            val mapped = mapper(apiResult.data)
            cacheCall(mapped)
            Result.Success(mapped)
        }

        is Result.Error -> apiResult
    }
}

private fun mapErrorCode(code: Int): NetworkError = when (code) {
    400 -> NetworkError.VALIDATION_FAILED
    401 -> NetworkError.UNAUTHORIZED
    404 -> NetworkError.DATA_NOT_FOUND
    409 -> NetworkError.DATA_CONFLICT
    415 -> NetworkError.INCORRECT_FORMAT
    500, 503 -> NetworkError.SERVICE_UNAVAILABLE
    else -> NetworkError.UNKNOWN
}
