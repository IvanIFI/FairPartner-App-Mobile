package com.ferrinsa.fairpartner.mobile.domain.repository

import com.ferrinsa.fairpartner.mobile.domain.model.User

interface AuthRepository {

    suspend fun login(email: String, password: String): User

}