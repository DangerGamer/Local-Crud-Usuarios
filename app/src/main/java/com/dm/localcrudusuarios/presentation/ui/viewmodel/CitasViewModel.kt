package com.dm.localcrudusuarios.presentation.ui.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dm.localcrudusuarios.domain.model.CitaModel
import com.dm.localcrudusuarios.domain.usecase.DeleteCitaUseCase
import com.dm.localcrudusuarios.domain.usecase.GetCitasUseCase
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class CitasViewModel(
    private val getCitasUseCase: GetCitasUseCase,
    private val deleteCitaUseCase: DeleteCitaUseCase
) : ViewModel() {

    private val _citas = MutableLiveData<List<CitaModel>>()
    val citas: LiveData<List<CitaModel>> = _citas

    private val _error = MutableLiveData<Boolean>()
    val error: LiveData<Boolean> = _error

    fun getCitas() {
        viewModelScope.launch {
            try {
                getCitasUseCase()
                    .collectLatest { list ->
                        _citas.postValue(list)
                    }
                Log.i("xitas", citas.toString())
            } catch (e: Exception){
                _error.value = true
                e.printStackTrace()
            }
        }
    }
}