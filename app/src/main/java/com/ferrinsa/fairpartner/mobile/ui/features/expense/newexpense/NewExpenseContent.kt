package com.ferrinsa.fairpartner.mobile.ui.features.expense.newexpense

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
import com.ferrinsa.fairpartner.mobile.ui.components.inputs.GeneralTextField
import com.ferrinsa.fairpartner.mobile.ui.components.layout.CustomGeneralTopBar
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerPrimary
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerSecondary
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTertiary

@Composable
fun NewExpenseScreenContent(
    title: String,
    description: String,
    amount: String,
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
            .background(Color.White)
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
            Spacer(modifier = Modifier.height(56.dp))

            Text(
                text = UIConstants.NEW_EXPENSE_SCREEN_TITLE,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF1F3A28)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = UIConstants.NEW_EXPENSE_SCREEN_SUBTITLE,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))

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