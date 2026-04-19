package com.ferrinsa.fairpartner.mobile.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ferrinsa.fairpartner.mobile.ui.components.layout.MainScaffold
import com.ferrinsa.fairpartner.mobile.ui.features.auth.login.LoginScreen
import com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.ExpenseGroupScreen

@Composable
fun AppNavigation() {

    //TODO: Implementar el token para que no siempre empiece el login

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.Login.route
    ) {

        composable(NavRoutes.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(NavRoutes.Groups.route) {
                        popUpTo(NavRoutes.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.Register.route) {
            // TODO RegisterScreen
        }

        composable(NavRoutes.Account.route) {
            // TODO AccountScreen
        }

        composable(NavRoutes.Groups.route) {
            MainScaffold(
                onProfileClick = {
                    // TODO navegación perfil
                }
            ) {
                ExpenseGroupScreen()
            }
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

        composable(NavRoutes.Invitation.route) {
            // TODO InvitationScreen
        }

        composable(NavRoutes.Settlement.route) {
            // TODO SettlementScreen
        }
    }
}