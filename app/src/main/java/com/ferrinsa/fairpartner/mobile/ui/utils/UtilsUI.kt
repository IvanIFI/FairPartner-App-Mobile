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
                        append("%.2f€".format(balance))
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
                        append("%.2f€".format(-balance))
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


}