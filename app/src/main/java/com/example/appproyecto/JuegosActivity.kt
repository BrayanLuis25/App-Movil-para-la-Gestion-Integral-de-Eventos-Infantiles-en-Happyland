package com.example.appproyecto

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.appproyecto.adapters.JuegoAdapter
import com.example.appproyecto.models.Juego
import com.google.firebase.firestore.FirebaseFirestore

class JuegosActivity : AppCompatActivity() {
    private lateinit var  db: FirebaseFirestore

    private lateinit var recyclerView: RecyclerView
    private lateinit var juegoAdapter: JuegoAdapter

    private lateinit var  btnConfirmar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_juegos)

        recyclerView = findViewById(R.id.juegosRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        btnConfirmar=findViewById(R.id.btnConfirmar)
        db= FirebaseFirestore.getInstance()

        //Ir a alistado
        val btnIrListado = findViewById<Button>(R.id.btnIrListado)

        // Lista de juegos con precio de entrada
        val juegosList = listOf(
            Juego("Castillo Inflable", "Salta y diviértete en el castillo inflable.", 15.0),
            Juego("Piscina de Pelotas", "Sumérgete en una piscina llena de pelotas de colores.", 10.0),
            Juego("Mini Carrusel", "Disfruta de un paseo en carrusel.", 12.0),
            Juego("Área de Videojuegos", "Juega videojuegos con tus amigos.", 20.0),
            Juego("Tobogán Gigante", "Deslízate por el tobogán más divertido.", 18.0)
        )

        juegoAdapter = JuegoAdapter(this, juegosList)
        recyclerView.adapter = juegoAdapter

        btnConfirmar.setOnClickListener {
            val seleccionados = juegosList.filter { it.seleccionado }

            if (seleccionados.isEmpty()) {
                Toast.makeText(this, "Seleccione al menos un juego", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            AlertDialog.Builder(this)
                .setTitle("Confirmar Juegos")
                .setMessage("¿Deseas confirmar los juegos seleccionados?")
                .setPositiveButton("Sí") { _, _ ->
                    guardarJuegosSeleccionados(juegosList)
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
        btnIrListado.setOnClickListener {
            val intent= Intent(this, ListaJuegosActivity::class.java)
            startActivity(intent)
        }

    }
    private fun guardarJuegosSeleccionados(juegosList: List<Juego>) {
        val seleccionados = juegosList.filter { it.seleccionado }

        if (seleccionados.isEmpty()) {
            Toast.makeText(this, "Seleccione al menos un juego", Toast.LENGTH_SHORT).show()
            return
        }

        val data = hashMapOf(
            "juegos" to seleccionados.map {
                mapOf(
                    "nombre" to it.nombre,
                    "descripcion" to it.descripcion,
                    "precio" to it.precio
                )
            }
        )

        db.collection("juegos")
            .add(data)
            .addOnSuccessListener {
                Toast.makeText(this, "Juegos guardados en Firebase", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show()
            }
    }
}
