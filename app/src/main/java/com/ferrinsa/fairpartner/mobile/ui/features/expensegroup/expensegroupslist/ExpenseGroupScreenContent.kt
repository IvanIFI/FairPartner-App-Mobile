package com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.expensegroupslist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseGroup
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.cards.EmptyStateContentCard
import com.ferrinsa.fairpartner.mobile.ui.components.cards.GroupCard
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.ErrorContent
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.LoadingOverlay

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun ExpenseGroupScreenContent(
    uiState: UiState<List<ExpenseGroup>>,
    onLoad: () -> Unit,
    onGroupClick: (ExpenseGroup) -> Unit
) {

    val isRefreshing = uiState is UiState.Loading

    val pullRefreshState = rememberPullRefreshState(
        refreshing = isRefreshing,
        onRefresh = { onLoad() }
    )

    LaunchedEffect(Unit) {
        onLoad()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .pullRefresh(pullRefreshState)
    ) {

        when (uiState) {
            is UiState.Loading -> LoadingOverlay()
            is UiState.Error -> {
                ErrorContent(
                    message = uiState.message,
                    onRetry = { onLoad() }
                )
            }

            is UiState.Success -> {
                GroupList(
                    groups = uiState.data,
                    onGroupClick = onGroupClick
                )
            }

            else -> {}
        }

    }
}

@Composable
fun GroupList(
    groups: List<ExpenseGroup>,
    onGroupClick: (ExpenseGroup) -> Unit
) {
    if (groups.isEmpty()) {
        EmptyStateContentCard(
            title = UIConstants.EMPTY_GROUPS_TITLE,
            message = UIConstants.EMPTY_GROUPS_MESSAGE
        )
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(groups) { group ->
                GroupCard(
                    group = group,
                    onClick = { onGroupClick(group) }
                )
            }
        }
    }
}

