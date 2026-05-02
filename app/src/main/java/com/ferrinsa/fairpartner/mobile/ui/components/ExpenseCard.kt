package com.ferrinsa.fairpartner.mobile.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import com.ferrinsa.fairpartner.mobile.domain.model.Expense
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme

@Composable
fun ExpenseCard(
    expense: Expense,
    onClick: (() -> Unit)? = null,  //TODO: Navegar al detalle del gasto
    modifier: Modifier = Modifier
) {
    Card(
        onClick = { onClick?.invoke() }, //TODO: Navegar al detalle del gasto
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp)
        ) {

            Box(
                modifier = Modifier.size(50.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon( //TODO: Mapearlo con el icono del dto
                    imageVector = Icons.Default.Receipt,
                    contentDescription = "Gasto",
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = expense.name,
                    style = MaterialTheme.typography.titleSmall
                )

                Text(
                    text = expense.description ?: "",
                    style = MaterialTheme.typography.bodySmall
                )

                Text(
                    text = expense.createdDate,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Column(
                horizontalAlignment = Alignment.End
            ) {

                Text(
                    text = UIConstants.CURRENCY_TEXT,
                    style = MaterialTheme.typography.bodySmall
                )

                Text(
                    text = "${expense.amount}€",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Preview(showBackground = true, apiLevel = 33)
@Composable
fun ExpenseCardPreview() {
    FairPartnerTheme {
        ExpenseCard(
            expense = Expense(
                id = 1,
                name = "Supermercado",
                description = "Compra semanal",
                icon = null,
                createdDate = "2026-04-24",
                amount = 45.75
            )
        )
    }
}