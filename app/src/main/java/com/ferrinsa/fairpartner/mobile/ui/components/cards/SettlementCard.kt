package com.ferrinsa.fairpartner.mobile.ui.components.cards

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.GroupUser
import com.ferrinsa.fairpartner.mobile.domain.model.Settlement
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun SettlementCard(
    settlement: Settlement,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f) // verde suave
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = UIConstants.CARD_TITLE_SETTLEMENT,
                style = MaterialTheme.typography.titleSmall
            )

            Text(
                text = "${settlement.fromUser.name} → ${settlement.toUser.name}",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "%.2f€".format(settlement.amount),
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = settlement.createdDate,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun SettlementCardPreview() {
    FairPartnerTheme {
        SettlementCard(
            settlement = Settlement(
                id = 1,
                expenseGroupId = 3,
                fromUser = GroupUser(
                    id = 1,
                    name = "Ivan"
                ),
                toUser = GroupUser(
                    id = 2,
                    name = "Eva"
                ),
                amount = 20.0,
                createdDate = "24-04-2026"
            )
        )
    }
}