package com.ferrinsa.fairpartner.mobile.ui.features.groupmovementslist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.ExpensesAndBalance
import com.ferrinsa.fairpartner.mobile.domain.model.GroupMovement
import com.ferrinsa.fairpartner.mobile.domain.model.getMovements
import com.ferrinsa.fairpartner.mobile.domain.model.getUserBalanceText
import com.ferrinsa.fairpartner.mobile.domain.model.shouldShowSettle
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.cards.EmptyStateContentCard
import com.ferrinsa.fairpartner.mobile.ui.components.cards.ExpenseCard
import com.ferrinsa.fairpartner.mobile.ui.components.cards.SettlementCard
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.ErrorContent
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.LoadingOverlay

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun GroupMovementsScreenContent(
    uiState: UiState<ExpensesAndBalance>,
    groupName: String,
    currentUserId: Long?,
    onLoad: () -> Unit,
    onSettleClick: () -> Unit,
    onGroupSettingsClick: () -> Unit,
    onExpenseClick: (Long) -> Unit,
    onSettlementClick: (Long) -> Unit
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
                    onRetry = onLoad
                )
            }

            is UiState.Success -> {
                ExpenseContent(
                    data = uiState.data,
                    groupName = groupName,
                    currentUserId = currentUserId,
                    onSettleClick = onSettleClick,
                    onGroupSettingsClick = onGroupSettingsClick,
                    onExpenseClick = onExpenseClick,
                    onSettlementClick = onSettlementClick
                )
            }

            else -> {}
        }
    }
}

@Composable
fun ExpenseContent(
    data: ExpensesAndBalance,
    groupName: String,
    currentUserId: Long?,
    onSettleClick: () -> Unit,
    onGroupSettingsClick: () -> Unit,
    onExpenseClick: (Long) -> Unit,
    onSettlementClick: (Long) -> Unit
) {
    val shouldShowSettle = currentUserId?.let { data.shouldShowSettle(it) } ?: false
    val movements = data.getMovements()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = groupName,
                style = MaterialTheme.typography.titleMedium
            )

            Row {
                IconButton(onClick = { onGroupSettingsClick() }) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = UIConstants.UPDATE_GROUP_BUTTON
                    )
                }

                IconButton(onClick = { /* TODO: exportar a excel */ }) {
                    Icon(
                        imageVector = Icons.Default.Description,
                        contentDescription = UIConstants.EXPORT_BUTTON
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card {
                Text(
                    text = currentUserId?.let {
                        data.getUserBalanceText(it)
                    } ?: "",
                    modifier = Modifier.padding(8.dp)
                )
            }

            Button(
                onClick = onSettleClick,
                enabled = shouldShowSettle
            ) {
                Text(UIConstants.NEW_SETTLEMENT_BUTTON)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            if (movements.isEmpty()) {
                EmptyStateContentCard(
                    title = UIConstants.EMPTY_MOVEMENTS_TITLE,
                    message = UIConstants.EMPTY_MOVEMENTS_MESSAGE
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(movements) { movement ->
                        when (movement) {
                            is GroupMovement.ExpenseMovement -> {
                                ExpenseCard(
                                    expense = movement.expense,
                                    onClick = { onExpenseClick(movement.expense.id) }
                                )
                            }

                            is GroupMovement.SettlementMovement -> {
                                SettlementCard(
                                    settlement = movement.settlement,
                                    onClick = {
                                        onSettlementClick(movement.settlement.id)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}