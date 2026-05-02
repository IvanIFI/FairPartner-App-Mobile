package com.ferrinsa.fairpartner.mobile.ui.features.groupmovementslist

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ferrinsa.fairpartner.mobile.core.constants.StateConstants
import com.ferrinsa.fairpartner.mobile.data.local.session.TokenManager
import com.ferrinsa.fairpartner.mobile.domain.model.ExpensesAndBalance
import com.ferrinsa.fairpartner.mobile.domain.repository.ExpenseRepository
import com.ferrinsa.fairpartner.mobile.domain.repository.SettlementRepository
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class ExpenseViewModel @Inject constructor(
    private val repository: ExpenseRepository,
    private val settlementRepository: SettlementRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    var uiState by mutableStateOf<UiState<ExpensesAndBalance>>(UiState.Idle)
    var currentUserId by mutableStateOf<Long?>(null)

    fun loadExpenses(groupId: Long) {
        viewModelScope.launch {
            uiState = UiState.Loading

            try {
                val session = tokenManager.getUserSession()
                currentUserId = session?.userId

                val expensesResult = repository.getExpensesByGroup(groupId)
                val settlements = settlementRepository.getSettlementsByGroup(groupId)

                val result = expensesResult.copy(settlements = settlements)

                uiState = UiState.Success(result)

                Timber.d("EXPENSES: ${result.expenses.size}, SETTLEMENTS: ${result.settlements.size}")

            } catch (e: Exception) {
                uiState = UiState.Error(StateConstants.GENERIC_ERROR)
                Timber.e(e, "Error loading expenses and settlements")
            }
        }
    }

}