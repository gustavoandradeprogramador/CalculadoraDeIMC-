
package com.example.calculadoradeimc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Resultado : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)


        val imc = intent.getFloatExtra("imc", 0f)

        val resultado = findViewById<TextView>(
            R.id.editTextNumberDecimal
        )

        val classificacao = findViewById<TextView>(
            R.id.Resultado
        )

        val botaoNovamente = findViewById<Button>(
            R.id.btn_calcula_novamente
        )

        resultado.text = String.format("%.2f", imc)

        classificacao.text = when {
            imc < 18.5 -> "Abaixo do peso"
            imc < 25 -> "Normal"
            imc < 30 -> "Acima do peso"
            imc < 35 -> "Obesidade grau I"
            imc < 40 -> "Obesidade grau II"
            else -> "Obesidade grau III"
        }

        botaoNovamente.setOnClickListener {
            val intent = Intent(this, pagina_de_dados::class.java)
            startActivity(intent)
            finish()
        }
    }
}
