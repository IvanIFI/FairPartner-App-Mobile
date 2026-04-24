package com.ferrinsa.fairpartner.mobile.ui.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.ui.common.FabConfig
import com.ferrinsa.fairpartner.mobile.ui.components.layout.MainScaffold
import com.ferrinsa.fairpartner.mobile.ui.features.auth.login.LoginScreen
import com.ferrinsa.fairpartner.mobile.ui.features.expense.ExpenseScreen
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
                fabConfig = FabConfig(
                    text = UIConstants.FAB_NEW_GROUP,
                    onClick = {
                        navController.navigate(NavRoutes.CreateGroup.route)
                    }
                )
            ) {
                ExpenseGroupScreen(
                    onGroupClick = { group ->
                        navController.navigate(
                            NavRoutes.Expenses.createRoute(group.id, group.name)
                        )
                    }
                )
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

        composable(
            route = NavRoutes.Expenses.route,
            arguments = listOf(
                navArgument("groupId") { type = NavType.LongType },
                navArgument("groupName") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val groupId = backStackEntry.arguments?.getLong("groupId") ?: 0L

            val groupName = Uri.decode(
                backStackEntry.arguments?.getString("groupName") ?: ""
            )

            MainScaffold(
                fabConfig = FabConfig(
                    text = UIConstants.FAB_NEW_EXPENSE,
                    onClick = {
                        navController.navigate(NavRoutes.CreateExpense.route)
                    }
                )
            ) {
                ExpenseScreen(
                    groupId = groupId,
                    groupName = groupName,
                    onSettleClick = {
                        navController.navigate(NavRoutes.Settlement.route)
                    }
                )
            }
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