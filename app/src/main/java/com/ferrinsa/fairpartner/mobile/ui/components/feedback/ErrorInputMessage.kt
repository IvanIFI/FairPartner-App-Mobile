package com.ferrinsa.fairpartner.mobile.ui.components.feedback

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun ErrorInputMessage(message: String) {
    Text(
        text = message,
        color = MaterialTheme.colorScheme.error
    )
}