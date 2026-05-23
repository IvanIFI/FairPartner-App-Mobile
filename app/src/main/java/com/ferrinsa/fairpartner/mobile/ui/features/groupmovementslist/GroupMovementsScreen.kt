package com.ferrinsa.fairpartner.mobile.ui.features.groupmovementslist

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.domain.model.Balance
import com.ferrinsa.fairpartner.mobile.domain.model.Expense
import com.ferrinsa.fairpartner.mobile.domain.model.ExpensesAndBalance
import com.ferrinsa.fairpartner.mobile.domain.model.GroupUser
import com.ferrinsa.fairpartner.mobile.domain.model.Payer
import com.ferrinsa.fairpartner.mobile.domain.model.Settlement
import com.ferrinsa.fairpartner.mobile.domain.model.User
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun GroupMovementsScreen(
    groupId: Long,
    groupName: String,
    onSettleClick: () -> Unit,
    onGroupSettingsClick: () -> Unit,
    onExpenseClick: (Long) -> Unit,
    onSettlementClick: (Long) -> Unit,
    viewModel: GroupMovementsScreenViewModel = hiltViewModel()
) {
    GroupMovementsScreenContent(
        uiState = viewModel.uiState,
        groupName = groupName,
        currentUserId = viewModel.currentUserId,
        onLoad = { viewModel.loadExpenses(groupId) },
        onSettleClick = onSettleClick,
        onExpenseClick = onExpenseClick,
        onSettlementClick = onSettlementClick,
        onGroupSettingsClick = onGroupSettingsClick
    )
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun ExpenseScreenPreview() {
    FairPartnerTheme {
        GroupMovementsScreenContent(
            uiState = UiState.Success(
                ExpensesAndBalance(
                    expenses = listOf(
                        Expense(
                            id = 1,
                            name = "Gasolina",
                            description = "Viaje fin de semana",
                            icon = null,
                            createdDate = "2026-03-27T12:30:00Z",
                            amount = 50.0,
                            payer = Payer(
                                id = 1,
                                name = "Ivan"
                            )
                        ),
                        Expense(
                            id = 2,
                            name = "Supermercado",
                            description = "Compra semanal",
                            icon = null,
                            createdDate = "2026-03-26T12:30:00Z",
                            amount = 60.0,
                            payer = Payer(
                                id = 2,
                                name = "Eva"
                            )
                        ),
                        Expense(
                            id = 3,
                            name = "Cena",
                            description = "Restaurante",
                            icon = null,
                            createdDate = "2026-03-25T12:30:00Z",
                            amount = 42.5,
                            payer = Payer(
                                id = 2,
                                name = "Eva"
                            )
                        )
                    ),
                    settlements = listOf(
                        Settlement(
                            id = 1,
                            expenseGroupId = 3,
                            fromUser = GroupUser(
                                id = 1,
                                name = "Ivan"
                            ),
                            toUser = GroupUser(
                                id = 2,
                                name = "Eva"
                            ),
                            amount = 20.0,
                            createdDate = "2026-03-28T12:30:00Z"
                        ),
                        Settlement(
                            id = 2,
                            expenseGroupId = 3,
                            fromUser = GroupUser(
                                id = 2,
                                name = "Eva"
                            ),
                            toUser = GroupUser(
                                id = 1,
                                name = "Ivan"
                            ),
                            amount = 15.0,
                            createdDate = "2026-03-26T12:30:00Z"
                        )
                    ),
                    balances = listOf(
                        Balance(
                            user = User(
                                id = 1,
                                name = "Ivan",
                                email = "ivan@example.com",
                                roles = emptyList(),
                                token = ""
                            ),
                            balance = -10.0
                        )
                    )
                )
            ),
            groupName = "GASTOS CASA",
            currentUserId = 1L,
            onLoad = {},
            onSettleClick = {},
            onGroupSettingsClick = {},
            onExpenseClick = {},
            onSettlementClick = {}
        )
    }
}