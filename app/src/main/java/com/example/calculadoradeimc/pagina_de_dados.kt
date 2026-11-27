package com.example.calculadoradeimc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class pagina_de_dados : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pagina_de_dados)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val campoPeso = findViewById<EditText>(R.id.btn_peso)
        val campoAltura = findViewById<EditText>(R.id.btn_altura)
        val botaoCalcular = findViewById<Button>(R.id.btn_calcular)

        botaoCalcular.setOnClickListener {

            val pesoTexto = campoPeso.text.toString().replace(",", ".")
            val alturaTexto = campoAltura.text.toString().replace(",", ".")

            if (pesoTexto.isEmpty() || alturaTexto.isEmpty()) {
                Toast.makeText(this, "Preencha o peso e a altura ", Toast.LENGTH_SHORT).show()
            } else {

                val peso = pesoTexto.toFloatOrNull()
                val altura = alturaTexto.toFloatOrNull()

                if (peso == null || altura == null || peso <= 0 || altura <= 0) {
                    Toast.makeText(this, "Digite valores validos", Toast.LENGTH_SHORT).show()
                } else {

                    val imc = peso / (altura * altura)

                    val intent = Intent(this, Resultado::class.java)
                    intent.putExtra("imc", imc)

                    startActivity(intent)
                }
            }
        }

    }
}