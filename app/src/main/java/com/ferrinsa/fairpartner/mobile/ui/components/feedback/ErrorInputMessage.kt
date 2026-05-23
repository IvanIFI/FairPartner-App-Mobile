package com.ferrinsa.fairpartner.mobile.ui.components.feedback

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun ErrorInputMessage(message: String) {
    Text(
        text = message,
        color = MaterialTheme.colorScheme.error
    )
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun ErrorInputMessagePreview() {
    FairPartnerTheme {
        ErrorInputMessage(
            message = "Este campo es obligatorio"
        )
    }
}