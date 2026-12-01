package com.rroyo.app.appcafes

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.RatingBar
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rroyo.app.appcafes.enums.Region
import com.rroyo.app.appcafes.model.Coffee
import com.rroyo.app.appcafes.repositories.CoffeeRepository
import com.rroyo.app.appcafes.view.CoffeeAdapter
import com.rroyo.appcafes.R

class EditCoffeeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_coffee)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editName = findViewById<EditText>(R.id.editNombre)
        val editProductor = findViewById<EditText>(R.id.editProductor)
        val spinnerRegion = findViewById<Spinner>(R.id.spinnerRegion)
        val rating = findViewById<RatingBar>(R.id.editRating)
        val editNotes = findViewById<EditText>(R.id.editNotas)
        val btnSave = findViewById<Button>(R.id.bGuardar)

        val regions = Region.values()
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, regions)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerRegion.adapter = spinnerAdapter

        val hasId = intent.hasExtra(CoffeeActivity.COFFEE_ID)
        val coffeeId = intent.getIntExtra(CoffeeActivity.COFFEE_ID, -1)

        if (hasId && coffeeId != -1) {
            // editar
            val coffee = CoffeeRepository.instance.coffeeList.getCoffee(coffeeId)
            editName.setText(coffee.name)
            editProductor.setText(coffee.productor)
            spinnerRegion.setSelection(regions.indexOf(coffee.region))
            rating.rating = coffee.score.toFloat()
            editNotes.setText(coffee.aromaticNotes)

            btnSave.setOnClickListener {
                coffee.name = editName.text.toString()
                coffee.productor = editProductor.text.toString()
                coffee.region = spinnerRegion.selectedItem as Region
                coffee.aromaticNotes = editNotes.text.toString()
                coffee.score = rating.rating.toInt()

                CoffeeRepository.instance.coffeeList.updateCoffee(coffeeId, coffee)
                CoffeeAdapter.getInstance().notifyItemChanged(coffeeId)
                finish()
            }
        } else {
            // añadir nuevo
            btnSave.setOnClickListener {
                val newCoffee = Coffee(
                    name = editName.text.toString(),
                    region = spinnerRegion.selectedItem as Region,
                    score = rating.rating.toInt(),
                    aromaticNotes = editNotes.text.toString(),
                    productor = editProductor.text.toString()
                )
                val list = CoffeeRepository.instance.coffeeList
                list.addNewCoffee(newCoffee)
                CoffeeAdapter.getInstance().notifyItemInserted(list.length() - 1)
                finish()
            }
        }
    }
}