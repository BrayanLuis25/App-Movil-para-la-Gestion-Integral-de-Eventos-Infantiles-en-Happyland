package com.example.appproyecto

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.widget.Button
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.firestore.FirebaseFirestore

class ListaReservasActivity : AppCompatActivity() {

    // Declarar instancia de Firestore
    private lateinit var db: FirebaseFirestore
   // private lateinit var tvList: TextView

    private lateinit var tabla: TableLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista_reservas)

        // Inicializar Firestore
        db = FirebaseFirestore.getInstance()

        // Obtener referencia al TextView
        //tvList = findViewById(R.id.tvLista)

        //Agregar filas a TABLELAYOUT
        tabla =findViewById(R.id.tablaReservas)
        cargarReservas()

    }

    private fun cargarReservas(){
        // Leer datos de la colección "reservas"

        db.collection("reservas")
            .get()
            .addOnSuccessListener { result ->

                for (document in result) {

                    //Elimnar doc
                    val docId =document.id

                    val tipo = document.getString("tipo") ?: "Sin tipo"
                    val fecha = document.getString("fecha") ?: "Sin fecha"
                    //TABLA

                    // Inflar la fila desde el XML fila_reserva
                    val fila: TableRow = LayoutInflater.from(this)
                        .inflate(R.layout.tbfila_reservas, null) as TableRow

                    val tvTipo = fila.findViewById<TextView>(R.id.tvTipoReserva)
                    val tvFecha = fila.findViewById<TextView>(R.id.tvFechaReserva)

                    //Para Eliminar
                    val btnEliminarReserva=fila.findViewById<Button>(R.id.btnEliminarReserva)
                    tvTipo.text = tipo
                    tvFecha.text = fecha

                    btnEliminarReserva.setOnClickListener {
                        db.collection("reservas").document(docId)
                            .delete()
                            .addOnSuccessListener {
                                tabla.removeView(fila)
                                Toast.makeText(this,"Pedido eliminado", Toast.LENGTH_SHORT).show()

                            }
                            .addOnFailureListener {

                                Toast.makeText(this, "Error al eliminar", Toast.LENGTH_SHORT).show()
                            }


                    }


                    tabla.addView(fila)
                    Log.d("FIREBASE","CARGANDO tipo=$tipo fecha=$fecha" )
                }


                }

            .addOnFailureListener { exception ->
                val fila = TableRow(this)
                val error = TextView(this).apply {
                    text = "Error al cargar: ${exception.message}"
                    setPadding(8, 8, 8, 8)
                }
                fila.addView(error)
                tabla.addView(fila)

            }

            }




}