package com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.expensegroupdetail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ferrinsa.fairpartner.mobile.core.constants.LogConstants
import com.ferrinsa.fairpartner.mobile.core.constants.StateConstants
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseGroup
import com.ferrinsa.fairpartner.mobile.domain.repository.ExpenseGroupRepository
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class ExpenseGroupDetailScreenViewModel @Inject constructor(
    private val repository: ExpenseGroupRepository
) : ViewModel() {

    var uiState by mutableStateOf<UiState<ExpenseGroup>>(UiState.Idle)
        private set

    var showDeleteDialog by mutableStateOf(false)
        private set

    var isDeleted by mutableStateOf(false)
        private set

    fun loadGroup(groupId: Long) {
        viewModelScope.launch {
            uiState = UiState.Loading
            try {
                val group = repository.getGroupById(groupId)
                uiState = UiState.Success(group)
            } catch (e: Exception) {
                uiState = UiState.Error(StateConstants.GROUP_DETAIL_LOAD_ERROR)
                Timber.e(e, LogConstants.ERROR_LOADING_GROUP_DETAIL)
            }
        }
    }

    fun deleteGroup(groupId: Long) {
        viewModelScope.launch {
            try {
                repository.deleteExpenseGroup(groupId)
                isDeleted = true
            } catch (e: Exception) {
                // TODO: Debuggear para comprobar el error al elminar aunque si elimina
                //uiState = UiState.Error("Error eliminando grupo")
                Timber.e(e, LogConstants.ERROR_DELETING_GROUP)
            }
        }
    }

    fun onDeleteClick() {
        showDeleteDialog = true
    }

    fun onDeleteDismiss() {
        showDeleteDialog = false
    }

}