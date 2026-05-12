package com.example.androidstudio

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_main)

        val cajaTexto = findViewById<EditText>(R.id.editTextMensaje)
        val boton = findViewById<Button>(R.id.buttonEnviar)
        val label = findViewById<TextView>(R.id.textViewResultado)

        boton.setOnClickListener {

            val texto = cajaTexto.text.toString()

            label.text = texto

            Toast.makeText(
                this,
                "Texto enviado con éxito",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}