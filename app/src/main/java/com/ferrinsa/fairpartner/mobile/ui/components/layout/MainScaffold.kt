package com.ferrinsa.fairpartner.mobile.ui.components.layout

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ferrinsa.fairpartner.mobile.ui.common.FabConfig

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