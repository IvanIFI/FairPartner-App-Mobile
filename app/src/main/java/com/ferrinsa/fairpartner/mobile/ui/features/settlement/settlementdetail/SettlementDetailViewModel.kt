package com.ferrinsa.fairpartner.mobile.ui.features.settlement.settlementdetail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ferrinsa.fairpartner.mobile.core.constants.LogConstants
import com.ferrinsa.fairpartner.mobile.core.constants.StateConstants
import com.ferrinsa.fairpartner.mobile.domain.model.Settlement
import com.ferrinsa.fairpartner.mobile.domain.repository.SettlementRepository
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class SettlementDetailViewModel @Inject constructor(
    private val repository: SettlementRepository
) : ViewModel() {

    var uiState by mutableStateOf<UiState<Settlement>>(UiState.Idle)
        private set

    var showDeleteDialog by mutableStateOf(false)
        private set

    var isDeleted by mutableStateOf(false)
        private set

    fun loadSettlement(settlementId: Long) {
        viewModelScope.launch {
            uiState = UiState.Loading
            try {
                val settlement = repository.getSettlementById(settlementId)
                uiState = UiState.Success(settlement)
            } catch (e: Exception) {
                uiState = UiState.Error(StateConstants.SETTLEMENT_DETAIL_LOAD_ERROR)
                Timber.e(e, LogConstants.ERROR_LOADING_SETTLEMENT_DETAIL)
            }
        }
    }

    fun deleteSettlement(settlementId: Long) {
        viewModelScope.launch {
            try {
                repository.deleteSettlement(settlementId)
                isDeleted = true
            } catch (e: Exception) {
                // TODO: Debuggear para comprobar el error al elminar aunque si elimina
                //uiState = UiState.Error("Error eliminando liquidación")
                Timber.e(e, LogConstants.ERROR_DELETING_SETTLEMENT)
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