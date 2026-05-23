package com.ferrinsa.fairpartner.mobile.ui.components.dialogs

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun ErrorDialog(
    title: String = UIConstants.ERROR_TITLE_DIALOG,
    message: String,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(UIConstants.CONFIRM_BUTTON_DIALOG)
            }
        },
        title = { Text(title) },
        text = { Text(message) }
    )
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun ErrorDialogPreview() {
    FairPartnerTheme {
        ErrorDialog(
            message = "No se ha podido completar la operación.",
            onDismiss = {}
        )
    }
}