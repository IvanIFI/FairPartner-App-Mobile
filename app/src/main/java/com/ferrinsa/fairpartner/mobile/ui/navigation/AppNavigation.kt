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
import com.ferrinsa.fairpartner.mobile.ui.features.expense.expensedetail.ExpenseDetailScreen
import com.ferrinsa.fairpartner.mobile.ui.features.expense.newexpense.NewExpenseScreen
import com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.expensegroupdetail.ExpenseGroupDetailScreen
import com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.expensegroupslist.ExpenseGroupScreen
import com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.newexpensegroup.NewExpenseGroupScreen
import com.ferrinsa.fairpartner.mobile.ui.features.groupmovementslist.GroupMovementsScreen
import com.ferrinsa.fairpartner.mobile.ui.features.settlement.newsettlement.NewSettlementScreen
import com.ferrinsa.fairpartner.mobile.ui.features.settlement.settlementdetail.SettlementDetailScreen

@Composable
fun AppNavigation() {

    //TODO: Implementar el token para que no siempre empiece el login

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.Login.route
    ) {

        // AUTH ROUTES
        composable(NavRoutes.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(NavRoutes.Groups.route) {
                        popUpTo(NavRoutes.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(NavRoutes.Register.route)
                }
            )
        }

        composable(NavRoutes.Register.route) {
            // TODO RegisterScreen
        }

        // ACCOUNT ROUTES
        composable(NavRoutes.Account.route) {
            // TODO AccountScreen
        }

        // GROUP ROUTES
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
            NewExpenseGroupScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = NavRoutes.DetailGroup.route,
            arguments = listOf(
                navArgument("groupId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val groupId = requireNotNull(
                backStackEntry.arguments?.getLong("groupId")
            )

            ExpenseGroupDetailScreen(
                groupId = groupId,
                onBackClick = {
                    navController.popBackStack()
                },
                onNavigateToGroups = {
                    navController.navigate(NavRoutes.Groups.route) {
                        popUpTo(NavRoutes.Groups.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(NavRoutes.UpdateGroup.route) {
            // TODO UpdateGroupScreen
        }

        // GROUP MOVEMENT ROUTES
        composable(
            route = NavRoutes.Expenses.route,
            arguments = listOf(
                navArgument("groupId") { type = NavType.LongType },
                navArgument("groupName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val groupId = requireNotNull(backStackEntry.arguments?.getLong("groupId"))
            val groupName = Uri.decode(
                backStackEntry.arguments?.getString("groupName") ?: ""
            )

            MainScaffold(
                fabConfig = FabConfig(
                    text = UIConstants.FAB_NEW_EXPENSE,
                    onClick = {
                        navController.navigate(
                            NavRoutes.CreateExpense.createRoute(groupId)
                        )
                    }
                )
            ) {
                GroupMovementsScreen(
                    groupId = groupId,
                    groupName = groupName,
                    onSettleClick = {
                        navController.navigate(
                            NavRoutes.CreateSettlement.createRoute(groupId)
                        )
                    },
                    onGroupSettingsClick = {
                        navController.navigate(
                            NavRoutes.DetailGroup.createRoute(groupId)
                        )
                    },
                    onExpenseClick = { expenseId ->
                        navController.navigate(
                            NavRoutes.DetailExpense.createRoute(expenseId)
                        )
                    },
                    onSettlementClick = { settlementId ->
                        navController.navigate(
                            NavRoutes.DetailSettlement.createRoute(settlementId)
                        )
                    }
                )
            }
        }

        // EXPENSE ROUTES
        composable(
            route = NavRoutes.CreateExpense.route,
            arguments = listOf(
                navArgument("groupId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val groupId = requireNotNull(backStackEntry.arguments?.getLong("groupId"))
            NewExpenseScreen(
                groupId = groupId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = NavRoutes.DetailExpense.route,
            arguments = listOf(
                navArgument("expenseId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val expenseId = requireNotNull(
                backStackEntry.arguments?.getLong("expenseId")
            )
            ExpenseDetailScreen(
                expenseId = expenseId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(NavRoutes.UpdateExpense.route) {
            // TODO UpdateExpenseScreen
        }

        // SETTLEMENT ROUTES
        composable(
            route = NavRoutes.CreateSettlement.route,
            arguments = listOf(
                navArgument("groupId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getLong("groupId")
                ?: return@composable
            NewSettlementScreen(
                groupId = groupId,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = NavRoutes.DetailSettlement.route,
            arguments = listOf(
                navArgument("settlementId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val settlementId = requireNotNull(
                backStackEntry.arguments?.getLong("settlementId")
            )
            SettlementDetailScreen(
                settlementId = settlementId,
                onBack = { navController.popBackStack() }
            )
        }

        // INVITATION ROUTES
        composable(NavRoutes.Invitation.route) {
            // TODO InvitationScreen
        }
    }

}