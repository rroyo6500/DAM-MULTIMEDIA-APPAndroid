package com.rroyo.app.calculator

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rroyo.app.calculator.core.Calculator
import com.rroyo.appcafes.R

class CalculadoraActivity : AppCompatActivity() {

    val c : Calculator = Calculator()
    lateinit var txtResult : TextView

    var actualNumber: String = ""
    var lastText: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculadora)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        txtResult = findViewById<TextView>(R.id.txtResult)

        init()

    }

    private fun init() {
        val onClickListener : View.OnClickListener = View.OnClickListener { v ->
            val btn : Button = findViewById<Button>(v?.id!!)
            val char : String = btn.text.toString()
            val txt : String = txtResult.text.toString()

            try {

                val num : Int = char.toInt()
                actualNumber += num.toString()
                txtResult.text = String.format("$lastText $actualNumber")

            } catch (ignored: NumberFormatException) {
                Log.d("asd", char.contains(Regex(".*[+\\-*/^].*")).toString())
                if (char.contains(Regex(".*[+\\-*/^].*"))) {
                    c.addNumber(actualNumber.toDouble())
                    c.addOperand(char)
                    lastText = "$lastText $actualNumber $char"
                    actualNumber = ""
                    txtResult.text = lastText
                }
            }

        }

        findViewById<Button>(R.id.bDot).setOnClickListener {
            if (!actualNumber.contains(".")) {
                actualNumber += '.'
                txtResult.text = String.format("$lastText $actualNumber")
            }
        }

        findViewById<Button>(R.id.bEqual).setOnClickListener {
            val result : Double = c.calculate()
            c.addNumber(result)
            txtResult.text = result.toString()
            actualNumber = result.toString()
        }

        findViewById<Button>(R.id.bClear).setOnClickListener {
            actualNumber = ""
            lastText = ""
            txtResult.text = ""
            c.clear()
        }

        findViewById<Button>(R.id.bNum0).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bNum1).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bNum2).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bNum3).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bNum4).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bNum5).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bNum6).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bNum7).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bNum8).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bNum9).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bPlus).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bSub).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bMult).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.bDiv).setOnClickListener(onClickListener)

    }



}