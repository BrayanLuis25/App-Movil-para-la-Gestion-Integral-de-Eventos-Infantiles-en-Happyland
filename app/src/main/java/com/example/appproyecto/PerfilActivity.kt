package com.example.appproyecto

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.appproyecto.models.Perfil
import com.google.firebase.database.FirebaseDatabase

class PerfilActivity : AppCompatActivity() {

    private lateinit var nombreEditText: EditText
    private lateinit var correoEditText: EditText
    private lateinit var btnEditar: Button
    private lateinit var btnGuardar: Button
    private lateinit var recyclerPerfiles: RecyclerView
    private lateinit var db: Sqlite
    private var perfilSeleccionado: Perfil? = null

    private fun users(perfil: Perfil) {
        val database = FirebaseDatabase.getInstance()
        val referencia = database.getReference("perfiles")
        referencia.child(perfil.id.toString()).setValue(perfil)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Referencias de UI
        nombreEditText = findViewById(R.id.editTextNombre)
        correoEditText = findViewById(R.id.editTextCorreo)
        btnEditar = findViewById(R.id.btnEditar)
        btnGuardar = findViewById(R.id.editarPerfilButton)
        recyclerPerfiles = findViewById(R.id.recyclerPerfiles)

        db = Sqlite(this)

        // Botón EDITAR: habilita los campos si se seleccionó un perfil
        btnEditar.setOnClickListener {
            if (perfilSeleccionado != null) {
                nombreEditText.isEnabled = true
                correoEditText.isEnabled = true
            } else {
                Toast.makeText(this, "Selecciona un perfil de la lista", Toast.LENGTH_SHORT).show()
            }
        }

        // Botón GUARDAR: guarda nuevo perfil o actualiza seleccionado
        btnGuardar.setOnClickListener {
            val nombre = nombreEditText.text.toString().trim()
            val correo = correoEditText.text.toString().trim()

            if (nombre.isEmpty() || correo.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (perfilSeleccionado != null) {
                // Actualizar perfil existente
                db.actualizarPerfil(perfilSeleccionado!!.id, nombre, correo)
                Toast.makeText(this, "Perfil actualizado", Toast.LENGTH_SHORT).show()
            } else {
                // Insertar nuevo perfil
                db.insertarPerfil(nombre, correo)
                Toast.makeText(this, "Perfil creado", Toast.LENGTH_SHORT).show()
            }

            limpiarCampos()
            cargarPerfiles()
        }

        cargarPerfiles()
    }

    // Cargar la lista de lista de perfiles
    private fun cargarPerfiles() {
        val perfiles = db.obtenerTodosLosPerfiles()
        recyclerPerfiles.layoutManager = LinearLayoutManager(this)
        recyclerPerfiles.adapter = PerfilAdapter(perfiles) { perfil ->
            perfilSeleccionado = perfil
            nombreEditText.setText(perfil.nombre)
            correoEditText.setText(perfil.correo)
            nombreEditText.isEnabled = false
            correoEditText.isEnabled = false
            Toast.makeText(this, "Perfil seleccionado: ${perfil.nombre}", Toast.LENGTH_SHORT).show()
        }
    }

    // Limpiar campos después de guardar
    private fun limpiarCampos() {
        perfilSeleccionado = null
        nombreEditText.setText("")
        correoEditText.setText("")
        nombreEditText.isEnabled = false
        correoEditText.isEnabled = false
    }

    // Flecha para regresar atrás
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
