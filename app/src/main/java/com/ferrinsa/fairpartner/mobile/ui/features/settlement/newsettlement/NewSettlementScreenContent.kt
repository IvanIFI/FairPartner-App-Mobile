package com.ferrinsa.fairpartner.mobile.ui.features.settlement.newsettlement

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.User
import com.ferrinsa.fairpartner.mobile.ui.components.layout.CustomGeneralTopBar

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
        modifier = Modifier.fillMaxSize()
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
                .padding(16.dp)
        ) {

            Spacer(modifier = Modifier.height(24.dp))

            Text(UIConstants.NEW_SETTLEMENT_PAY_TO_LABEL, style = MaterialTheme.typography.titleMedium)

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

                    Text(user.name)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = amount,
                onValueChange = onAmountChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text(UIConstants.NEW_SETTLEMENT_AMOUNT_LABEL) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (formError != null) {
                Text(
                    text = formError,
                    color = Color.Red,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onSubmit,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(UIConstants.NEW_SETTLEMENT_CREATE_BUTTON)
            }
        }
    }
}