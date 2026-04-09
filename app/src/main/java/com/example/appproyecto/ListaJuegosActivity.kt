package com.example.appproyecto

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.appproyecto.adapters.JuegoAdapter
import com.example.appproyecto.models.Juego
import com.google.firebase.firestore.FirebaseFirestore

class ListaJuegosActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: JuegoAdapter
    private lateinit var db: FirebaseFirestore

    private val juegosList = mutableListOf<Juego>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista_juegos)

        recyclerView = findViewById(R.id.recyclerViewJuegosGuardados)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = JuegoAdapter(this, juegosList)
        recyclerView.adapter = adapter
        db = FirebaseFirestore.getInstance()

        cargarJuegosDesdeFirebase()
    }

    private fun cargarJuegosDesdeFirebase() {
        db.collection("juegos")
            .get()
            .addOnSuccessListener { result ->
                juegosList.clear() // limpiamos antes de volver a llenar

                //Esto obtiene el campo llamado "juegos" del documento actual. Ese campo se espera que contenga una lista de mapas, es decir, algo como:
               // Se obtiene el campo "juegos" del documento, el cual se espera que sea una lista de mapas (List<Map<String, Any>>), o se salta si no lo es (continue).
                for (document in result) { //Cada Map<String, Any> representa un objeto Juego con claves como "nombre", "descripcion" y "precio".
                    val juegos = document.get("juegos") as? List<Map<String, Any>> ?: continue

                    //Extrae los campos "nombre", "descripcion" y "precio" de cada juego. Si algún valor no existe o no es del tipo correcto, se asigna un valor por defecto.
                  //Cada Map<String, Any> representa un objeto Juego con claves como "nombre", "descripcion" y "precio".
                    for (juego in juegos) {
                        val nombre = juego["nombre"] as? String ?: ""
                        val descripcion = juego["descripcion"] as? String ?: ""
                        val precio = (juego["precio"] as? Number)?.toDouble() ?: 0.0

                        juegosList.add(Juego(nombre, descripcion, precio))
                    }
                }//notifica que la lsita ha cambiado
                adapter.notifyDataSetChanged()



            }
            .addOnFailureListener {
                Toast.makeText(this, "Error al cargar juegos", Toast.LENGTH_SHORT).show()
            }
    }


}
