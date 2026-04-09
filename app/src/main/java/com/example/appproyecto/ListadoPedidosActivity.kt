/*
package com.example.appproyecto

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.appproyecto.adapters.PedidoAdapter
import com.example.appproyecto.models.Pedido
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.firestore.FirebaseFirestore

class ListadoPedidosActivity : AppCompatActivity() {

    // Declarar instancia de Firestore
    private lateinit var db: FirebaseFirestore


    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PedidoAdapter
    private val listaPedidos = mutableListOf<Pedido>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listado)

        // Inicializar Firestore


        recyclerView = findViewById(R.id.recyclerListado)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = PedidoAdapter(listaPedidos)
        recyclerView.adapter = adapter

        cargarPedidosDesdeFirebase()
    }

    private fun cargarPedidosDesdeFirebase() {
        val database = FirebaseDatabase.getInstance()
        val pedidosRef = database.getReference("pedidos")

        pedidosRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                listaPedidos.clear()
                for (pedidoSnap in snapshot.children) {
                    val pedido = pedidoSnap.getValue(Pedido::class.java)
                    if (pedido != null) {
                        listaPedidos.add(pedido)
                    }
                }
                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@ListadoPedidosActivity, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
*/