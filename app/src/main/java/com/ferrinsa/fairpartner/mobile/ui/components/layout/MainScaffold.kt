package com.ferrinsa.fairpartner.mobile.ui.components.layout

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ferrinsa.fairpartner.mobile.ui.common.FabConfig
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun MainScaffold(
    onProfileClick: () -> Unit = {},
    fabConfig: FabConfig? = null,
    content: @Composable () -> Unit
) {
    Scaffold(
        topBar = {
            MainTopBar(
                onProfileClick = onProfileClick
            )
        },
        floatingActionButton = {
            fabConfig?.let {
                FairPartnerFab(
                    text = it.text,
                    onClick = it.onClick
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            content()
        }
    }
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun MainScaffoldPreview() {
    FairPartnerTheme {
        MainScaffold(
            onProfileClick = {},
            fabConfig = FabConfig(
                text = "Crear",
                onClick = {}
            )
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Contenido de prueba")
            }
        }
    }
}