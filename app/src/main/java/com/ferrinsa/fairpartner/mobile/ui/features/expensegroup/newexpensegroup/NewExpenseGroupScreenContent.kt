package com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.newexpensegroup

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.ui.components.layout.CustomGeneralTopBar
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants


@Composable
fun NewExpenseGroupScreenContent(
    name: String,
    description: String,
    formError: String?,
    onNameChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onBackClick: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {

        CustomGeneralTopBar(
            title = UIConstants.GENERAL_TOP_BAR_TITLE_NEW_GROUP,
            onBackClick = onBackClick,
            onActionClick = onSubmit,
            showCreateButton = false
        )

        OutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            label = { Text(UIConstants.NEW_GROUP_NAME_LABEL) }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = description,
            onValueChange = onDescriptionChange,
            label = { Text(UIConstants.NEW_GROUP_DESCRIPTION_LABEL) }
        )

        if (formError != null) {
            Text(
                text = formError,
                color = Color.Red,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onSubmit) {
            Text(UIConstants.NEW_GROUP_CREATE_BUTTON)
        }
    }

}

