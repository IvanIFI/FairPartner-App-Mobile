package com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.expensegroupslist

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseGroup
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun ExpenseGroupScreen(
    viewModel: ExpenseGroupViewModel = hiltViewModel(),
    onGroupClick: (ExpenseGroup) -> Unit
) {
    ExpenseGroupScreenContent(
        uiState = viewModel.uiState,
        onLoad = { viewModel.loadGroups() },
        onGroupClick = onGroupClick
    )
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun ExpenseGroupPreview() {
    FairPartnerTheme {
        ExpenseGroupScreenContent(
            uiState = UiState.Success(
                listOf(
                    ExpenseGroup(1, "Grupo 1", "Descripción", null, emptyList()),
                    ExpenseGroup(2, "Grupo 2", "Descripción", null, emptyList())
                )
            ),
            onLoad = {},
            onGroupClick = {}
        )
    }
}
