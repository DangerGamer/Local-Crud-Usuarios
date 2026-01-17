package com.dm.localcrudusuarios.presentation.ui.view

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.dm.localcrudusuarios.data.local.database.AppDataBase
import com.dm.localcrudusuarios.data.repository.CitaRepositoryImplementation
import com.dm.localcrudusuarios.databinding.ActivityHomeBinding
import com.dm.localcrudusuarios.domain.App
import com.dm.localcrudusuarios.presentation.ui.Factories.CitaViewModelFactory
import com.dm.localcrudusuarios.presentation.ui.viewmodel.CitasViewModel
import com.dm.localcrudusuarios.presentation.ui.viewmodel.adapters.CitasAdapter

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    private lateinit var viewModel: CitasViewModel
    private lateinit var adapter: CitasAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val app = application as App
        val citaDao = app.database.citaDao()
        val repository = CitaRepositoryImplementation(citaDao)
        val factory = CitaViewModelFactory(repository)

        viewModel = ViewModelProvider(this, factory)[CitasViewModel::class.java]
        initUi()
    }

    private fun initUi() {

        binding.swipeRefresh.setOnRefreshListener { viewModel.getCitas() }

        binding.btnAgendar.setOnClickListener { view ->
            val intent = Intent(this, AdministrarCitaActivity::class.java)
            intent.putExtra("crud","crear")
            startActivity(intent)
        }

        binding.rvCitas.layoutManager = LinearLayoutManager(this)
        adapter = CitasAdapter(this, emptyList()) { selectedCount -> }
        binding.rvCitas.adapter = adapter

        viewModel.citas.observe(this) { citas ->
            adapter.updateCitas(citas)
            binding.swipeRefresh.isRefreshing = false
        }

        viewModel.getCitas()
    }
}