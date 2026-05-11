package com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.expensegroupslist

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ferrinsa.fairpartner.mobile.R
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(24.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_background_title_groups),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.20f))
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 16.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.78f))
                        .border(
                            width = 1.dp,
                            color =MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
                            shape = RoundedCornerShape(22.dp)
                        )
                        .padding(horizontal = 18.dp, vertical = 12.dp)
                ) {
                    Column {
                        Text(
                            text = UIConstants.GROUPS_SCREEN_TITLE,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 30.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Text(
                            text = UIConstants.GROUPS_SCREEN_SUBTITLE,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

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
}

@Composable
fun GroupList(
    groups: List<ExpenseGroup>,
    onGroupClick: (ExpenseGroup) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        if (groups.isEmpty()) {
            EmptyStateContentCard(
                title = UIConstants.EMPTY_GROUPS_TITLE,
                message = UIConstants.EMPTY_GROUPS_MESSAGE
            )
        } else {
            LazyColumn(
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

}

