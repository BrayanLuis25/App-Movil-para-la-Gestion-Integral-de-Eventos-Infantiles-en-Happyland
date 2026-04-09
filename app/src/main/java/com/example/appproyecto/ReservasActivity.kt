package com.example.appproyecto

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

import com.google.firebase.firestore.FirebaseFirestore
import java.util.*

class ReservasActivity : AppCompatActivity() {

    private lateinit var  db: FirebaseFirestore

    private lateinit var fechaButton: Button
    private lateinit var fechaTextView: TextView
    private lateinit var tipoSpinner: Spinner
    private lateinit var reservarButton: Button

    //Fecha
    private var fechaSeleccionada: String = ""



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reservas)

        db = FirebaseFirestore.getInstance()

        fechaButton = findViewById(R.id.fechaButton)
        fechaTextView = findViewById(R.id.fechaTextView)
        tipoSpinner = findViewById(R.id.tipoSpinner)
        reservarButton = findViewById(R.id.reservarButton)

        val listadoButton = findViewById<Button>(R.id.listadoButton)

        // Configurar Spinner
        val tipos = arrayOf("Cumpleaños", "Baby Shower", "Bautizo", "Fiesta Temática")
        tipoSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, tipos)

        // Botón para mostrar DatePicker
        fechaButton.setOnClickListener {
            val c = Calendar.getInstance()
            val year = c.get(Calendar.YEAR)
            val month = c.get(Calendar.MONTH)
            val day = c.get(Calendar.DAY_OF_MONTH)

            //Formatear la fecha correctamente (con ceros)
                val datePickerDialog = DatePickerDialog(this, { _, y, m, d ->

                val dia= String.format("%02d", d)
                val mes= String.format("%02d", m+1)
                val año = y.toString()
                fechaSeleccionada = "$dia/$mes/$año"
                fechaTextView.text = "Fecha: $fechaSeleccionada"
            }, year, month, day)

            datePickerDialog.show()
        }
/*
        reservarButton.setOnClickListener {
            val tipoEvento = tipoSpinner.selectedItem.toString()
            if (fechaSeleccionada.isEmpty()) {
                Toast.makeText(this, "Selecciona una fecha primero", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "¡Reserva confirmada para $tipoEvento el $fechaSeleccionada!", Toast.LENGTH_LONG).show()
                fechaTextView.text = "Fecha: No seleccionada"
                fechaSeleccionada = ""
                tipoSpinner.setSelection(0)
            }
        }
        */

        reservarButton.setOnClickListener {
            val tipoEvento = tipoSpinner.selectedItem.toString()

            if (tipoEvento.isEmpty() || fechaSeleccionada.isEmpty()) {
                Toast.makeText(this, "Seleccione primero una fecha", Toast.LENGTH_SHORT).show()
                return@setOnClickListener

            } else {

                //MostrarAlertDialog
               // El propio objeto ReservaActivity (es decir, this) manejará el evento cuando se haga clic en el botón."
                //this nunca apunta a la clase, solo al objeto que se está ejecutando en ese momento."Este mismo objeto sabrá cómo responder al clic"
                AlertDialog.Builder(this)
                    .setTitle("Confirmar reserva")
                    .setMessage("¿Deseas reservar el evento \"$tipoEvento\" para el dia $fechaSeleccionada?")

                    .setPositiveButton("Sí"){_,_ ->guardarReserva(tipoEvento, fechaSeleccionada)
                    }
                    .setNegativeButton("Cancelar", null).show()

            }
        }

        listadoButton.setOnClickListener {
          val intent= Intent(this,ListaReservasActivity::class.java)
            startActivity(intent)
        }




    }
    //LLAMADA A METODO EN FIREBASE
    private fun guardarReserva(tipoEvento: String, fecha: String){

        val reserva = hashMapOf(
            "tipo" to tipoEvento,
            "fecha" to fecha
        )
        // Guardar en Firestore
        db.collection("reservas")
            .add(reserva)
            .addOnSuccessListener {
            Toast.makeText(this, "Reserva guardada",Toast.LENGTH_SHORT).show()
                // Limpiar campos
                fechaTextView.text = "Fecha: No seleccionada"
                fechaSeleccionada = ""
                tipoSpinner.setSelection(0)
        }
            .addOnFailureListener {
                Toast.makeText(this, "Error al guardar en Firestore", Toast.LENGTH_SHORT).show()
            }

            }


}
