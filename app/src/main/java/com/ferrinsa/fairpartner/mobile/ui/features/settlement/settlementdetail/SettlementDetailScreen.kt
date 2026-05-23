package com.ferrinsa.fairpartner.mobile.ui.features.settlement.settlementdetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.GroupUser
import com.ferrinsa.fairpartner.mobile.domain.model.Settlement
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.dialogs.ConfirmDeleteDialog
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.ErrorContent
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.LoadingOverlay
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun SettlementDetailScreen(
    settlementId: Long,
    viewModel: SettlementDetailViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val uiState = viewModel.uiState
    val showDialog = viewModel.showDeleteDialog

    LaunchedEffect(settlementId) {
        viewModel.loadSettlement(settlementId)
    }

    if (showDialog) {
        ConfirmDeleteDialog(
            title = UIConstants.DELETE_SETTLEMENT_DIALOG_TITLE,
            message = UIConstants.DELETE_SETTLEMENT_DIALOG_MESSAGE,
            onConfirm = {
                viewModel.onDeleteDismiss()
                viewModel.deleteSettlement(settlementId)
                onBack()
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
                onRetry = { viewModel.loadSettlement(settlementId) }
            )
        }

        is UiState.Success -> {
            SettlementDetailScreenContent(
                settlement = uiState.data,
                onBackClick = onBack,
                onEditClick = { /* TODO */ },
                onDeleteClick = { viewModel.onDeleteClick() }
            )
        }

        else -> {}
    }
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun SettlementDetailScreenContentPreview() {
    FairPartnerTheme {
        SettlementDetailScreenContent(
            settlement = Settlement(
                id = 1,
                expenseGroupId = 3,
                fromUser = GroupUser(1, "Ivan"),
                toUser = GroupUser(2, "Eva"),
                amount = 20.0,
                createdDate = "2026-04-24T12:30:00Z"
            ),
            onBackClick = {},
            onEditClick = {},
            onDeleteClick = {}
        )
    }
}