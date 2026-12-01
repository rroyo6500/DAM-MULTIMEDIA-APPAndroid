package com.rroyo.app.appcafes

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rroyo.app.appcafes.repositories.CoffeeRepository
import com.rroyo.appcafes.R

class AppCafesMainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_cafes_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.bIrCafe).setOnClickListener {
            showSelectDialog()
        }

        findViewById<Button>(R.id.bLista).setOnClickListener {
            val intent = Intent(this, CoffeeListActivity::class.java)
            startActivity(intent)
        }
    }

    private fun showSelectDialog() {
        val input = EditText(this)
        input.inputType = InputType.TYPE_CLASS_NUMBER
        input.hint = "Número de café"

        AlertDialog.Builder(this)
            .setTitle("Elige un café")
            .setMessage("Introduce un número para elegir el café")
            .setView(input)
            .setPositiveButton("Buscar") { _, _ ->
                val text = input.text.toString()
                if (text.isNotEmpty()) {
                    val num = text.toInt()
                    val total = CoffeeRepository.instance.coffeeList.length()
                    if (num in 0 until total) {
                        val intent = Intent(this, CoffeeActivity::class.java)
                        intent.putExtra(CoffeeActivity.COFFEE_ID, num)
                        startActivity(intent)
                    } else {
                        Toast.makeText(this, "Índice fuera de rango (0 - ${total - 1})", Toast.LENGTH_SHORT).show()
                    }
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}