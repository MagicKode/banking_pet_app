package com.andersenlab.easyfin.core

import com.andersenlab.easyfin.core.constant.CurrencyFlagUrl

fun getFlagUrl(code: String): String {
    return when (code.uppercase()) {
        "USD" -> CurrencyFlagUrl.USD
        "AUD" -> CurrencyFlagUrl.AUD
        "CAD" -> CurrencyFlagUrl.CAD
        "EUR" -> CurrencyFlagUrl.EUR
        "HUF" -> CurrencyFlagUrl.HUF
        "CHF" -> CurrencyFlagUrl.CHF
        "GBP" -> CurrencyFlagUrl.GBP
        "JPY" -> CurrencyFlagUrl.JPY
        "CZK" -> CurrencyFlagUrl.CZK
        "DKK" -> CurrencyFlagUrl.DKK
        "NOK" -> CurrencyFlagUrl.NOK
        "SEK" -> CurrencyFlagUrl.SEK
        "XDR" -> CurrencyFlagUrl.XDR
        else -> CurrencyFlagUrl.UNKNOWN
    }
}
