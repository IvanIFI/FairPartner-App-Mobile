package com.ferrinsa.fairpartner.mobile.ui.features.settlement.newsettlement

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.domain.model.User
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.dialogs.ErrorDialog
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.LoadingOverlay
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun NewSettlementScreen(
    groupId: Long,
    viewModel: NewSettlementScreenViewModel = hiltViewModel(),
    onBackClick: () -> Unit
) {
    val uiState = viewModel.uiState

    LaunchedEffect(groupId) {
        viewModel.loadGroup(groupId)
    }

    when (uiState) {
        is UiState.Success -> {
            LaunchedEffect(uiState) {
                viewModel.resetState()
                viewModel.clearForm()
                onBackClick()
            }
        }

        is UiState.Error -> {
            ErrorDialog(
                message = uiState.message,
                onDismiss = { viewModel.resetState() }
            )
        }

        else -> {}
    }

    Box {
        NewSettlementScreenContent(
            amount = viewModel.amount,
            users = viewModel.users,
            selectedUserId = viewModel.selectedUserId,
            formError = viewModel.formError,
            onAmountChange = viewModel::onAmountChange,
            onUserSelected = viewModel::onUserSelected,
            onSubmit = { viewModel.createSettlement(groupId) },
            onBackClick = onBackClick
        )

        if (uiState is UiState.Loading) {
            LoadingOverlay()
        }
    }

}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun NewSettlementScreenPreview() {
    FairPartnerTheme {
        NewSettlementScreenContent(
            amount = "20.00",
            users = listOf(
                User(
                    id = 1,
                    name = "Eva",
                    email = "",
                    roles = emptyList(),
                    token = ""
                )
            ),
            selectedUserId = 1L,
            formError = null,
            onAmountChange = {},
            onUserSelected = {},
            onSubmit = {},
            onBackClick = {}
        )
    }
}