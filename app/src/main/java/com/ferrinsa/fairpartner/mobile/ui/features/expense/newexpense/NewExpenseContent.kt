package com.ferrinsa.fairpartner.mobile.ui.features.expense.newexpense

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.ui.components.layout.CustomGeneralTopBar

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
        modifier = Modifier.fillMaxSize()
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
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = title,
                onValueChange = onTitleChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text(UIConstants.NEW_EXPENSE_TITLE_LABEL) }
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = description,
                onValueChange = onDescriptionChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text(UIConstants.NEW_EXPENSE_DESCRIPTION_LABEL) }
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = amount,
                onValueChange = onAmountChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text(UIConstants.NEW_EXPENSE_AMOUNT_LABEL) }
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

            Button(
                onClick = onSelectPayerClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(UIConstants.CONFIG_PAYER_BUTTON)
            }

        }
    }
}