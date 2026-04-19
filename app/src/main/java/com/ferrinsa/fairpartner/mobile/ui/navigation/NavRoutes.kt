package com.ferrinsa.fairpartner.mobile.ui.navigation

sealed class NavRoutes(val route: String) {

    data object Register : NavRoutes("register")
    data object Login : NavRoutes("login")

    data object Account : NavRoutes("account")

    data object Groups : NavRoutes("groups")
    data object CreateGroup : NavRoutes("create_group")
    data object DetailGroup : NavRoutes("detail_group")
    data object UpdateGroup : NavRoutes("update_group")

    data object Expenses : NavRoutes("expenses")
    data object CreateExpense : NavRoutes("create_expense")
    data object DetailExpense : NavRoutes("detail_expense")
    data object UpdateExpense : NavRoutes("update_expense")

    data object Invitation : NavRoutes("invitation")

    data object Settlement : NavRoutes("settlement")
}