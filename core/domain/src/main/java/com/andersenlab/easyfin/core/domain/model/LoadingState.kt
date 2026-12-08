package com.andersenlab.easyfin.core.domain.model

sealed interface LoadingState {
    data object Loading : LoadingState
    data object OnSuccess : LoadingState
    data object OnError : LoadingState
}
