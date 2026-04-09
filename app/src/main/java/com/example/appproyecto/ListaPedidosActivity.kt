package com.example.appproyecto

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore



import android.graphics.pdf.PdfDocument
import android.graphics.Paint
import android.graphics.Canvas
import android.os.Environment
import android.provider.MediaStore
import android.content.ContentValues
import java.io.File
import java.io.FileOutputStream


class ListaPedidosActivity : AppCompatActivity() {


    private lateinit var db: FirebaseFirestore
    private lateinit var tablaPedidos: TableLayout



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista_pedidos)

        db = FirebaseFirestore.getInstance()
        tablaPedidos = findViewById(R.id.tablaPedidos)
        //Eliminar

        cargarPedidos()

        // Dentro de onCreate
        val btnGenerarPDF: Button = findViewById(R.id.btnGenerarPDF)
        btnGenerarPDF.setOnClickListener {
            generarPDF()
        }

    }

    //Traer desde Firebase
    private fun cargarPedidos() {

        db.collection("pedidos")
            .get()
            .addOnSuccessListener { result ->
                for (document in result) {
                    val docId =document.id

                    val platosMap = document.get("platos") as? Map<*, *> ?: emptyMap<String, Int>()

                    val fila: TableRow = LayoutInflater.from(this)
                        .inflate(R.layout.tbfila_pedidos, null) as TableRow

                    val tvPlatos = fila.findViewById<TextView>(R.id.tvTipoPedidos)
                    val tvCantidad = fila.findViewById<TextView>(R.id.tvCantidadPedidos)
                    //PARA ELIMINAR
                    val btnEliminar= fila.findViewById<Button>(R.id.btnEliminar)

                    // Separar nombres y cantidades
                    val nombres = platosMap.keys.joinToString(", ")
                    val cantidades = platosMap.values.joinToString(", ")

                    tvPlatos.text = nombres
                    tvCantidad.text = cantidades

                    btnEliminar.setOnClickListener {
                        db.collection("pedidos").document(docId)
                            .delete()
                            .addOnSuccessListener {
                                tablaPedidos.removeView(fila)
                                Toast.makeText(this, "Pedido eliminado", Toast.LENGTH_SHORT).show()
                            }
                            .addOnFailureListener {
                                Toast.makeText(this, "Error al eliminar", Toast.LENGTH_SHORT).show()
                            }
                    }

                    tablaPedidos.addView(fila)
                }
            }
            .addOnFailureListener { exception ->
                val fila = TableRow(this)
                val error = TextView(this).apply {
                    text = "Error al cargar: ${exception.message}"
                    setPadding(8, 8, 8, 8)
                }
                fila.addView(error)
                tablaPedidos.addView(fila)
            }
    }

//GENERAR REPORTES
private fun generarPDF() {

    val db = FirebaseFirestore.getInstance()

    // 📥 Consultamos la colección de pedidos
    db.collection("pedidos")
        .get()
        .addOnSuccessListener { result ->
            if (result.isEmpty) {
                Toast.makeText(this, "No hay pedidos en Firebase", Toast.LENGTH_SHORT).show()
                return@addOnSuccessListener
            }

            val pdfDocument = PdfDocument()
            val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
            val page = pdfDocument.startPage(pageInfo)
            val canvas = page.canvas
            val paint = Paint()

            var yPos = 80f
            paint.textSize = 18f
            paint.isFakeBoldText = true
            canvas.drawText("LISTADO DE PEDIDOS", 200f, yPos, paint)

            paint.textSize = 14f
            paint.isFakeBoldText = false
            yPos += 40f

            // 🧾 Recorremos los documentos y los escribimos en el PDF
            for (document in result) {
                val platosMap = document.get("platos") as? Map<*, *>
                val idPedido = document.id

                canvas.drawText("Pedido ID: $idPedido", 50f, yPos, paint)
                yPos += 20f

                if (platosMap != null && platosMap.isNotEmpty()) {
                    for ((plato, cantidad) in platosMap) {
                        canvas.drawText("• $plato → $cantidad unidades", 80f, yPos, paint)
                        yPos += 20f
                    }
                } else {
                    canvas.drawText("Sin platos registrados", 80f, yPos, paint)
                    yPos += 20f
                }

                yPos += 10f

                // Nueva página si llegamos al final
                if (yPos > 800f) {
                    pdfDocument.finishPage(page)
                    val nextPageInfo = PdfDocument.PageInfo.Builder(595, 842, 2).create()
                    val nextPage = pdfDocument.startPage(nextPageInfo)
                    yPos = 80f
                }
            }

            pdfDocument.finishPage(page)

            // 📂 Ruta de guardado compatible con Android 10+
            val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            val file = File(downloadsDir, "Pedidos.pdf")

            try {
                pdfDocument.writeTo(FileOutputStream(file))
                Toast.makeText(this, "PDF generado en Descargas: ${file.absolutePath}", Toast.LENGTH_LONG).show()
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this, "Error al generar PDF: ${e.message}", Toast.LENGTH_LONG).show()
            } finally {
                pdfDocument.close()
            }
        }
        .addOnFailureListener { e ->
            Toast.makeText(this, "Error al obtener pedidos: ${e.message}", Toast.LENGTH_LONG).show()
        }
}
}