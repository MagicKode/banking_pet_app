package com.andersenlab.easyfin.core.extentions

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

suspend fun <T> DataStore<Preferences>.put(key: Preferences.Key<T>, value: T) {
    this.edit { preferences ->
        preferences[key] = value
    }
}

suspend fun <T> DataStore<Preferences>.get(
    key: Preferences.Key<T>,
    defaultValue: T
): T {
    return data.first()[key] ?: defaultValue
}

suspend fun <T> DataStore<Preferences>.remove(key: Preferences.Key<T>) {
    edit { preferences ->
        preferences.remove(key)
    }
}

suspend fun <T> writeToLocalDataStore(action: suspend (T) -> Unit, value: T) {
    withContext(Dispatchers.IO) {
        action(value)
    }
}

suspend fun <T> readFromLocalDataStore(action: suspend () -> T): T {
    return withContext(Dispatchers.IO) {
        action()
    }
}
