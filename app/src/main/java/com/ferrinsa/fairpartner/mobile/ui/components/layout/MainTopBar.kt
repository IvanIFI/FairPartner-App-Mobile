package com.ferrinsa.fairpartner.mobile.ui.components.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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

        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background
        ),

        title = {

            SearchBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 12.dp)
            )

        },

        actions = {

            IconButton(
                onClick = onProfileClick,
                modifier = Modifier.padding(end = 8.dp)
            ) {

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),

                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = UIConstants.TOPBAR_ACCOUNT,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(32.dp)
                    )

                }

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