package com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.expensegroupdetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseGroup
import com.ferrinsa.fairpartner.mobile.domain.model.GroupUser
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.dialogs.ConfirmDeleteDialog
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.ErrorContent
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.LoadingOverlay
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
            title = UIConstants.DELETE_GROUP_DIALOG_TITLE,
            message = UIConstants.DELETE_GROUP_DIALOG_MESSAGE,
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