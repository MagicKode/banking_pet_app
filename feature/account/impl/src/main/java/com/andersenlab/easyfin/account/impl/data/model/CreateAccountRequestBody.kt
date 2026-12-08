package com.andersenlab.easyfin.account.impl.data.model

data class CreateAccountRequestBody(
    val clientSub: String,
    val accountType: String,
    val currency: String,
)
