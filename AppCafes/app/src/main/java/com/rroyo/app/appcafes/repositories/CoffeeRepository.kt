package com.rroyo.app.appcafes.repositories

import com.rroyo.app.appcafes.data.CoffeeInterface
import com.rroyo.app.appcafes.data.CoffeeList

class CoffeeRepository private constructor() {

    companion object {
        val instance = CoffeeRepository()
    }

    val coffeeList: CoffeeInterface = CoffeeList()

    init {
        coffeeList.populate()
    }
}