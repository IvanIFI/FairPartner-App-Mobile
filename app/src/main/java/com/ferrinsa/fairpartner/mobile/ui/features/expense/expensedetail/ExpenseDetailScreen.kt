package com.ferrinsa.fairpartner.mobile.ui.features.expense.expensedetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseDetail
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseShareDetail
import com.ferrinsa.fairpartner.mobile.domain.model.Payer
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.dialogs.ConfirmDeleteDialog
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.ErrorContent
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.LoadingOverlay
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun ExpenseDetailScreen(
    expenseId: Long,
    viewModel: ExpenseDetailScreenViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val uiState = viewModel.uiState
    val showDialog = viewModel.showDeleteDialog

    LaunchedEffect(expenseId) {
        viewModel.loadExpense(expenseId)
    }

    if (showDialog) {
        ConfirmDeleteDialog(
            title = UIConstants.DELETE_EXPENSE_DIALOG_TITLE,
            message = UIConstants.DELETE_EXPENSE_DIALOG_MESSAGE,
            onConfirm = {
                viewModel.onDeleteDismiss()
                viewModel.deleteExpense(expenseId)
                onBack()
            },
            onDismiss = {
                viewModel.onDeleteDismiss()
            }
        )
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
                onBackClick = onBack,
                onDeleteClick = { viewModel.onDeleteClick() },
                onEditClick = { /* TODO */ }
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
                createdDate = "2026-04-24T12:30:00Z",
                amount = 50.0,
                payer = Payer(
                    id = 2,
                    name = "eva"
                ),
                expenseShares = listOf(
                    ExpenseShareDetail(1, "ivan", 20.0),
                    ExpenseShareDetail(2, "eva        ", 30.0)
                )
            ),
            onBackClick = {},
            onDeleteClick = {},
            onEditClick = {}
        )
    }
}