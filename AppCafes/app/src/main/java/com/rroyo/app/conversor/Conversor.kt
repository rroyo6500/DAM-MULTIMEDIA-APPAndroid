package com.rroyo.app.conversor

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rroyo.appcafes.R

class ConversorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_conversor)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etCantidad = findViewById<EditText>(R.id.etCantidad)
        val spOrigen = findViewById<Spinner>(R.id.spOrigen)
        val spDestino = findViewById<Spinner>(R.id.spDestino)
        val tvResultado = findViewById<TextView>(R.id.tvResultadoDivisa)
        val btnConvertir = findViewById<Button>(R.id.btnConvertir)

        val adaptadorSpinner = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            Divisa.entries
        )
        spOrigen.adapter = adaptadorSpinner
        spDestino.adapter = adaptadorSpinner
        spDestino.setSelection(1)

        btnConvertir.setOnClickListener {
            val cantidad = etCantidad.text.toString().trim().replace(',', '.').toDoubleOrNull()
            if (cantidad == null || cantidad < 0) {
                tvResultado.text = "Introduce una cantidad válida (>= 0)"
                return@setOnClickListener
            }

            val origen = spOrigen.selectedItem as Divisa
            val destino = spDestino.selectedItem as Divisa

            val enEuros = cantidad / origen.unidadesPorEuro
            val convertido = enEuros * destino.unidadesPorEuro

            tvResultado.text = "%.2f %s = %.2f %s".format(
                cantidad, origen.simbolo, convertido, destino.simbolo
            )
        }
    }
}