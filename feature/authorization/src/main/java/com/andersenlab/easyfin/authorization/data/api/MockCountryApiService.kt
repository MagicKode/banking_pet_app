package com.andersenlab.easyfin.authorization.data.api

import com.andersenlab.easyfin.authorization.data.model.CountryDTO
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.BufferedReader
import java.io.IOException

class MockCountryApiService {
    fun getCountries(): List<CountryDTO> {
        val resourcePath = "/all_countries.json"
        return try {
            val inputStream = javaClass.getResourceAsStream(resourcePath)
                ?: throw IOException("JSON file not found")

            BufferedReader(inputStream.reader()).use { reader ->
                val type = object : TypeToken<List<CountryDTO>>() {}.type
                Gson().fromJson(reader, type)
            }
        } catch (_: Exception) {
            emptyList()
        }
    }
}
