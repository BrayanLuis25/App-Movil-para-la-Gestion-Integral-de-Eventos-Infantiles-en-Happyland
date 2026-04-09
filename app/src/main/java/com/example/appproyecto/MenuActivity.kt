package com.example.appproyecto

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.FirebaseApp

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)
        // Inicializar Firebase en tu app
        FirebaseApp.initializeApp(this)

        val btnJuegos = findViewById<Button>(R.id.btnJuegos)
        val btnPerfil = findViewById<Button>(R.id.btnPerfil)
        val btnPedidos = findViewById<Button>(R.id.btnPedidos)
        val btnReservas = findViewById<Button>(R.id.btnReservas)

        btnJuegos.setOnClickListener {
            startActivity(Intent(this, JuegosActivity::class.java))
        }
        btnPerfil.setOnClickListener {
            startActivity(Intent(this, PerfilActivity::class.java))
        }
        btnPedidos.setOnClickListener {
            startActivity(Intent(this, PedidosActivity::class.java))
        }
        btnReservas.setOnClickListener {
            startActivity(Intent(this, ReservasActivity::class.java))
        }

    }
}