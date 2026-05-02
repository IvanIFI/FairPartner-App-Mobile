package com.ferrinsa.fairpartner.mobile.domain.model

sealed class GroupMovement {

    abstract val createdDate: String

    data class ExpenseMovement(val expense: Expense) : GroupMovement() {
        override val createdDate: String = expense.createdDate
    }

    data class SettlementMovement(val settlement: Settlement) : GroupMovement() {
        override val createdDate: String = settlement.createdDate
    }

}