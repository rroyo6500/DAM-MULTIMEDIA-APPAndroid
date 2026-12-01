package com.rroyo.app.conversor

enum class Divisa(val nombre: String, val simbolo: String, val unidadesPorEuro: Double) {
    EUR("Euro (EUR)", "€", 1.0),
    USD("Dólar estadounidense (USD)", "$", 1.08),
    GBP("Libra esterlina (GBP)", "£", 0.85),
    JPY("Yen japonés (JPY)", "¥", 162.5);

    override fun toString(): String = nombre
}