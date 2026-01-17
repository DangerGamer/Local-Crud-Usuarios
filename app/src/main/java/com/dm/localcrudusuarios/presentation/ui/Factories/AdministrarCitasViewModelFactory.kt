package com.dm.localcrudusuarios.presentation.ui.Factories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.dm.localcrudusuarios.domain.repository.CitaRepository
import com.dm.localcrudusuarios.domain.usecase.CreateCitaUseCase
import com.dm.localcrudusuarios.domain.usecase.GetCitaByIdUseCase
import com.dm.localcrudusuarios.domain.usecase.UpdateCitaUseCase
import com.dm.localcrudusuarios.presentation.ui.viewmodel.AdministrarCitasViewModel

class AdministrarCitasViewModelFactory (
    private val repository: CitaRepository
) : ViewModelProvider.Factory {

        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AdministrarCitasViewModel(
                GetCitaByIdUseCase(repository),
                CreateCitaUseCase(repository),
                UpdateCitaUseCase(repository)
            ) as T
        }
    }