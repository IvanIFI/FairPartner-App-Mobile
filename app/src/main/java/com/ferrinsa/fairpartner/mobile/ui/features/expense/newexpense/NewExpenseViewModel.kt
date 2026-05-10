package com.ferrinsa.fairpartner.mobile.ui.features.expense.newexpense

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ferrinsa.fairpartner.mobile.core.constants.DefaultConstants
import com.ferrinsa.fairpartner.mobile.core.constants.ErrorConstants
import com.ferrinsa.fairpartner.mobile.core.constants.StateConstants
import com.ferrinsa.fairpartner.mobile.core.constants.ValidationConstants
import com.ferrinsa.fairpartner.mobile.domain.model.User
import com.ferrinsa.fairpartner.mobile.domain.repository.ExpenseGroupRepository
import com.ferrinsa.fairpartner.mobile.domain.repository.ExpenseRepository
import com.ferrinsa.fairpartner.mobile.domain.validation.ExpenseValidator
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import org.json.JSONObject
import retrofit2.HttpException
import javax.inject.Inject
import com.ferrinsa.fairpartner.mobile.core.constants.LogConstants
import timber.log.Timber

@HiltViewModel
class NewExpenseViewModel @Inject constructor(
    private val expenseRepository: ExpenseRepository,
    private val expenseGroupRepository: ExpenseGroupRepository
) : ViewModel() {

    // VARIABLES
    var uiState by mutableStateOf<UiState<Unit>>(UiState.Idle)
        private set

    var formError by mutableStateOf<String?>(null)
        private set

    var payerError by mutableStateOf<String?>(null)
        private set

    var title by mutableStateOf("")
        private set

    var description by mutableStateOf("")
        private set

    var amount by mutableStateOf("")
        private set

    var users by mutableStateOf<List<User>>(emptyList())
        private set

    var selectedUserId by mutableStateOf<Long?>(null)
        private set

    var splitType by mutableStateOf(SplitType.EQUAL)
        private set

    var manualAmounts by mutableStateOf<Map<Long, String>>(emptyMap())
        private set

    var showPayerSheet by mutableStateOf(false)
        private set


    // INPUT HANDLERS
    fun onTitleChange(value: String) {
        title = value
        formError = null
    }

    fun onDescriptionChange(value: String) {
        description = value
    }

    fun onExpenseAmountChange(value: String) {
        amount = value
        formError = null
    }


    // SHEET CONTROL
    fun openPayerSheet() {
        showPayerSheet = true
    }

    fun closePayerSheet() {
        showPayerSheet = false
    }


    // LOAD GROUP
    fun loadGroup(groupId: Long) {
        viewModelScope.launch {
            uiState = UiState.Loading

            try {
                val group = expenseGroupRepository.getGroupById(groupId)

                users = group.users.map {
                    User(
                        id = it.id,
                        name = it.name,
                        email = "",
                        roles = emptyList(),
                        token = ""
                    )
                }

                selectedUserId = null
                manualAmounts = emptyMap()

                uiState = UiState.Idle

            } catch (e: Exception) {
                uiState = UiState.Error(StateConstants.GROUP_ERROR)
                Timber.e(e, LogConstants.ERROR_LOADING_GROUP_FOR_EXPENSE)
            }
        }
    }


    // CREATE EXPENSE
    fun createExpense(groupId: Long) {
        formError = null
        val validationError = validateForm()

        if (validationError != null) {
            formError = validationError
            return
        }

        if (!validatePayerSelection()) return

        val totalAmount = amount.toDoubleOrNull()
            ?: run {
                formError = ValidationConstants.INVALID_AMOUNT
                return
            }

        val shares = buildSharesOrFail(totalAmount) ?: return

        createExpenseRequest(groupId, totalAmount, shares)

    }

    private fun validateForm(): String? {
        if (title.isBlank()) return ValidationConstants.EMPTY_TITLE
        if (amount.isBlank()) return ValidationConstants.EMPTY_AMOUNT
        return null
    }

    private fun validatePayerSelection(): Boolean {
        if (selectedUserId == null) {
            payerError = ValidationConstants.PAYER_REQUIRED
            showPayerSheet = true
            return false
        }
        return true
    }

    private fun createExpenseRequest(
        groupId: Long, totalAmount: Double,
        shares: List<Pair<Long, Double>>
    ) {
        viewModelScope.launch {
            uiState = UiState.Loading
            try {
                expenseRepository.createExpense(
                    expenseGroupId = groupId,
                    categoryId = DefaultConstants.DEFAULT_EXPENSE_CATEGORY_ID,
                    name = title,
                    description = description,
                    icon = DefaultConstants.DEFAULT_EXPENSE_ICON,
                    amount = totalAmount,
                    payerUserId = selectedUserId!!,
                    shares = shares
                )
                uiState = UiState.Success(Unit)
            } catch (e: Exception) {
                uiState = UiState.Error(
                    parseApiErrorMessage(e) ?: ErrorConstants.UNEXPECTED_ERROR
                )
                Timber.e(e, LogConstants.ERROR_CREATING_EXPENSE)
            }
        }
    }

    private fun buildSharesOrFail(totalAmount: Double): List<Pair<Long, Double>>? {
        val result = ExpenseValidator.validateAndBuildShares(
            totalAmount,
            users,
            selectedUserId!!,
            splitType,
            manualAmounts
        )
        return result.getOrElse {
            formError = it.message ?: ErrorConstants.SHARE_ERROR
            null
        }
    }


    // SHEET LOGIC
    fun onUserSelected(userId: Long) {
        selectedUserId = userId
        payerError = null
    }

    fun onSplitTypeSelected(type: SplitType) {
        splitType = type
    }

    fun onUserAmountChange(userId: Long, amount: String) {
        manualAmounts = manualAmounts.toMutableMap().apply {
            put(userId, amount)
        }
        payerError = null
    }

    fun confirmPayer(): Boolean {
        if (selectedUserId == null) {
            payerError = ValidationConstants.PAYER_REQUIRED
            return false
        }

        if (splitType == SplitType.MANUAL && manualAmounts.isEmpty()) {
            payerError = ValidationConstants.AMOUNTS_REQUIRED
            return false
        }

        payerError = null
        return true
    }


    // STATE HELPERS
      fun resetState() {
        uiState = UiState.Idle
    }

    fun clearForm() {
        title = ""
        description = ""
        amount = ""
        selectedUserId = null
        manualAmounts = emptyMap()
    }


    // API ERROR PARSER
    private fun parseApiErrorMessage(e: Exception): String? {
        return try {
            val errorBody = (e as? HttpException)
                ?.response()
                ?.errorBody()
                ?.string()

            if (errorBody != null) {
                val json = JSONObject(errorBody)
                json.optString("title")
            } else null

        } catch (ex: Exception) {
            Timber.e(ex, LogConstants.ERROR_PARSING_API_ERROR)
            null
        }
    }

}