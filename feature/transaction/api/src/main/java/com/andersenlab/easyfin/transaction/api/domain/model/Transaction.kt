package com.andersenlab.easyfin.transaction.api.domain.model

import androidx.annotation.DrawableRes
import kotlinx.serialization.Serializable

@Serializable
data class Transaction(
    val id: Int,
    val name: String = "",
    val amount: Double,
    val currency: String? = "",
    val timestamp: Long,
    val description: String,
    // TODO delete after BE creation
    @DrawableRes val iconRes: Int? = null,
    val iconUrl: String? = null,
    val category: TransactionCategory = TransactionCategory.OTHER
)
