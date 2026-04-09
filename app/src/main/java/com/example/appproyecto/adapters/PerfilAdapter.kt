package com.example.appproyecto

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.appproyecto.models.Perfil

class PerfilAdapter(
    private val lista: List<Perfil>,
    private val onItemClick: (Perfil) -> Unit
) : RecyclerView.Adapter<PerfilAdapter.ViewHolder>() {

    class ViewHolder(inflater: LayoutInflater, parent: ViewGroup) :
        RecyclerView.ViewHolder(inflater.inflate(android.R.layout.simple_list_item_2, parent, false)) {
        val nombre: TextView = itemView.findViewById(android.R.id.text1)
        val correo: TextView = itemView.findViewById(android.R.id.text2)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context), parent)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val perfil = lista[position]
        holder.nombre.text = "👤 ${perfil.nombre}"
        holder.correo.text = "📧 ${perfil.correo}"

        holder.itemView.setOnClickListener {
            onItemClick(perfil)
        }
    }

    override fun getItemCount(): Int = lista.size
}
