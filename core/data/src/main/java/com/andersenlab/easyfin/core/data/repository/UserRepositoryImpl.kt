package com.andersenlab.easyfin.core.data.repository

import android.content.SharedPreferences
import com.andersenlab.easyfin.core.domain.repository.UserRepository
import com.andersenlab.easyfin.core.data.CryptoManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val sharedPreferences: SharedPreferences,
    private val cryptoManager: CryptoManager,
) : UserRepository {

    override suspend fun saveAccessToken(accessToken: String) {
        val encryptedTokenStream = ByteArrayOutputStream()
        cryptoManager.encrypt(accessToken.toByteArray(), encryptedTokenStream)

        sharedPreferences.edit().apply {
            putString(ACCESS_TOKEN_KEY, encryptedTokenStream.toString())
            apply()
        }
    }

    override suspend fun getAccessToken(): Flow<String> {
        val encryptedTokenString = sharedPreferences.getString(ACCESS_TOKEN_KEY, null)

        return if (encryptedTokenString != null) {
            flow {
                val encryptedTokenBytes = encryptedTokenString.toByteArray()

                val encryptedTokenStream = ByteArrayInputStream(encryptedTokenBytes)

                val decryptedTokenBytes = cryptoManager.decrypt(encryptedTokenStream)

                emit(String(decryptedTokenBytes))
            }
        } else {
            flow {
                emit("")
            }
        }
    }

    override suspend fun clearAccessToken() {
        sharedPreferences.edit().remove(ACCESS_TOKEN_KEY).apply()
    }

    companion object {
        private const val ACCESS_TOKEN_KEY = "access_token"
    }
}
