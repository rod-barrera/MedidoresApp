package com.example.medidoresapp.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.medidoresapp.data.local.AppDatabase
import com.example.medidoresapp.data.local.MedicionRepository
import com.example.medidoresapp.domain.model.Medicion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MedidoresUiState(
    val mediciones: List<Medicion> = emptyList()
)

class MedidoresViewModel(
    private val repository: MedicionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MedidoresUiState())
    val uiState: StateFlow<MedidoresUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.mediciones.collect { lista ->
                _uiState.value = _uiState.value.copy(mediciones = lista)
            }
        }
    }

    fun agregarMedicion(
        medidorId: String,
        tipo: String,
        valor: Double,
        fecha: String
    ) {
        viewModelScope.launch {
            repository.insertarMedicion(
                Medicion(
                    medidorId = medidorId,
                    tipo = tipo,
                    valor = valor,
                    fecha = fecha
                )
            )
        }
    }
}

class MedidoresViewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MedidoresViewModel::class.java)) {
            val database = AppDatabase.getInstance(context)
            val repository = MedicionRepository(database.medicionDao())
            @Suppress("UNCHECKED_CAST")
            return MedidoresViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}