package com.ferrinsa.fairpartner.mobile.ui.features.auth.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun LoginScreen(
    viewModel: LoginViewModel = hiltViewModel(),
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: () -> Unit
) {
    val uiState = viewModel.uiState

    LoginScreenContent(
        email = viewModel.email,
        password = viewModel.password,
        uiState = viewModel.uiState,
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        onLogin = { viewModel.login() },
        onNavigateToRegister = onNavigateToRegister,
        onForgotPasswordClick = {}
    )

    if (uiState is UiState.Success) {
        LaunchedEffect(Unit) {
            onLoginSuccess()
        }
    }

}

@Preview(
    showBackground = true,
    apiLevel = 33
)
@Composable
fun LoginScreenPreview() {
    FairPartnerTheme {
        LoginScreenContent(
            email = "ivan@example.com",
            password = "1234",
            uiState = UiState.Error("Error de ejemplo"),
            onEmailChange = {},
            onPasswordChange = {},
            onLogin = {},
            onNavigateToRegister = {},
            onForgotPasswordClick = {}
        )
    }
}
