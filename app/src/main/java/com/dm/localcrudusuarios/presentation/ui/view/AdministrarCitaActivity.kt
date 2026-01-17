package com.dm.localcrudusuarios.presentation.ui.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.dm.localcrudusuarios.R
import com.dm.localcrudusuarios.data.local.database.AppDataBase
import com.dm.localcrudusuarios.data.repository.CitaRepositoryImplementation
import com.dm.localcrudusuarios.databinding.ActivityAdministrarCitaBinding
import com.dm.localcrudusuarios.domain.App
import com.dm.localcrudusuarios.domain.model.CitaModel
import com.dm.localcrudusuarios.presentation.ui.Factories.AdministrarCitasViewModelFactory
import com.dm.localcrudusuarios.presentation.ui.Factories.CitaViewModelFactory
import com.dm.localcrudusuarios.presentation.ui.viewmodel.AdministrarCitasViewModel

class AdministrarCitaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAdministrarCitaBinding
    private lateinit var viewModel: AdministrarCitasViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdministrarCitaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val app = application as App
        val citaDao = app.database.citaDao()
        val repository = CitaRepositoryImplementation(citaDao)
        val factory = AdministrarCitasViewModelFactory(repository)

        viewModel = ViewModelProvider(this, factory)[AdministrarCitasViewModel::class.java]
        initUi()
    }

    private fun initUi() {
        binding.btnGuardarEditar.setOnClickListener { view ->
            validaCampos()

            viewModel.insertCita(CitaModel(
                0,
                binding.etTitulo.text.toString(),
                binding.etDescripcion.text.toString(),
                binding.etFecha.text.toString(),
                binding.etLugar.text.toString(),
                0
            ))

            finish()
        }
    }

    private fun validaCampos() {

    }
}