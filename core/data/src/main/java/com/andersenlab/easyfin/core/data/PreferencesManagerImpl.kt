package com.andersenlab.easyfin.core.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.andersenlab.easyfin.core.domain.PreferencesManager
import com.andersenlab.easyfin.core.extentions.get
import com.andersenlab.easyfin.core.extentions.put
import com.andersenlab.easyfin.core.extentions.remove
import javax.inject.Inject

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "easyfin_datastore")

internal class PreferencesManagerImpl @Inject constructor(
    private val context: Context
) : PreferencesManager {

    private val dataStore by lazy { context.dataStore }

    override suspend fun write(key: String, data: String) {
        dataStore.put(stringPreferencesKey(key), data)
    }

    override suspend fun write(key: String, data: Int) {
        dataStore.put(intPreferencesKey(key), data)
    }

    override suspend fun read(key: String, defaultValue: String): String =
        dataStore.get(stringPreferencesKey(key), defaultValue)

    override suspend fun read(key: String, defaultValue: Int): Int =
        dataStore.get(intPreferencesKey(key), defaultValue)

    override suspend fun remove(key: String) {
        dataStore.remove(stringPreferencesKey(key))
    }
}
