package com.ferrinsa.fairpartner.mobile.ui.features.expense.newexpense

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.User
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

enum class SplitType {
    EQUAL,
    MANUAL
}

@Composable
fun PayerBottomSheet(
    users: List<User>,
    selectedUserId: Long?,
    splitType: SplitType,
    manualAmounts: Map<Long, String>,
    onUserSelected: (Long) -> Unit,
    onSplitTypeSelected: (SplitType) -> Unit,
    onAmountChange: (Long, String) -> Unit,
    onConfirm: () -> Unit,
    errorMessage: String?
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {

        Text(UIConstants.SELECT_PAYER_TITLE, style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(12.dp))

        users.forEach { user ->
            Row(modifier = Modifier.fillMaxWidth()) {
                RadioButton(
                    selected = user.id == selectedUserId,
                    onClick = { onUserSelected(user.id) }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(user.name)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(UIConstants.SELECT_PAY_TYPE_TITLE, style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            RadioButton(
                selected = splitType == SplitType.EQUAL,
                onClick = { onSplitTypeSelected(SplitType.EQUAL) }
            )
            Text(UIConstants.EQUAL_TYPE_PAY)

            Spacer(modifier = Modifier.width(16.dp))

            RadioButton(
                selected = splitType == SplitType.MANUAL,
                onClick = { onSplitTypeSelected(SplitType.MANUAL) }
            )
            Text(UIConstants.MANUAL_TYPE_PAY)
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (splitType == SplitType.MANUAL) {

            users.forEach { user ->

                OutlinedTextField(
                    value = manualAmounts[user.id] ?: "",
                    onValueChange = { onAmountChange(user.id, it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    label = { Text("${user.name} ${UIConstants.CURRENCY_LABEL_SUFFIX}") }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = Color.Red,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

        Button(
            onClick = onConfirm,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(UIConstants.CONFIRM_BUTTON_CONFIG_PAYER)
        }
    }
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun PayerBottomSheetPreview() {
    FairPartnerTheme {
        PayerBottomSheet(
            users = listOf(
                User(1, "Ivan", "ivan@example.com", emptyList(), ""),
                User(2, "Eva", "eva@example.com", emptyList(), "")
            ),
            selectedUserId = 1L,
            splitType = SplitType.MANUAL,
            manualAmounts = mapOf(
                1L to "20",
                2L to "80"
            ),
            onUserSelected = {},
            onSplitTypeSelected = {},
            onAmountChange = { _, _ -> },
            onConfirm = {},
            errorMessage = "Error de ejemplo"
        )
    }
}