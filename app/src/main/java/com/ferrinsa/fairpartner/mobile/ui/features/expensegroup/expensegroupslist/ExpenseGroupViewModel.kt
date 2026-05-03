package com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.expensegroupslist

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
class ExpenseGroupViewModel @Inject constructor(
    private val repository: ExpenseGroupRepository
) : ViewModel() {

    var uiState by mutableStateOf<UiState<List<ExpenseGroup>>>(UiState.Idle)

    fun loadGroups() {
        viewModelScope.launch {
            uiState = UiState.Loading
            try {
                val groups = repository.getMyGroups()
                uiState = UiState.Success(groups)
                Timber.d(LogConstants.DEBUG_GROUPS_LOADED, groups.size)
            } catch (e: Exception) {
                uiState = UiState.Error(StateConstants.GENERIC_ERROR)
                Timber.e(e, LogConstants.ERROR_LOADING_GROUPS)
            }
        }
    }
}