package com.ferrinsa.fairpartner.mobile.ui.features.expense.expensedetail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseDetail
import com.ferrinsa.fairpartner.mobile.domain.repository.ExpenseRepository
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExpenseDetailScreenViewModel @Inject constructor(
    private val repository: ExpenseRepository
) : ViewModel() {

    var uiState by mutableStateOf<UiState<ExpenseDetail>>(UiState.Idle)
        private set

    fun loadExpense(expenseId: Long) {
        viewModelScope.launch {
            uiState = UiState.Loading
            try {
                val expense = repository.getExpenseById(expenseId)
                uiState = UiState.Success(expense)
            } catch (e: Exception) {
                uiState = UiState.Error("Error cargando gasto")
            }
        }
    }
}