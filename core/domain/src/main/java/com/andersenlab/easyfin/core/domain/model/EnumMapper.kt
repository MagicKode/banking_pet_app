package com.andersenlab.easyfin.core.domain.model

inline fun <reified T : Enum<T>> parseToEnum(value: String?, default: T): T {
    return enumValues<T>().find { it.name == value } ?: default
}
