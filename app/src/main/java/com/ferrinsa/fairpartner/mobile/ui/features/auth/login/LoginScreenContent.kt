package com.ferrinsa.fairpartner.mobile.ui.features.auth.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.R
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.LoadingOverlay
import com.ferrinsa.fairpartner.mobile.ui.components.inputs.EmailInput
import com.ferrinsa.fairpartner.mobile.ui.components.inputs.PasswordInput

@Composable
fun LoginScreenContent(
    email: String,
    password: String,
    uiState: UiState<*>,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLogin: () -> Unit,
    onNavigateToRegister: () -> Unit
) {

    Box(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = R.drawable.img_fairpartner_logo),
                contentDescription = UIConstants.APP_LOGO_DESCRIPTION,
                modifier = Modifier.size(150.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            EmailInput(
                value = email,
                onValueChange = onEmailChange
            )

            Spacer(modifier = Modifier.height(10.dp))

            PasswordInput(
                value = password,
                onValueChange = onPasswordChange
            )

            when (uiState) {
                is UiState.Error -> {
                    Text(
                        text = uiState.message,
                        color = Color.Red
                    )
                }
                else -> {}
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = onLogin,
                enabled = uiState !is UiState.Loading) {
                Text(UIConstants.LOGIN_BUTTON_TEXT)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { /* TODO: navegar a register */ },
                enabled = uiState !is UiState.Loading
            ) {
                Text(UIConstants.REGISTER_BUTTON_TEXT)
            }

        }

        if (uiState is UiState.Loading) {
            LoadingOverlay()
        }

    }

}
