package com.ferrinsa.fairpartner.mobile.ui.navigation

import android.net.Uri

sealed class NavRoutes(val route: String) {

    // AUTH ROUTES
    data object Login : NavRoutes("login")
    data object Register : NavRoutes("register")

    // ACCOUNT ROUTES
    data object Account : NavRoutes("account")

    // GROUP ROUTES
    data object Groups : NavRoutes("groups")
    data object CreateGroup : NavRoutes("create_group")

    data object DetailGroup : NavRoutes("detail_group/{groupId}") {
        fun createRoute(groupId: Long) = "detail_group/$groupId"
    }

    data object UpdateGroup : NavRoutes("update_group")

    // GROUP MOVEMENT ROUTES
    data object Expenses : NavRoutes("expenses/{groupId}/{groupName}") {
        fun createRoute(groupId: Long, groupName: String): String {
            return "expenses/$groupId/${Uri.encode(groupName)}"
        }
    }

    // EXPENSE ROUTES
    data object CreateExpense : NavRoutes("create_expense/{groupId}") {
        fun createRoute(groupId: Long): String {
            return "create_expense/$groupId"
        }
    }

    data object DetailExpense : NavRoutes("detail_expense/{expenseId}") {
        fun createRoute(expenseId: Long) = "detail_expense/$expenseId"
    }

    data object UpdateExpense : NavRoutes("update_expense")

    // SETTLEMENT ROUTES
    data object CreateSettlement : NavRoutes("create_settlement/{groupId}") {
        fun createRoute(groupId: Long): String {
            return "create_settlement/$groupId"
        }
    }

    data object DetailSettlement : NavRoutes("detail_settlement/{settlementId}") {
        fun createRoute(settlementId: Long) = "detail_settlement/$settlementId"
    }

    // INVITATION ROUTES
    data object Invitation : NavRoutes("invitation")
}