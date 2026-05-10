package com.ferrinsa.fairpartner.mobile.ui.features.expense.newexpense

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.User
import com.ferrinsa.fairpartner.mobile.ui.components.inputs.GeneralTextField
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerPrimary
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerSecondary
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTertiary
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
            .background(Color.White)
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        Text(
            text = UIConstants.SELECT_PAYER_TITLE,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF1F3A28)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {

            users.forEach { user ->

                SelectableRow(
                    text = user.name,
                    selected = user.id == selectedUserId,
                    onClick = { onUserSelected(user.id) },
                    modifier = Modifier.weight(1f)
                )

            }

        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = UIConstants.SELECT_PAY_TYPE_TITLE,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1F3A28)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            SelectableRow(
                text = UIConstants.EQUAL_TYPE_PAY,
                selected = splitType == SplitType.EQUAL,
                onClick = { onSplitTypeSelected(SplitType.EQUAL) },
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(12.dp))

            SelectableRow(
                text = UIConstants.MANUAL_TYPE_PAY,
                selected = splitType == SplitType.MANUAL,
                onClick = { onSplitTypeSelected(SplitType.MANUAL) },
                modifier = Modifier.weight(1f)
            )
        }

        if (splitType == SplitType.MANUAL) {
            Spacer(modifier = Modifier.height(20.dp))

            users.forEach { user ->
                GeneralTextField(
                    value = manualAmounts[user.id] ?: "",
                    onValueChange = { onAmountChange(user.id, it) },
                    label = "${user.name} ${UIConstants.CURRENCY_LABEL_SUFFIX}"
                )

                Spacer(modifier = Modifier.height(10.dp))
            }
        }

        if (errorMessage != null) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onConfirm,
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
                    text = UIConstants.CONFIRM_BUTTON_CONFIG_PAYER,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}

@Composable
private fun SelectableRow(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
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