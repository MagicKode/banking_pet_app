package com.andersenlab.easyfin.authorization.domain.model

data class RemainingLockTime(
    val isBlocked: Boolean,
    val blockingTimeRemainingSeconds: Int,
)
