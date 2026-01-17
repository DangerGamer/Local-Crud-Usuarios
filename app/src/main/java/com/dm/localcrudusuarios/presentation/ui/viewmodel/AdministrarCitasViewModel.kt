package com.dm.localcrudusuarios.presentation.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dm.localcrudusuarios.domain.model.CitaModel
import com.dm.localcrudusuarios.domain.usecase.CreateCitaUseCase
import com.dm.localcrudusuarios.domain.usecase.GetCitaByIdUseCase
import com.dm.localcrudusuarios.domain.usecase.UpdateCitaUseCase
import kotlinx.coroutines.launch

class AdministrarCitasViewModel(
    private val getCitaById: GetCitaByIdUseCase,
    private val createCitaUseCase: CreateCitaUseCase,
    private val updateCitaUseCase: UpdateCitaUseCase
) : ViewModel(){

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    private val _created = MutableLiveData<Boolean>()
    val created: LiveData<Boolean> = _created

    fun insertCita(citaModel: CitaModel){
        viewModelScope.launch {
            try {
                createCitaUseCase(citaModel)
                _created.value = true
            } catch (e: Exception){
                e.printStackTrace()
                _error.value = e.message
            }
        }
    }
}