package com.ferrinsa.fairpartner.mobile.ui.features.expensegroup.newexpensegroup

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ferrinsa.fairpartner.mobile.domain.repository.ExpenseGroupRepository
import com.ferrinsa.fairpartner.mobile.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewExpenseGroupScreenViewModel @Inject constructor(
    private val repository: ExpenseGroupRepository
) : ViewModel() {

    var name by mutableStateOf("")
        private set

    var description by mutableStateOf("")
        private set

    var uiState by mutableStateOf<UiState<Unit>>(UiState.Idle)
        private set

    var formError by mutableStateOf<String?>(null)
        private set

    fun onNameChange(value: String) {
        name = value
        formError = null
    }

    fun onDescriptionChange(value: String) {
        description = value
    }

    fun createGroup() {
        if (name.isBlank()) {
            formError = "El nombre es obligatorio"
            return
        }

        viewModelScope.launch {
            uiState = UiState.Loading
            try {
                repository.createGroup(
                    name = name,
                    description = description,
                    icon = "icon"
                )
                uiState = UiState.Success(Unit)
            } catch (e: Exception) {
                uiState = UiState.Error("Error al crear grupo")
            }
        }
    }

    fun resetState() {
        uiState = UiState.Idle
    }
}