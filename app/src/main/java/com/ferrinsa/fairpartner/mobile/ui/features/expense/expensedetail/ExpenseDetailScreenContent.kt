package com.ferrinsa.fairpartner.mobile.ui.features.expense.expensedetail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseDetail
import com.ferrinsa.fairpartner.mobile.ui.components.layout.CustomGeneralTopBar

@Composable
fun ExpenseDetailScreenContent(
    expense: ExpenseDetail,
    onBackClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onEditClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        CustomGeneralTopBar(
            title = UIConstants.GENERAL_TOP_BAR_TITLE_DETAIL_EXPENSE,
            onBackClick = onBackClick,
            onActionClick = {},
            showCreateButton = false
        )

        Text(
            text = expense.name,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(8.dp))

        expense.description?.let { Text(text = it) }

        Spacer(Modifier.height(8.dp))

        Text("${UIConstants.EXPENSE_DETAIL_TOTAL_PREFIX} ${expense.amount}€")

        Spacer(Modifier.height(16.dp))

        Text(UIConstants.EXPENSE_DETAIL_SPLIT_TITLE)

        Spacer(Modifier.height(8.dp))

        expense.expenseShares.forEach {
            Text("${it.email} → ${it.amount}€")
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = onEditClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(UIConstants.EXPENSE_DETAIL_EDIT_BUTTON)
        }

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = onDeleteClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(UIConstants.EXPENSE_DETAIL_DELETE_BUTTON)
        }
    }
}