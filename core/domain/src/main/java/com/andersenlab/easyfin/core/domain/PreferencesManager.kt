package com.andersenlab.easyfin.core.domain

interface PreferencesManager {

    suspend fun write(key: String, data: String)
    suspend fun write(key: String, data: Int)

    suspend fun read(key: String, defaultValue: String): String
    suspend fun read(key: String, defaultValue: Int): Int

    suspend fun remove(key: String)
}
