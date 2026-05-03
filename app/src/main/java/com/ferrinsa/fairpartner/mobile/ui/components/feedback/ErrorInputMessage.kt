package com.ferrinsa.fairpartner.mobile.ui.components.feedback

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun ErrorInputMessage(message: String) {
    Text(
        text = message,
        color = Color.Red
    )
}