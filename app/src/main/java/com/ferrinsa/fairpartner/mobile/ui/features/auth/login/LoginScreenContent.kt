package com.ferrinsa.fairpartner.mobile.ui.features.auth.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ferrinsa.fairpartner.mobile.R
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.LoadingOverlay
import com.ferrinsa.fairpartner.mobile.ui.components.inputs.EmailInput
import com.ferrinsa.fairpartner.mobile.ui.components.inputs.PasswordInput
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerPrimary
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerSecondary
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTertiary


@Composable
fun LoginScreenContent(
    email: String,
    password: String,
    uiState: UiState<*>,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLogin: () -> Unit,
    onNavigateToRegister: () -> Unit,
    onForgotPasswordClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(30.dp))

            Image(
                painter = painterResource(id = R.drawable.img_logo_init),
                contentDescription = UIConstants.APP_LOGO_DESCRIPTION,
                modifier = Modifier.size(350.dp)
            )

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
                        color = MaterialTheme.colorScheme.error
                    )
                }

                else -> {}
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onLogin,
                enabled = uiState !is UiState.Loading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent
                ),
                contentPadding = PaddingValues()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.primary,
                                    MaterialTheme.colorScheme.secondary,
                                    MaterialTheme.colorScheme.tertiary
                                )
                            ),
                            shape = RoundedCornerShape(24.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = UIConstants.LOGIN_BUTTON_TEXT,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            TextButton(
                onClick = onForgotPasswordClick,
                enabled = uiState !is UiState.Loading
            ) {
                Text(
                    text = UIConstants.FORGOT_PASSWORD_TEXT,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = UIConstants.NO_ACCOUNT_TEXT,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                TextButton(
                    onClick = onNavigateToRegister,
                    enabled = uiState !is UiState.Loading
                ) {
                    Text(
                        text = UIConstants.SIGN_UP_TEXT,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        if (uiState is UiState.Loading) {
            LoadingOverlay()
        }

    }

}
