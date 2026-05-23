package com.ferrinsa.fairpartner.mobile.ui.features.expense.newexpense

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.dialogs.ErrorDialog
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.LoadingOverlay
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewExpenseScreen(
    groupId: Long,
    viewModel: NewExpenseViewModel = hiltViewModel(),
    onBackClick: () -> Unit
) {
    val showSheet = viewModel.showPayerSheet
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
        NewExpenseScreenContent(
            title = viewModel.title,
            description = viewModel.description,
            amount = viewModel.amount,
            selectedPayerName = viewModel.users
                .firstOrNull { it.id == viewModel.selectedUserId }
                ?.name,
            splitType = viewModel.splitType,
            users = viewModel.users,
            manualAmounts = viewModel.manualAmounts,
            onTitleChange = viewModel::onTitleChange,
            onDescriptionChange = viewModel::onDescriptionChange,
            onAmountChange = viewModel::onExpenseAmountChange,
            onSubmit = { viewModel.createExpense(groupId) },
            onBackClick = onBackClick,
            onSelectPayerClick = { viewModel.openPayerSheet() },
            formError = viewModel.formError
        )

        if (uiState is UiState.Loading) {
            LoadingOverlay()
        }
    }

    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = { viewModel.closePayerSheet() }
        ) {
            PayerBottomSheet(
                users = viewModel.users,
                selectedUserId = viewModel.selectedUserId,
                splitType = viewModel.splitType,
                manualAmounts = viewModel.manualAmounts,
                onUserSelected = viewModel::onUserSelected,
                onSplitTypeSelected = viewModel::onSplitTypeSelected,
                onAmountChange = viewModel::onUserAmountChange,
                onConfirm = {
                    if (viewModel.confirmPayer()) {
                        viewModel.closePayerSheet()
                    }
                },
                errorMessage = viewModel.payerError
            )
        }
    }
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun NewExpensePreview() {
    FairPartnerTheme {
        NewExpenseScreenContent(
            title = "",
            description = "",
            amount = "",
            selectedPayerName = "Ivan",
            splitType = SplitType.EQUAL,
            onTitleChange = {},
            onDescriptionChange = {},
            onAmountChange = {},
            onSubmit = {},
            onBackClick = {},
            onSelectPayerClick = {},
            formError = "Error de ejemplo",
            users = emptyList(),
            manualAmounts = emptyMap(),
        )
    }
}