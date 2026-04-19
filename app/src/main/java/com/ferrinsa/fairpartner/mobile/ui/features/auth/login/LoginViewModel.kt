package com.ferrinsa.fairpartner.mobile.ui.features.auth.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ferrinsa.fairpartner.mobile.core.constants.LogConstants
import com.ferrinsa.fairpartner.mobile.core.constants.StateConstants
import com.ferrinsa.fairpartner.mobile.core.constants.ValidationConstants
import com.ferrinsa.fairpartner.mobile.data.local.session.TokenManager
import com.ferrinsa.fairpartner.mobile.domain.model.User
import com.ferrinsa.fairpartner.mobile.domain.repository.AuthRepository
import com.ferrinsa.fairpartner.mobile.domain.validation.AuthValidator
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: AuthRepository,
    private val tokenManager: TokenManager,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    var email by mutableStateOf(savedStateHandle["email"] ?: "")
        private set

    var password by mutableStateOf(savedStateHandle["password"] ?: "")
        private set

    var uiState by mutableStateOf<UiState<User>>(UiState.Idle)

    fun onEmailChange(value: String) {
        email = value
        savedStateHandle["email"] = value
    }

    fun onPasswordChange(value: String) {
        password = value
        savedStateHandle["password"] = value
    }

    fun login() {
        val error = validateInputs()
        if (error != null) {
            uiState = UiState.Error(error)
            return
        }

        viewModelScope.launch {
            uiState = UiState.Loading
            try {
                val user = repository.login(email, password)
                uiState = UiState.Success(user)
                tokenManager.saveToken(user.token)
                Timber.d("${LogConstants.LOGIN_OK}: ${user.email}")

                Timber.d("TOKEN: ${tokenManager.getToken()}")

            } catch (e: Exception) {
                uiState = UiState.Error(StateConstants.LOGIN_FAILED)
                Timber.e(e, LogConstants.LOGIN_ERROR )
            }
        }
    }

    private fun validateInputs(): String? {
        if (email.isBlank()) return ValidationConstants.EMPTY_USER
        if (!AuthValidator.isValidEmail(email)) return ValidationConstants.INVALID_EMAIL
        if (password.isBlank()) return ValidationConstants.EMPTY_PASSWORD
        return null
    }
}