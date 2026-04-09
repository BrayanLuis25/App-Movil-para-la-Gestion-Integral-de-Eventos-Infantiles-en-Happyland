package com.example.appproyecto.models

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.appproyecto.R

import com.google.firebase.firestore.FirebaseFirestore

class FireActivity : AppCompatActivity(){

    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstancesState:Bundle?){
         super.onCreate(savedInstancesState )
   // setContentView(R.layout.activity_reservas)
    }
}