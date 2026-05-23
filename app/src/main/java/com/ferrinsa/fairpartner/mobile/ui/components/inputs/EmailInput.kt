package com.ferrinsa.fairpartner.mobile.ui.components.inputs

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun EmailInput(
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(UIConstants.EMAIL_INPUT_LABEL) },
        singleLine = true,
        shape = RoundedCornerShape(24.dp)
    )
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun EmailInputPreview() {
    FairPartnerTheme {
        EmailInput(
            value = "usuario@email.com",
            onValueChange = {}
        )
    }
}