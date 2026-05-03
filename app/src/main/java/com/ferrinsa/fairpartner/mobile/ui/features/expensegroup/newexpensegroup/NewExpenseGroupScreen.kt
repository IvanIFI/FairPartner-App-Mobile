package com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.newexpensegroup

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.dialogs.ErrorDialog
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.LoadingOverlay
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun NewExpenseGroupScreen(
    viewModel: NewExpenseGroupScreenViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val uiState = viewModel.uiState

    when (uiState) {
        is UiState.Success -> {
            LaunchedEffect(uiState) {
                viewModel.resetState()
                onBack()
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
        NewExpenseGroupScreenContent(
            name = viewModel.name,
            description = viewModel.description,
            formError = viewModel.formError,
            onNameChange = viewModel::onNameChange,
            onDescriptionChange = viewModel::onDescriptionChange,
            onSubmit = { viewModel.createGroup() },
            onBackClick = onBack
        )

        if (uiState is UiState.Loading) {
            LoadingOverlay()
        }
    }

}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun CreateGroupContentPreview() {
    FairPartnerTheme {
        NewExpenseGroupScreenContent(
            name = "Grupo de prueba",
            description = "Descripción de ejemplo",
            formError = null,
            onNameChange = {},
            onDescriptionChange = {},
            onSubmit = {},
            onBackClick = {}
        )
    }
}