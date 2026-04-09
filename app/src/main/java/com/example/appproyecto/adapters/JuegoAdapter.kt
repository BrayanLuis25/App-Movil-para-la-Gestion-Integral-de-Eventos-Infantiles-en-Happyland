package com.example.appproyecto.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.appproyecto.models.Juego
import com.example.appproyecto.R

class JuegoAdapter(
    private val context: Context,
    private val juegos: List<Juego>
) : RecyclerView.Adapter<JuegoAdapter.JuegoViewHolder>() {
/*RecyclerView.Adapter, que es el adaptador que conecta tus datos (Producto) con la vista (RecyclerView).
Porque el Adapter necesita tener los datos que va a mostrar.*/
//  //2.recycleview:Para mostrar la lista de productos, PIDE UNA TARJETA.
    inner class JuegoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nombreTextView: TextView = view.findViewById(R.id.juegoNombreTextView)
        val descripcionTextView: TextView = view.findViewById(R.id.juegoDescripcionTextView)
        val precioTextView: TextView = view.findViewById(R.id.juegoPrecioTextView)

        val checkBox: CheckBox = view.findViewById(R.id.juegoCheckBox)
    }
    /*3.EL ADAPTADOR CREA LA TARJETA:ONCREATEVIEWHOLDER
Vista delcontenedor :
Crea la vista para un ítem. ;Infla el XML (item_producto.xml) que tiene el diseño de una tarjeta.
 ;Devuelve un ViewHolder con esa vista.*/
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JuegoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_juego, parent, false)
        return JuegoViewHolder(view)
    }
//4*Llena la tarjeta con datos (onBindViewHolder)
    override fun onBindViewHolder(holder: JuegoViewHolder, position: Int) {
        val juego = juegos[position]
        holder.nombreTextView.text = juego.nombre
        holder.descripcionTextView.text = juego.descripcion
        holder.precioTextView.text = "Precio: S/ %.2f".format(juego.precio)
/*
        // Al hacer click en todo el CardView, simulamos la compra
        holder.itemView.setOnClickListener {
            Toast.makeText(
                context,
                "Entrada comprada para ${juego.nombre} por S/ %.2f".format(juego.precio),
                Toast.LENGTH_SHORT
            ).show()*/

        holder.checkBox.setOnCheckedChangeListener(null) // prevenir reciclaje raro
            // Reflejar el estado actual
            holder.checkBox.isChecked = juego.seleccionado

            // Actualizar selección cuando el usuario cambia el CheckBox
            holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
                juego.seleccionado = isChecked
        }
    }

    override fun getItemCount(): Int = juegos.size
}
