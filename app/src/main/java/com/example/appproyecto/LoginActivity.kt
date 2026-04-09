package com.example.appproyecto

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginButton: Button
    private lateinit var registerButton: Button

    // Usuario p
    private val fakeEmail = "test@happy.com"
    private val fakePassword = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Vincular vistas
        emailEditText = findViewById(R.id.emailEditText)
        passwordEditText = findViewById(R.id.passwordEditText)
        loginButton = findViewById(R.id.loginButton)
        registerButton = findViewById(R.id.registerButton)

        // Acción botón iniciar sesión
        loginButton.setOnClickListener {
            loginUser()
        }

        // Acción botón registrarse
        registerButton.setOnClickListener {
            Toast.makeText(this, "Función de registro simulada", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loginUser() {
        val email = emailEditText.text.toString().trim()
        val password = passwordEditText.text.toString().trim()

        // Mostrar lo que se captura para depurar (opcional)
        // Toast.makeText(this, "Email: $email\nPassword: $password", Toast.LENGTH_LONG).show()

        if (email.equals(fakeEmail, ignoreCase = true) && password == fakePassword) {
            // Avanza a MainActivity si coincide
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()

        } else {
            Toast.makeText(this, "Correo o contraseña incorrectos", Toast.LENGTH_SHORT).show()
        }
    }
}
