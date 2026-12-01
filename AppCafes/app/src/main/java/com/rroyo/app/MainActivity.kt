package com.rroyo.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rroyo.app.calculator.CalculadoraActivity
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

        findViewById<Button>(R.id.b_TresEnRaya).setOnClickListener {
            val intent = Intent(this, TicTacToeActivity::class.java)
            startActivity(intent);
        }
        findViewById<Button>(R.id.b_calculadora).setOnClickListener {
            val intent = Intent(this, CalculadoraActivity::class.java)
            startActivity(intent);
        }

    }
}