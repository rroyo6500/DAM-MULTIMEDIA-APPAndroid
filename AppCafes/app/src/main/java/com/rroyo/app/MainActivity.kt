package com.rroyo.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rroyo.app.appcafes.AppCafesMainActivity
import com.rroyo.app.calculadora.CalculadoraActivity
import com.rroyo.app.conversor.ConversorActivity
import com.rroyo.app.dado.LanzarDadoActivity
import com.rroyo.app.games.tictactoe.TicTacToeActivity
import com.rroyo.appcafes.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.b_appcafes).setOnClickListener {
            startActivity(Intent(this, AppCafesMainActivity::class.java))
        }

        findViewById<Button>(R.id.b_calculadora).setOnClickListener {
            startActivity(Intent(this, CalculadoraActivity::class.java))
        }

        findViewById<Button>(R.id.b_conversorMoneda).setOnClickListener {
            startActivity(Intent(this, ConversorActivity::class.java))
        }

        findViewById<Button>(R.id.b_TresEnRaya).setOnClickListener {
            startActivity(Intent(this, TicTacToeActivity::class.java))
        }

        findViewById<Button>(R.id.b_dado).setOnClickListener {
            startActivity(Intent(this, LanzarDadoActivity::class.java))
        }
    }
}