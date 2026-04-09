package com.example.appproyecto

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.appproyecto.adapters.PedidoAdapter
import com.example.appproyecto.models.Pedido
import com.google.firebase.firestore.FirebaseFirestore

class PedidosActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore


    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PedidoAdapter
    private val listaPedidos = mutableListOf<Pedido>()


    //Fecha
    private var fechaSeleccionada: String = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pedidos)

        val listapedidoButton= findViewById<Button>(R.id.listapedidoButton)
        val btnEliminar = findViewById<Button>(R.id.btnEliminarPedidos)

        btnEliminar.setOnClickListener {
            listaPedidos.clear()
            adapter.notifyDataSetChanged()
            Toast.makeText(this, "Pedidos eliminados de la lista", Toast.LENGTH_SHORT).show()
        }
        //Cantidad de platos
        val spinner1 = findViewById<Spinner>(R.id.spinnerCantidad1)
        val spinner2 = findViewById<Spinner>(R.id.spinnerCantidad2)
        val spinner3 = findViewById<Spinner>(R.id.spinnerCantidad3)
        val spinner4 = findViewById<Spinner>(R.id.spinnerCantidad4)

        // Platos
        val plato1 = findViewById<CheckBox>(R.id.plato1)
        val plato2 = findViewById<CheckBox>(R.id.plato2)
        val plato3 = findViewById<CheckBox>(R.id.plato3)
        val plato4 = findViewById<CheckBox>(R.id.plato4)
        val btnConfirmar = findViewById<Button>(R.id.confirmarPedidoButton)

        /*
        recyclerView = findViewById(R.id.recyclerPedidos)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = PedidoAdapter(listaPedidos)
        recyclerView.adapter = adapter
        */

        db = FirebaseFirestore.getInstance()
        // Botón para mostrar DatePicker --FECHA


        btnConfirmar.setOnClickListener {

            val selecpedido = mutableMapOf<String,Int>()
            if (plato1.isChecked) selecpedido["Pizza Infantil"]=spinner1.selectedItem.toString().toInt()
            if (plato2.isChecked) selecpedido["Mini Hamburguesa"] = spinner2.selectedItem.toString().toInt()
            if (plato3.isChecked)  selecpedido["Nuggets de Pollo"] = spinner3.selectedItem.toString().toInt()
            if (plato4.isChecked) selecpedido["Jugo Natural"] = spinner4.selectedItem.toString().toInt()
            // Eliminar platos con cantidad 0
                selecpedido.entries.removeIf { it.value==0 }

            if (selecpedido.isEmpty() ) {
                Toast.makeText(this, "Seleccione sus platos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val mensaje = selecpedido.entries.joinToString(separator = "\n") { "${it.key}: ${it.value}"
            }
            AlertDialog.Builder(this)
                .setTitle("Confirmar pedidos")
                .setMessage("¿Desea pedir lo siguiente?\n$mensaje\n¿Para el salón A o B?")
                .setPositiveButton("Sí") { _, _ ->
                    guardarPedido(selecpedido)
                }
                .setNegativeButton("Cancelar", null).show()

        }
        //carga pedidos existentes


       listapedidoButton.setOnClickListener {
            val intent= Intent(this, ListaPedidosActivity::class.java)
            startActivity(intent)
        }
    }
    private fun guardarPedido(platos:Map<String,Int>) {
        val pedido = hashMapOf(
            "platos" to platos
        )
        db.collection("pedidos")
            .add(pedido)
            .addOnSuccessListener {
                Toast.makeText(this, "Pedido guardado", Toast.LENGTH_SHORT).show()

            }
            .addOnFailureListener {
                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show()
            }
    }

    /*
    private fun cargarPedidos() {
        db.collection("pedidos")
            .get()
            .addOnSuccessListener { result ->
                listaPedidos.clear()
                for (doc in result) {
                    val platos = doc.get("platos") as? List<String> ?: emptyList()
                    listaPedidos.add(Pedido(platos))
                }
                adapter.notifyDataSetChanged()
            }
    }

     */

    private fun limpiarCheckboxes(checkboxes: List<Pair<CheckBox, String>>) {
        checkboxes.forEach { it.first.isChecked = false }
    }





}
