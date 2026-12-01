package com.rroyo.app.appcafes

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rroyo.app.appcafes.repositories.CoffeeRepository
import com.rroyo.app.appcafes.view.CoffeeAdapter
import com.rroyo.appcafes.R

class CoffeeActivity : AppCompatActivity() {

    companion object {
        const val COFFEE_ID = "numero cafe"
    }

    private var coffeeId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        coffeeId = intent.extras?.getInt(COFFEE_ID) ?: 0
        enableEdgeToEdge()
        setContentView(R.layout.activity_coffee)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar = findViewById<Toolbar>(R.id.toolbar_cafe)
        setSupportActionBar(toolbar)
    }

    override fun onResume() {
        super.onResume()
        val list = CoffeeRepository.instance.coffeeList
        if (coffeeId in 0 until list.length()) {
            val coffee = list.getCoffee(coffeeId)

            findViewById<TextView>(R.id.textNombre).text = coffee.name

            val icon = findViewById<ImageView>(R.id.iconoGrande)
            val draw = AppCompatResources.getDrawable(this, coffee.region.regionImage)
            icon.setImageDrawable(draw)

            findViewById<TextView>(R.id.textProductor).text = coffee.productor
            findViewById<TextView>(R.id.textNotas).text = coffee.aromaticNotes

            val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
            ratingBar.rating = coffee.score.toFloat()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_vista_cafe, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.boton_menu_editar -> {
                val intent = Intent(this, EditCoffeeActivity::class.java)
                intent.putExtra(COFFEE_ID, coffeeId)
                startActivity(intent)
                true
            }
            R.id.boton_menu_eliminar -> {
                AlertDialog.Builder(this)
                    .setTitle("Eliminar café")
                    .setMessage("¿Seguro que quieres eliminar este café?")
                    .setPositiveButton("Eliminar") { _, _ ->
                        CoffeeRepository.instance.coffeeList.deleteCoffee(coffeeId)
                        CoffeeAdapter.getInstance().notifyItemRemoved(coffeeId)
                        CoffeeAdapter.getInstance().notifyItemRangeChanged(
                            coffeeId,
                            CoffeeRepository.instance.coffeeList.length()
                        )
                        finish()
                    }
                    .setNegativeButton("Cancelar", null)
                    .show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}