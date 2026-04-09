package com.example.appproyecto

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.appproyecto.models.Perfil

class Sqlite(context: Context) : SQLiteOpenHelper(context, "basedatos", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE perfil (id INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT, correo TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS perfil")
        onCreate(db)
    }

    fun insertarPerfil(nombre: String, correo: String): Long {
        val valores = ContentValues()
        valores.put("nombre", nombre)
        valores.put("correo", correo)
        val db = writableDatabase
        return db.insert("perfil", null, valores)
    }

    fun obtenerTodosLosPerfiles(): List<Perfil> {
        val lista = mutableListOf<Perfil>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT id, nombre, correo FROM perfil", null)
        while (cursor.moveToNext()) {
            val id = cursor.getInt(0)
            val nombre = cursor.getString(1)
            val correo = cursor.getString(2)
            lista.add(Perfil(id, nombre, correo))
        }
        cursor.close()
        return lista
    }

    fun actualizarPerfil(id: Int, nombre: String, correo: String): Int {
        val valores = ContentValues()
        valores.put("nombre", nombre)
        valores.put("correo", correo)
        val db = writableDatabase
        return db.update("perfil", valores, "id = ?", arrayOf(id.toString()))
    }

    fun Retornarid(nombre: String, correo: String): Int {
        val db = writableDatabase
        val valores = ContentValues().apply {
            put("nombre", nombre)
            put("correo", correo)
        }
        val id = db.insert("perfil", null, valores)
        return id.toInt()
    }

}
