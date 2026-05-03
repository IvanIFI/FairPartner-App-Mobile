package com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.expensegroupdetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.ErrorContent
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseGroup
import com.ferrinsa.fairpartner.mobile.domain.model.GroupUser
import com.ferrinsa.fairpartner.mobile.ui.components.ConfirmDeleteDialog
import com.ferrinsa.fairpartner.mobile.ui.components.LoadingOverlay
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun ExpenseGroupDetailScreen(
    groupId: Long,
    viewModel: ExpenseGroupDetailScreenViewModel = hiltViewModel(),
    onBackClick: () -> Unit,
    onNavigateToGroups: () -> Unit
) {
    val uiState = viewModel.uiState
    val showDialog = viewModel.showDeleteDialog

    LaunchedEffect(groupId) {
        viewModel.loadGroup(groupId)
    }

    if (showDialog) {
        ConfirmDeleteDialog(
            title = "Eliminar grupo",
            message = "¿Seguro que quieres eliminar este grupo?",
            onConfirm = {
                viewModel.onDeleteDismiss()
                viewModel.deleteGroup(groupId)
                onNavigateToGroups()
            },
            onDismiss = {
                viewModel.onDeleteDismiss()
            }
        )
    }

    when (uiState) {
        is UiState.Loading -> LoadingOverlay()

        is UiState.Error -> {
            ErrorContent(
                message = uiState.message,
                onRetry = { viewModel.loadGroup(groupId) }
            )
        }

        is UiState.Success -> {
            ExpenseGroupDetailScreenContent(
                group = uiState.data,
                onBackClick = onBackClick,
                onEditClick = { /* TODO */ },
                onAddUserClick = { /* TODO */ },
                onDeleteClick = { viewModel.onDeleteClick() }
            )
        }

        else -> {}
    }
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun ExpenseGroupDetailScreenContentPreview() {
    FairPartnerTheme {
        ExpenseGroupDetailScreenContent(
            group = ExpenseGroup(
                id = 1,
                name = "Grupo casa",
                description = "Gastos compartidos",
                icon = "icon",
                users = listOf(
                    GroupUser(1, "Ivan"),
                    GroupUser(2, "Eva")
                )
            ),
            onBackClick = {},
            onEditClick = {},
            onAddUserClick = {},
            onDeleteClick = {}
        )
    }
}