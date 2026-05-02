package com.ferrinsa.fairpartner.mobile.ui.features.expense.expenseslist

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.domain.model.Balance
import com.ferrinsa.fairpartner.mobile.domain.model.Expense
import com.ferrinsa.fairpartner.mobile.domain.model.ExpensesAndBalance
import com.ferrinsa.fairpartner.mobile.domain.model.User
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun ExpenseScreen(
    groupId: Long,
    groupName: String,
    onSettleClick: () -> Unit,
    viewModel: ExpenseViewModel = hiltViewModel()
) {
    ExpenseScreenContent(
        uiState = viewModel.uiState,
        groupName = groupName,
        currentUserId = viewModel.currentUserId,
        onLoad = { viewModel.loadExpenses(groupId) },
        onSettleClick = onSettleClick
    )
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun ExpenseScreenPreview() {
    FairPartnerTheme {
        ExpenseScreenContent(
            uiState = UiState.Success(
                ExpensesAndBalance(
                    expenses = listOf(
                        Expense(
                            1,
                            "Gasolina",
                            "Viaje fin de semana",
                            null,
                            "2026-03-27",
                            50.0
                        ),
                        Expense(
                            2,
                            "Supermercado",
                            "Compra semanal",
                            null,
                            "2026-03-27",
                            60.0
                        )
                    ),
                    balances = listOf(
                        Balance(
                            user = User(
                                1,
                                "Ivan",
                                "ivan@example.com",
                                emptyList(),
                                ""
                            ),
                            balance = -10.0
                        )
                    )
                )
            ),
            groupName = "GASTOS CASA",
            currentUserId = 1L,
            onLoad = {},
            onSettleClick = {}
        )
    }
}