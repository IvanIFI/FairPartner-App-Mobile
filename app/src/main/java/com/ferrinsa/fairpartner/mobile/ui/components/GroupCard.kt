package com.ferrinsa.fairpartner.mobile.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseGroup

@Composable
fun GroupCard(group: ExpenseGroup) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = { /* TODO navegar */ }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier.size(60.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    //TODO: Mapearlo con el icono del dto
                    imageVector = Icons.Default.Group,
                    contentDescription = UIConstants.GROUP_CARD,
                    modifier = Modifier.size(50.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = group.name,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(text = group.description ?: "")
            }
        }
    }
}