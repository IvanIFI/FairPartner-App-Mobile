package com.ferrinsa.fairpartner.mobile.domain.model

import java.time.Instant

data class ExpensesAndBalance(
    val expenses: List<Expense>,
    val settlements: List<Settlement> = emptyList(),
    val balances: List<Balance>
)

fun ExpensesAndBalance.getUserBalance(userId: Long): Double {
    return balances.find { it.user.id == userId }?.balance ?: 0.0
}

fun ExpensesAndBalance.isUserBalancePositive(userId: Long): Boolean {
    return getUserBalance(userId) > 0
}

fun ExpensesAndBalance.isUserBalanceNegative(userId: Long): Boolean {
    return getUserBalance(userId) < 0
}

fun ExpensesAndBalance.shouldShowSettle(userId: Long): Boolean {
    val balance = getUserBalance(userId)
    return balance < 0
}

fun ExpensesAndBalance.getMovements(): List<GroupMovement> {
    return (expenses.map { GroupMovement.ExpenseMovement(it) } +
            settlements.map { GroupMovement.SettlementMovement(it) })
        .sortedByDescending { movement ->
            when (movement) {
                is GroupMovement.ExpenseMovement ->
                    Instant.parse(movement.expense.createdDate)

                is GroupMovement.SettlementMovement ->
                    Instant.parse(movement.settlement.createdDate)
            }
        }
}