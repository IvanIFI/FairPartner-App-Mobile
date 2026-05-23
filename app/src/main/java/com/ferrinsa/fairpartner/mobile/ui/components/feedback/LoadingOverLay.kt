package com.ferrinsa.fairpartner.mobile.ui.components.feedback

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun LoadingOverlay() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun LoadingOverlayPreview() {
    FairPartnerTheme {
        LoadingOverlay()
    }
}