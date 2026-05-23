package com.ferrinsa.fairpartner.mobile.ui.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import com.ferrinsa.fairpartner.mobile.core.constants.DefaultConstants
import com.ferrinsa.fairpartner.mobile.core.constants.UIConstants
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

object UtilsUI {

    @Composable
    fun buildBalanceAnnotatedText(balance: Double): AnnotatedString {
        return buildAnnotatedString {

            when {
                balance > 0 -> {
                    append("${UIConstants.USER_BALANCE_POSITIVE} ")

                    withStyle(
                        SpanStyle(
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    ) {
                        append(formatEuro(balance))
                    }
                }

                balance < 0 -> {
                    append("${UIConstants.USER_BALANCE_NEGATIVE} ")

                    withStyle(
                        SpanStyle(
                            color = MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Bold
                        )
                    ) {
                        append(formatEuro(-balance))
                    }
                }

                else -> {
                    append(UIConstants.USER_BALANCE_EMPTY)
                }
            }
        }

    }

    fun getGroupIcon(icon: String?): ImageVector {
        return when (icon) {
            DefaultConstants.DEFAULT_GROUP_ICON -> Icons.Default.Group
            else -> Icons.Default.Group
        }
    }

    fun getExpenseIcon(icon: String?): ImageVector {
        return when (icon) {
            DefaultConstants.DEFAULT_EXPENSE_ICON -> Icons.AutoMirrored.Filled.ReceiptLong
            else -> Icons.AutoMirrored.Filled.ReceiptLong
        }
    }

    fun formatDate(date: String): String {
        val instant = Instant.parse(date)

        val zonedDateTime = instant
            .atZone(ZoneId.systemDefault())

        val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy - HH:mm")
        return zonedDateTime.format(formatter)
    }

    fun formatEuro(amount: Double): String {
        return "%.2f€".format(amount)
    }

}