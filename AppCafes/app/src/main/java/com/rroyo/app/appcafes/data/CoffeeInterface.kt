package com.rroyo.app.appcafes.data

import com.rroyo.app.appcafes.enums.Region
import com.rroyo.app.appcafes.model.Coffee

interface CoffeeInterface {

    fun populate() {
        addNewCoffee(
            Coffee(name = "Santos", region = Region.BRASIL, productor = "Productor en Minas Gerais")
        )
        addNewCoffee(
            Coffee(name = "Mateo", region = Region.COLOMBIA, productor = "Caficultor del Eje Cafetero")
        )
        addNewCoffee(
            Coffee(name = "Abebe", region = Region.ETHIOPIA, productor = "Recolector en Yirgacheffe")
        )
        addNewCoffee(
            Coffee(name = "Carlos", region = Region.GUATEMALA, productor = "Tostador en Antigua")
        )
        addNewCoffee(
            Coffee(name = "Elena", region = Region.HONDURAS, productor = "Productora en Copán")
        )
        addNewCoffee(
            Coffee(name = "Budi", region = Region.INDONESIA, productor = "Cultivador en Sumatra")
        )
        addNewCoffee(
            Coffee(name = "Kamau", region = Region.KENYA, productor = "Agrónomo en Nyeri")
        )
        addNewCoffee(
            Coffee(name = "Sofía", region = Region.MEXICO, productor = "Barista en Chiapas")
        )
        addNewCoffee(
            Coffee(name = "Diego", region = Region.PANAMA, productor = "Productor en Boquete")
        )
        addNewCoffee(
            Coffee(
                name = "Valeria",
                region = Region.PERU,
                score = 5,
                aromaticNotes = "Especialista en altura, notas florales y cítricas",
                productor = "Catadora en Cajamarca"
            )
        )
    }

    fun addNewCoffee(coffee: Coffee)
    fun updateCoffee(id: Int, coffee: Coffee)
    fun deleteCoffee(id: Int)
    fun getCoffee(id: Int): Coffee
    fun getCoffee(name: String): Coffee?
    fun length(): Int
}