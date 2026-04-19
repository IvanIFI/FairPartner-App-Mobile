package com.ferrinsa.fairpartner.mobile.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.Login.route
    ) {

        // AUTH
        composable(NavRoutes.Login.route) {
            // TODO LoginScreen
        }

        composable(NavRoutes.Register.route) {
            // TODO RegisterScreen
        }

        // ACCOUNT
        composable(NavRoutes.Account.route) {
            // TODO AccountScreen
        }

        // GROUPS
        composable(NavRoutes.Groups.route) {
            // TODO ExpenseGroupScreen
        }

        composable(NavRoutes.CreateGroup.route) {
            // TODO CreateGroupScreen
        }

        composable(NavRoutes.DetailGroup.route) {
            // TODO DetailGroupScreen
        }

        composable(NavRoutes.UpdateGroup.route) {
            // TODO UpdateGroupScreen
        }

        // EXPENSES
        composable(NavRoutes.Expenses.route) {
            // TODO ExpensesScreen
        }

        composable(NavRoutes.CreateExpense.route) {
            // TODO CreateExpenseScreen
        }

        composable(NavRoutes.DetailExpense.route) {
            // TODO DetailExpenseScreen
        }

        composable(NavRoutes.UpdateExpense.route) {
            // TODO UpdateExpenseScreen
        }

        // INVITATION
        composable(NavRoutes.Invitation.route) {
            // TODO InvitationScreen
        }

        // SETTLEMENT
        composable(NavRoutes.Settlement.route) {
            // TODO SettlementScreen
        }
    }
}