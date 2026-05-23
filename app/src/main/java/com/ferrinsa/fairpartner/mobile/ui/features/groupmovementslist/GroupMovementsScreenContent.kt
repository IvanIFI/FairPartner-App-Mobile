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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.ui.utils.UtilsUI
import com.ferrinsa.fairpartner.mobile.domain.model.ExpensesAndBalance
import com.ferrinsa.fairpartner.mobile.domain.model.GroupMovement
import com.ferrinsa.fairpartner.mobile.domain.model.getMovements
import com.ferrinsa.fairpartner.mobile.domain.model.getUserBalance
import com.ferrinsa.fairpartner.mobile.domain.model.shouldShowSettle
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import com.ferrinsa.fairpartner.mobile.ui.components.cards.EmptyStateContentCard
import com.ferrinsa.fairpartner.mobile.ui.components.cards.ExpenseCard
import com.ferrinsa.fairpartner.mobile.ui.components.cards.SettlementCard
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.ErrorContent
import com.ferrinsa.fairpartner.mobile.ui.components.feedback.LoadingOverlay
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip

import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import com.ferrinsa.fairpartner.mobile.R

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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(5.dp)
        ) {
            GroupMovementsHeader(
                groupName = groupName,
                onGroupSettingsClick = onGroupSettingsClick
            )

            Spacer(modifier = Modifier.height(16.dp))

            when (uiState) {
                is UiState.Loading -> {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        LoadingOverlay()
                    }
                }

                is UiState.Error -> {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    ) {
                        ErrorContent(
                            message = uiState.message,
                            onRetry = onLoad
                        )
                    }
                }

                is UiState.Success -> {
                    MovementsContent(
                        data = uiState.data,
                        currentUserId = currentUserId,
                        onSettleClick = onSettleClick,
                        onExpenseClick = onExpenseClick,
                        onSettlementClick = onSettlementClick
                    )
                }

                else -> {}
            }
        }
    }
}

@Composable
fun MovementsContent(
    data: ExpensesAndBalance,
    currentUserId: Long?,
    onSettleClick: () -> Unit,
    onExpenseClick: (Long) -> Unit,
    onSettlementClick: (Long) -> Unit
) {
    val shouldShowSettle = currentUserId?.let { data.shouldShowSettle(it) } ?: false
    val movements = data.getMovements()
    val balance = currentUserId?.let { data.getUserBalance(it) } ?: 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(5.dp)
    ) {

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card {
                Text(
                    text = UtilsUI.buildBalanceAnnotatedText(balance),
                    modifier = Modifier.padding(8.dp),
                    fontWeight = FontWeight.Medium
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
                                val formattedExpense = movement.expense.copy(
                                    createdDate = UtilsUI.formatDate(movement.expense.createdDate)
                                )
                                ExpenseCard(
                                    expense = formattedExpense,
                                    onClick = { onExpenseClick(movement.expense.id) }
                                )
                            }

                            is GroupMovement.SettlementMovement -> {
                                val formattedSettlement = movement.settlement.copy(
                                    createdDate = UtilsUI.formatDate(movement.settlement.createdDate)
                                )
                                SettlementCard(
                                    settlement = formattedSettlement,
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

@Composable
private fun GroupMovementsHeader(
    groupName: String,
    onGroupSettingsClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clip(RoundedCornerShape(24.dp))
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_background_title_expense),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.20f))
        )

        Row(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(horizontal = 16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(22.dp))
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.78f))
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(22.dp)
                    )
                    .padding(horizontal = 18.dp, vertical = 12.dp)
            ) {
                Text(
                    text = groupName,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 26.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Row {
                IconButton(
                    onClick = onGroupSettingsClick,
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.78f))
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = UIConstants.UPDATE_GROUP_BUTTON,
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                IconButton(
                    onClick = { /* TODO: exportar a excel */ },
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.78f))
                ) {
                    Icon(
                        imageVector = Icons.Default.Description,
                        contentDescription = UIConstants.EXPORT_BUTTON,
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }

}