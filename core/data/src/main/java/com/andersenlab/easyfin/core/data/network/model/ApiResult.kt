package com.andersenlab.easyfin.core.data.network.model

import retrofit2.HttpException
import retrofit2.Response

sealed interface ApiResult<T : Any?> {
    data class Success<T : Any>(val data: T) : ApiResult<T>
    data class Error<T : Any>(val code: Int, val message: String?) : ApiResult<T>
    data class ApiException<T : Any>(val throwable: Throwable) : ApiResult<T> {
        override fun toString(): String {
            return "ApiException: ${throwable.message}"
        }
    }
}

fun <T : Any> handleApi(
    execute: () -> Response<T>,
): ApiResult<T> {
    return try {
        val response = execute()
        val body = response.body()
        if (response.isSuccessful && body != null) {
            ApiResult.Success(body)
        } else {
            ApiResult.Error(code = response.code(), message = response.message())
        }
    } catch (e: HttpException) {
        ApiResult.Error(code = e.code(), message = e.message())
    }
}
