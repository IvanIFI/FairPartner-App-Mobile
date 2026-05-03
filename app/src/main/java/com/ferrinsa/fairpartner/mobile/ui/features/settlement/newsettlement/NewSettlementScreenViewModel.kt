package com.ferrinsa.fairpartner.mobile.ui.features.settlement.newsettlement

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ferrinsa.fairpartner.mobile.core.constants.LogConstants
import com.ferrinsa.fairpartner.mobile.core.constants.StateConstants
import com.ferrinsa.fairpartner.mobile.core.constants.ValidationConstants
import com.ferrinsa.fairpartner.mobile.data.local.session.TokenManager
import com.ferrinsa.fairpartner.mobile.domain.model.User
import com.ferrinsa.fairpartner.mobile.domain.repository.ExpenseGroupRepository
import com.ferrinsa.fairpartner.mobile.domain.repository.SettlementRepository
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class NewSettlementScreenViewModel @Inject constructor(
    private val settlementRepository: SettlementRepository,
    private val expenseGroupRepository: ExpenseGroupRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    var uiState by mutableStateOf<UiState<Unit>>(UiState.Idle)
        private set

    var amount by mutableStateOf("")
        private set

    var users by mutableStateOf<List<User>>(emptyList())
        private set

    var selectedUserId by mutableStateOf<Long?>(null)
        private set

    var formError by mutableStateOf<String?>(null)
        private set

    fun onAmountChange(value: String) {
        amount = value
        formError = null
    }

    fun onUserSelected(userId: Long) {
        selectedUserId = userId
        formError = null
    }

    fun loadGroup(groupId: Long) {
        viewModelScope.launch {
            uiState = UiState.Loading

            try {
                val currentUserId = tokenManager.getUserSession()?.userId
                val group = expenseGroupRepository.getGroupById(groupId)

                users = group.users
                    .filter { it.id != currentUserId }
                    .map {
                        User(
                            id = it.id,
                            name = it.name,
                            email = "",
                            roles = emptyList(),
                            token = ""
                        )
                    }

                if (users.size == 1) {
                    selectedUserId = users.first().id
                }

                uiState = UiState.Idle

            } catch (e: Exception) {
                uiState = UiState.Error(StateConstants.GROUP_ERROR)
                Timber.e(e, LogConstants.ERROR_LOADING_SETTLEMENT_GROUP)
            }
        }
    }

    fun createSettlement(groupId: Long) {
        val amountValue = amount.toDoubleOrNull()

        when {
            selectedUserId == null -> {
                formError = ValidationConstants.SETTLEMENT_USER_REQUIRED
                return
            }

            amount.isBlank() -> {
                formError = ValidationConstants.SETTLEMENT_AMOUNT_REQUIRED
                return
            }

            amountValue == null || amountValue <= 0 -> {
                formError = ValidationConstants.SETTLEMENT_INVALID_AMOUNT
                return
            }
        }

        viewModelScope.launch {
            uiState = UiState.Loading

            try {
                if (amountValue != null) {
                    settlementRepository.createSettlement(
                        expenseGroupId = groupId,
                        toUserId = selectedUserId!!,
                        amount = amountValue
                    )
                }

                uiState = UiState.Success(Unit)

            } catch (e: Exception) {
                uiState = UiState.Error(StateConstants.SETTLEMENT_CREATE_ERROR)
                Timber.e(e, LogConstants.ERROR_CREATING_SETTLEMENT)
            }
        }
    }

    fun resetState() {
        uiState = UiState.Idle
    }

    fun clearForm() {
        amount = ""
        selectedUserId = null
        formError = null
    }
}