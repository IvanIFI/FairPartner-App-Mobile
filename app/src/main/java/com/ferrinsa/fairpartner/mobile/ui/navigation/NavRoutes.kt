package com.ferrinsa.fairpartner.mobile.ui.navigation

import android.net.Uri

sealed class NavRoutes(val route: String) {

    data object Register : NavRoutes("register")
    data object Login : NavRoutes("login")

    data object Account : NavRoutes("account")

    //EXPENSES GROUP ROUTES
    data object Groups : NavRoutes("groups")
    data object CreateGroup : NavRoutes("create_group")

    data object DetailGroup : NavRoutes("detail_group/{groupId}") {
        fun createRoute(groupId: Long) = "detail_group/$groupId"
    }

    data object UpdateGroup : NavRoutes("update_group")

    //EXPENSES ROUTES
    data object Expenses : NavRoutes("expenses/{groupId}/{groupName}") {
        fun createRoute(groupId: Long, groupName: String): String {
            return "expenses/$groupId/${Uri.encode(groupName)}"
        }
    }
    data object CreateExpense : NavRoutes("create_expense/{groupId}") {
        fun createRoute(groupId: Long): String {
            return "create_expense/$groupId"
        }
    }

    data object DetailExpense : NavRoutes("detail_expense/{expenseId}") {
        fun createRoute(expenseId: Long) = "detail_expense/$expenseId"
    }

    data object UpdateExpense : NavRoutes("update_expense")

    data object Invitation : NavRoutes("invitation")

    //SETTLEMENT ROUTES
    data object CreateSettlement : NavRoutes("create_settlement/{groupId}") {
        fun createRoute(groupId: Long): String {
            return "create_settlement/$groupId"
        }
    }

    data object DetailSettlement : NavRoutes("detail_settlement/{settlementId}") {
        fun createRoute(settlementId: Long) = "detail_settlement/$settlementId"
    }

}