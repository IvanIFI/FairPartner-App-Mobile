package com.ferrinsa.fairpartner.mobile.ui.features.settlement.newsettlement

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.User
import com.ferrinsa.fairpartner.mobile.ui.components.inputs.GeneralTextField
import com.ferrinsa.fairpartner.mobile.ui.components.layout.CustomGeneralTopBar
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerPrimary
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerSecondary
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTertiary

@Composable
fun NewSettlementScreenContent(
    amount: String,
    users: List<User>,
    selectedUserId: Long?,
    formError: String?,
    onAmountChange: (String) -> Unit,
    onUserSelected: (Long) -> Unit,
    onSubmit: () -> Unit,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        CustomGeneralTopBar(
            title = UIConstants.GENERAL_TOP_BAR_TITLE_NEW_SETTLEMENT,
            onBackClick = onBackClick,
            onActionClick = onSubmit,
            showCreateButton = false
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(56.dp))

            Text(
                text = UIConstants.NEW_SETTLEMENT_SCREEN_TITLE,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF1F3A28)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = UIConstants.NEW_SETTLEMENT_SCREEN_SUBTITLE,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = UIConstants.NEW_SETTLEMENT_PAY_TO_LABEL,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F3A28),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            users.forEach { user ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = user.id == selectedUserId,
                        onClick = { onUserSelected(user.id) }
                    )

                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            GeneralTextField(
                value = amount,
                onValueChange = onAmountChange,
                label = UIConstants.NEW_SETTLEMENT_AMOUNT_LABEL
            )

            if (formError != null) {
                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = formError,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = onSubmit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent
                ),
                contentPadding = PaddingValues(),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    FairPartnerPrimary,
                                    FairPartnerSecondary,
                                    FairPartnerTertiary
                                )
                            ),
                            shape = RoundedCornerShape(18.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = UIConstants.NEW_SETTLEMENT_CREATE_BUTTON,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }
    }

}