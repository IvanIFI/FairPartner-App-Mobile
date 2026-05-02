package com.ferrinsa.fairpartner.mobile.domain.model

data class ExpensesAndBalance(
    val expenses: List<Expense>,
    val settlements: List<Settlement> = emptyList(),
    val balances: List<Balance>
)

fun ExpensesAndBalance.getUserBalance(userId: Long): Double {
    return balances.find { it.user.id == userId }?.balance ?: 0.0
}

fun ExpensesAndBalance.getUserBalanceText(userId: Long): String {
    val userBalance = balances.find { it.user.id == userId }?.balance ?: 0.0
    return when {
        userBalance > 0 -> "Se te debe %.2f€".format(userBalance)
        userBalance < 0 -> "Debes %.2f€".format(-userBalance)
        else -> "No hay deudas"
    }
}

fun ExpensesAndBalance.shouldShowSettle(userId: Long): Boolean {
    val balance = getUserBalance(userId)
    return balance < 0
}

fun ExpensesAndBalance.getMovements(): List<GroupMovement> {
    return (expenses.map { GroupMovement.ExpenseMovement(it) } +
            settlements.map { GroupMovement.SettlementMovement(it) }
            ).sortedByDescending { it.createdDate }
}