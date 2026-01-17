package com.dm.localcrudusuarios.presentation.ui.Factories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.dm.localcrudusuarios.domain.repository.CitaRepository
import com.dm.localcrudusuarios.domain.usecase.DeleteCitaUseCase
import com.dm.localcrudusuarios.domain.usecase.GetCitasUseCase
import com.dm.localcrudusuarios.presentation.ui.viewmodel.CitasViewModel

class CitaViewModelFactory(
    private val repository: CitaRepository,
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return CitasViewModel(
            GetCitasUseCase(repository),
            DeleteCitaUseCase(repository)
        ) as T
    }
}
