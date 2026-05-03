package com.ferrinsa.fairpartner.mobile.ui.components.layout

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.ui.components.inputs.SearchBar
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopBar(
    onProfileClick: () -> Unit
) {
    TopAppBar(
        title = {
            SearchBar()
        },
        actions = {
            IconButton(onClick = onProfileClick) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = UIConstants.TOPBAR_ACCOUNT,
                    modifier = Modifier.size(50.dp)
                )
            }
        }
    )
}

@Preview(
    showBackground = true,
    apiLevel = 33
)
@Composable
fun MainTopBarPreview() {
    FairPartnerTheme {
        MainTopBar(
            onProfileClick = {}
        )
    }
}

