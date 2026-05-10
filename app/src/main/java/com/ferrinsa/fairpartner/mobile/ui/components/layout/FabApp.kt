package com.ferrinsa.fairpartner.mobile.ui.components.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerPrimary
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerSecondary
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTertiary
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun FairPartnerFab(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FloatingActionButton(
        onClick = onClick,
        modifier = modifier,
        containerColor = androidx.compose.ui.graphics.Color.Transparent,
        elevation = FloatingActionButtonDefaults.elevation(
            defaultElevation = 6.dp
        )
    ) {
        Surface(
            modifier = Modifier
                .clip(RoundedCornerShape(22.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF1F6A38),
                            Color(0xFF2E7D32)
                        )
                    )
                ),
            color = androidx.compose.ui.graphics.Color.Transparent
        ) {
            Row(
                modifier = Modifier.padding(
                    horizontal = 20.dp,
                    vertical = 14.dp
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = text,
                    tint = MaterialTheme.colorScheme.onPrimary
                )
                Text(
                    text = text,
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun FairPartnerFabPreview() {
    FairPartnerTheme {
        FairPartnerFab(
            text = "Nuevo grupo",
            onClick = {}
        )
    }
}