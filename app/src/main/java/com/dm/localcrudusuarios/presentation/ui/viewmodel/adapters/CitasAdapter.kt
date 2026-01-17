package com.dm.localcrudusuarios.presentation.ui.viewmodel.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.dm.localcrudusuarios.R
import com.dm.localcrudusuarios.domain.model.CitaModel

class CitasAdapter(
    private val context: Context,
    private var citas: List<CitaModel>,
    private val onSelectionChanged: (Int) -> Unit
) : RecyclerView.Adapter<CitasAdapter.CitasViewHolder>() {

    fun updateCitas(newCitas: List<CitaModel>){
        citas = newCitas
        notifyDataSetChanged()
    }

    inner class CitasViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitulo: TextView = view.findViewById(R.id.tvTitulo)
        val tvLugar: TextView = view.findViewById(R.id.tvLugar)
        val tvFecha: TextView = view.findViewById(R.id.tvFecha)
        val tvDescripcion: TextView = view.findViewById(R.id.tvDescripcion)
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvDocumento: TextView = view.findViewById(R.id.tvDocumento)
        val tvTelefono: TextView = view.findViewById(R.id.tvTelefono)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CitasViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.ly_item_cita, parent, false)
        return CitasViewHolder(view)
    }

    override fun getItemCount(): Int = citas.size

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: CitasViewHolder, position: Int) {
        val citaModel = citas.get(position)
        holder.tvTitulo.text = citaModel.ci_titulo
        holder.tvLugar.text = "Sede: ${citaModel.ci_lugar}"
        holder.tvFecha.text = "Fecha: ${citaModel.ci_fecha}"
        holder.tvDescripcion.text = "Turno: ${citaModel.ci_descrip}"
        holder.tvName.text = "Nombre: ${citaModel.ci_usuario}"
        holder.tvDocumento.text = "Cédula: ${citaModel.ci_usuario}"
        holder.tvTelefono.text = "Teléfono: ${citaModel.ci_usuario}"
    }

}