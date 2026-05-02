package com.ferrinsa.fairpartner.mobile.ui.components.layout

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateTopBar(
    title: String,
    actionText: String,
    onBackClick: () -> Unit,
    onActionClick: () -> Unit,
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
                    contentDescription = "Volver"
                )
            }
        },

        actions = {
            TextButton(
                onClick = onActionClick,
                enabled = isActionEnabled
            ) {
                Text(text = actionText)
            }
        }
    )
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun CreateTopBarPreview() {
    CreateTopBar(
        title = "Añadir gasto",
        actionText = "Crear",
        onBackClick = {},
        onActionClick = {}
    )
}