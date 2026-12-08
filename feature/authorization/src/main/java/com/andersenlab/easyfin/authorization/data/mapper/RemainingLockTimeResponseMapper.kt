package com.andersenlab.easyfin.authorization.data.mapper

import com.andersenlab.easyfin.authorization.data.model.dto.RemainingLockTimeResponse
import com.andersenlab.easyfin.authorization.domain.model.RemainingLockTime

internal fun RemainingLockTimeResponse.toRemainingLockTime(): RemainingLockTime {
    return RemainingLockTime(
        isBlocked = this.isBlocked,
        blockingTimeRemainingSeconds = this.blockingTimeRemainingSeconds
    )
}
