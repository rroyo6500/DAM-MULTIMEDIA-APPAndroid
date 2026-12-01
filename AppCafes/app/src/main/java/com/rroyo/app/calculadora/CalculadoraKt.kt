package com.rroyo.app.calculadora

class CalculadoraKt {

    var num1: String = ""
    var num2: String = ""
    var operacion: Char = 0.toChar()

    fun meterNumero(num: Int) {
        this.num2 += num
    }

    fun meterComa() {
        if (!num2.contains(".")) {
            if (num2.isEmpty()) num2 = "0." else num2 += "."
        }
    }

    fun clear() {
        num1 = ""
        num2 = ""
        operacion = 0.toChar()
    }

    fun operacion(op: Char) {
        if (num2.isNotEmpty()) {
            num1 = num2
            num2 = ""
            operacion = op
        }
    }

    fun igual() {
        val n1 = this.num1.toDoubleOrNull() ?: return
        val n2 = this.num2.toDoubleOrNull() ?: return

        this.num2 = when (operacion) {
            '+' -> (n1 + n2).toString()
            '-' -> (n1 - n2).toString()
            '*' -> (n1 * n2).toString()
            '/' -> if (n2 != 0.0) (n1 / n2).toString() else "Error"
            else -> this.num2
        }
        this.num1 = ""
        this.operacion = 0.toChar()
    }
}