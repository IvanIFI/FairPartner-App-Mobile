package com.ferrinsa.fairpartner.mobile.data.local.session

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import timber.log.Timber
import javax.inject.Inject

class TokenManager @Inject constructor(@ApplicationContext private val context: Context) {

    private companion object {
        const val PREFS_NAME = "auth_prefs"
        const val KEY_TOKEN = "fairpartner_jwt_token"
    }

    private val prefs = context.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    fun saveToken(token: String) {
        prefs.edit().putString(KEY_TOKEN, token).apply()
    }

    fun getToken(): String? {
        return prefs.getString(KEY_TOKEN, null)
    }

    fun clearToken() {
        prefs.edit().remove(KEY_TOKEN).apply()
    }

    fun getUserSession(): UserSession? {
        val token = getToken() ?: return null
        val userId = extractUserIdFromToken(token) ?: return null
        return UserSession(userId)
    }

    private fun extractUserIdFromToken(token: String): Long? {
        return try {
            val parts = token.split(".")
            if (parts.size < 2) return null

            val payload = parts[1]
            val decodedBytes = android.util.Base64.decode(
                payload,
                android.util.Base64.URL_SAFE or android.util.Base64.NO_PADDING or android.util.Base64.NO_WRAP
            )

            val json = String(decodedBytes)
            val jsonObject = org.json.JSONObject(json)

            jsonObject.getString("sub").toLong()

        } catch (e: Exception) {
            Timber.e(e, "Error decoding JWT token")
            null
        }
    }
}

