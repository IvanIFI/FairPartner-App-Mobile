package com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.expensegroupdetail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseGroup
import com.ferrinsa.fairpartner.mobile.ui.components.layout.CustomGeneralTopBar

@Composable
fun ExpenseGroupDetailScreenContent(
    group: ExpenseGroup,
    onBackClick: () -> Unit,
    onEditClick: () -> Unit,
    onAddUserClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        CustomGeneralTopBar(
            title = UIConstants.GENERAL_TOP_BAR_TITLE_DETAIL_GRUP,
            onBackClick = onBackClick,
            onActionClick = {},
            showCreateButton = false
        )

        Text(
            text = group.name,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        group.description?.let { Text(text = it) }

        Spacer(modifier = Modifier.height(16.dp))

        Text(UIConstants.GROUP_DETAIL_PARTICIPANTS_TITLE)

        Spacer(modifier = Modifier.height(8.dp))

        group.users.forEach {
            Text("- ${it.name}")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onEditClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(UIConstants.GROUP_DETAIL_EDIT_BUTTON)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onAddUserClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(UIConstants.GROUP_DETAIL_ADD_USER_BUTTON)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onDeleteClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(UIConstants.GROUP_DETAIL_DELETE_BUTTON)
        }
    }
}