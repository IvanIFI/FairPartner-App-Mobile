package com.ferrinsa.fairpartner.mobile.ui.features.settlement.settlementdetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.domain.model.GroupUser
import com.ferrinsa.fairpartner.mobile.domain.model.Settlement
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.ErrorContent
import com.ferrinsa.fairpartner.mobile.ui.components.LoadingOverlay
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun SettlementDetailScreen(
    settlementId: Long,
    viewModel: SettlementDetailViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val uiState = viewModel.uiState

    LaunchedEffect(settlementId) {
        viewModel.loadSettlement(settlementId)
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
                onEditClick = { /* TODO */ },
                onDeleteClick = { /* TODO */ }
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
                createdDate = "2026-04-24"
            ),
            onEditClick = {},
            onDeleteClick = {}
        )
    }
}