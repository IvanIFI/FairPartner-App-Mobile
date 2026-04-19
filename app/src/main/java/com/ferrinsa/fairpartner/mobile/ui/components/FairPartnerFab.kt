package com.ferrinsa.fairpartner.mobile.ui.components

import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun FairPartnerFab(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ExtendedFloatingActionButton(
        onClick = onClick,
        modifier = modifier,
        text = { Text(text) },
        icon = {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = text
            )
        }
    )
}