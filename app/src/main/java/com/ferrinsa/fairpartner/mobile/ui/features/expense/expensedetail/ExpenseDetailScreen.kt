package com.ferrinsa.fairpartner.mobile.ui.features.expense.expensedetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseDetail
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseShareDetail
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.ErrorContent
import com.ferrinsa.fairpartner.mobile.ui.components.LoadingOverlay
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun ExpenseDetailScreen(
    expenseId: Long,
    viewModel: ExpenseDetailScreenViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val uiState = viewModel.uiState

    LaunchedEffect(expenseId) {
        viewModel.loadExpense(expenseId)
    }

    when (uiState) {
        is UiState.Loading -> LoadingOverlay()

        is UiState.Error -> {
            ErrorContent(
                message = uiState.message,
                onRetry = { viewModel.loadExpense(expenseId) }
            )
        }

        is UiState.Success -> {
            ExpenseDetailScreenContent(
                expense = uiState.data,
                onDeleteClick = { /* TODO */ },
                onEditClick = { /* opcional */ }
            )
        }

        else -> {}
    }
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun ExpenseDetailScreenContentPreview() {
    FairPartnerTheme {
        ExpenseDetailScreenContent(
            expense = ExpenseDetail(
                id = 1,
                name = "Gasolina",
                description = "Viaje",
                icon = "default_icon",
                createdDate = "2026-04-24",
                amount = 50.0,
                payerId = 2,
                expenseShares = listOf(
                    ExpenseShareDetail(1, "ivan@example.com", 20.0),
                    ExpenseShareDetail(2, "eva@example.com", 30.0)
                )
            ),
            onDeleteClick = {},
            onEditClick = {}
        )
    }
}