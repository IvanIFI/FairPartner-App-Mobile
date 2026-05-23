package com.ferrinsa.fairpartner.mobile.ui.components.dialogs

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun ConfirmDeleteDialog(
    title: String,
    message: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(UIConstants.DIALOG_CONFIRM_BUTTON)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(UIConstants.DIALOG_CANCEL_BUTTON)
            }
        }
    )
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun ConfirmDeleteDialogPreview() {
    FairPartnerTheme {
        ConfirmDeleteDialog(
            title = "Eliminar gasto",
            message = "¿Seguro que quieres eliminar este gasto?",
            onConfirm = {},
            onDismiss = {}
        )
    }
}