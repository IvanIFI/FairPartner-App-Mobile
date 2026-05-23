package com.ferrinsa.fairpartner.mobile.ui.features.expense.newexpense

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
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
import com.ferrinsa.fairpartner.mobile.ui.utils.UtilsUI

@Composable
fun NewExpenseScreenContent(
    title: String,
    description: String,
    amount: String,
    selectedPayerName: String?,
    splitType: SplitType,
    users: List<User>,
    manualAmounts: Map<Long, String>,
    onTitleChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onAmountChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onBackClick: () -> Unit,
    onSelectPayerClick: () -> Unit,
    formError: String?
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp)
    ) {
        CustomGeneralTopBar(
            title = UIConstants.CREATE_TOPBAR_TITLE,
            actionText = UIConstants.CREATE_TOPBAR_ACTION_TEXT,
            onBackClick = onBackClick,
            onActionClick = onSubmit,
            showCreateButton = true
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = UIConstants.NEW_EXPENSE_SCREEN_TITLE,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = UIConstants.NEW_EXPENSE_SCREEN_SUBTITLE,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            GeneralTextField(
                value = title,
                onValueChange = onTitleChange,
                label = UIConstants.NEW_EXPENSE_TITLE_LABEL
            )

            Spacer(modifier = Modifier.height(14.dp))

            GeneralTextField(
                value = description,
                onValueChange = onDescriptionChange,
                label = UIConstants.NEW_EXPENSE_DESCRIPTION_LABEL,
                singleLine = false,
                height = 120.dp
            )

            Spacer(modifier = Modifier.height(14.dp))

            GeneralTextField(
                value = amount,
                onValueChange = onAmountChange,
                label = UIConstants.NEW_EXPENSE_AMOUNT_LABEL
            )

            Spacer(modifier = Modifier.height(18.dp))

            PayerSummaryCard(
                payerName = selectedPayerName,
                splitType = splitType,
                splitTypeText = when (splitType) {
                    SplitType.EQUAL -> UIConstants.EQUAL_TYPE_PAY
                    SplitType.MANUAL -> UIConstants.MANUAL_TYPE_PAY
                },
                users = users,
                manualAmounts = manualAmounts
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
                onClick = onSelectPayerClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent
                ),
                contentPadding = PaddingValues(),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 2.dp
                )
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
                            shape = RoundedCornerShape(18.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = UIConstants.CONFIG_PAYER_BUTTON,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }
    }
}

@Composable
private fun PayerSummaryCard(
    payerName: String?,
    splitType: SplitType,
    splitTypeText: String?,
    users: List<User>,
    manualAmounts: Map<Long, String>
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
        ),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = UIConstants.PAYER_SUMMARY_TITLE,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = UIConstants.PAYER_SUMMARY_PAYER_LABEL,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = payerName ?: UIConstants.PAYER_SUMMARY_NOT_SELECTED,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = UIConstants.PAYER_SUMMARY_SPLIT_LABEL,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = splitTypeText ?: UIConstants.PAYER_SUMMARY_NOT_SELECTED,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            if (splitType == SplitType.MANUAL && manualAmounts.isNotEmpty()) {
                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = UIConstants.PAYER_SUMMARY_MANUAL_AMOUNTS_LABEL,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    users.forEach { user ->
                        val userAmount = manualAmounts[user.id]

                        if (!userAmount.isNullOrBlank()) {
                            Text(
                                text = "${user.name}: ${UtilsUI.formatEuro(
                                    userAmount.toDoubleOrNull() ?: 0.0)}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}