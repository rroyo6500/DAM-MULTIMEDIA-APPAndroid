package com.rroyo.app.dado

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rroyo.appcafes.R

class LanzarDadoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lanzar_dado)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val texto = findViewById<TextView>(R.id.resDado)
        val editCantidad = findViewById<EditText>(R.id.editCantidad)

        fun lanzarDados(caras: Int) {
            val cantidad = editCantidad.text.toString().toIntOrNull()
            if (cantidad == null || cantidad <= 0) {
                Toast.makeText(this, "Introduce una cantidad de dados válida", Toast.LENGTH_SHORT).show()
                return
            }

            val resultados = mutableListOf<Int>()
            for (i in 1..cantidad) {
                resultados.add((1..caras).random())
            }

            val suma = resultados.sum()
            texto.text = "Resultados: ${resultados.joinToString(", ")}\nSuma: $suma"
        }

        findViewById<Button>(R.id.bD6).setOnClickListener {
            lanzarDados(6)
        }

        findViewById<Button>(R.id.bD10).setOnClickListener {
            lanzarDados(10)
        }

        findViewById<Button>(R.id.bD12).setOnClickListener {
            lanzarDados(12)
        }

        findViewById<Button>(R.id.bD20).setOnClickListener {
            lanzarDados(20)
        }

        findViewById<Button>(R.id.bDN).setOnClickListener {
            val max = findViewById<EditText>(R.id.editCaras)
                .text.toString().toIntOrNull()
            if (max != null && max >= 2) {
                lanzarDados(max)
            } else {
                Toast.makeText(this, "Introduce un número de caras (>= 2)", Toast.LENGTH_SHORT).show()
            }
        }
    }
}