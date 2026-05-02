package com.ferrinsa.fairpartner.mobile.domain.validation

import com.ferrinsa.fairpartner.mobile.core.constants.ValidationConstants
import com.ferrinsa.fairpartner.mobile.domain.model.User
import com.ferrinsa.fairpartner.mobile.ui.features.expense.newexpense.SplitType
import kotlin.math.abs

object ExpenseValidator {

    fun validateAndBuildShares(
        totalAmount: Double,
        users: List<User>,
        selectedUserId: Long,
        splitType: SplitType,
        manualAmounts: Map<Long, String>
    ): Result<List<Pair<Long, Double>>> {
        val sharesResult = if (splitType == SplitType.EQUAL) {
            buildEqualShares(totalAmount, users)
        } else {
            buildManualShares(totalAmount, manualAmounts)
        }

        val shares = sharesResult.getOrElse { return Result.failure(it) }
        if (!isPayerIncluded(shares, selectedUserId)) {
            return Result.failure(Exception(ValidationConstants.INVALID_PAYER))
        }

        return Result.success(shares)
    }

    private fun buildEqualShares(
        totalAmount: Double,
        users: List<User>
    ): Result<List<Pair<Long, Double>>> {
        val perUser = totalAmount / users.size

        val shares = users.map {
            it.id to perUser
        }
        return Result.success(shares)
    }

    private fun buildManualShares(
        totalAmount: Double,
        manualAmounts: Map<Long, String>
    ): Result<List<Pair<Long, Double>>> {
        val shares = mutableListOf<Pair<Long, Double>>()

        for ((userId, amountStr) in manualAmounts) {
            val parsed = amountStr.toDoubleOrNull()
                ?: return Result.failure(Exception(ValidationConstants.INVALID_AMOUNT))
            shares.add(userId to parsed)
        }

        if (!isValidSum(shares, totalAmount)) {
            return Result.failure(Exception(ValidationConstants.INVALID_SUM))
        }

        return Result.success(shares)
    }

    private fun isValidSum(shares: List<Pair<Long, Double>>, totalAmount: Double): Boolean {
        val sum = shares.sumOf { it.second }
        return abs(sum - totalAmount) <= 0.01
    }

    private fun isPayerIncluded(shares: List<Pair<Long, Double>>, selectedUserId: Long): Boolean {
        return shares.any { it.first == selectedUserId }
    }

}