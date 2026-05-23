package com.ferrinsa.fairpartner.mobile.ui.components.layout

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomGeneralTopBar(
    title: String,
    onBackClick: () -> Unit,
    showCreateButton: Boolean,
    actionText: String = UIConstants.ACTION_TEXT_CREATE_TOP_BAR,
    onActionClick: () -> Unit = {},
    isActionEnabled: Boolean = true
) {
    TopAppBar(
        modifier = Modifier.fillMaxWidth(),

        title = {
            Text(text = title)
        },

        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = UIConstants.BACK_BUTTON_DESCRIPTION
                )
            }
        },

        actions = {
            if (showCreateButton) {
                TextButton(
                    onClick = onActionClick,
                    enabled = isActionEnabled
                ) {
                    Text(text = actionText)
                }
            }
        }
    )
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun CreateTopBarWithActionPreview() {
    CustomGeneralTopBar(
        title = "Añadir gasto",
        onBackClick = {},
        showCreateButton = true,
        actionText = "Crear",
        onActionClick = {}
    )
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun CreateTopBarWithoutActionPreview() {
    CustomGeneralTopBar(
        title = "Detalle grupo",
        showCreateButton = false,
        onBackClick = {}
    )
}