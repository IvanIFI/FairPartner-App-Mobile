package com.ferrinsa.fairpartner.mobile.ui.components.layout

import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun FairPartnerFab(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ExtendedFloatingActionButton(
        onClick = onClick,
        text = { Text(text) },
        icon = {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = text
            )
        },
        modifier = modifier
    )
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun FairPartnerFabPreview() {
    FairPartnerTheme {
        FairPartnerFab(
            text = "Nuevo elemento",
            onClick = {}
        )
    }
}