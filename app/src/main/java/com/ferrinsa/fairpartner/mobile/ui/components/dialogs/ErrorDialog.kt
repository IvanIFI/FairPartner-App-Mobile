package com.ferrinsa.fairpartner.mobile.ui.components.dialogs

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants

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