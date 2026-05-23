package com.ferrinsa.fairpartner.mobile.ui.components.buttons

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(18.dp)
    ) {
        Text(text)
    }
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun PrimaryButtonPreview() {
    FairPartnerTheme {
        PrimaryButton(
            text = "Guardar",
            onClick = {}
        )
    }
}