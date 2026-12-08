package com.andersenlab.easyfin.authorization.data.model

import com.google.gson.annotations.SerializedName

internal class SetPasscodeRequest(
    @SerializedName("pesel")
    val pesel: String,
    @SerializedName("passcode")
    val passcode: String,
)
