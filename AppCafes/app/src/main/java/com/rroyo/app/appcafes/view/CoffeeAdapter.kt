package com.rroyo.app.appcafes.view

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.RecyclerView
import com.rroyo.app.appcafes.CoffeeActivity
import com.rroyo.app.appcafes.repositories.CoffeeRepository
import com.rroyo.appcafes.R

class CoffeeAdapter : RecyclerView.Adapter<CoffeeAdapter.CoffeeViewHolder>() {

    companion object {
        private var instance: CoffeeAdapter? = null

        fun getInstance(): CoffeeAdapter {
            if (instance == null) {
                instance = CoffeeAdapter()
            }
            return instance!!
        }
    }

    val list = CoffeeRepository.instance.coffeeList

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CoffeeViewHolder {
        val context = parent.context
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val view = inflater.inflate(R.layout.tarjeta_cafe, parent, false)
        return CoffeeViewHolder(view, parent.context)
    }

    override fun onBindViewHolder(holder: CoffeeViewHolder, position: Int) {
        val coffee = list.getCoffee(position)
        holder.itemView.findViewById<TextView>(R.id.tarjeta_nombre).text = coffee.name
        holder.itemView.findViewById<TextView>(R.id.tarjeta_productor).text = coffee.productor
        holder.itemView.findViewById<TextView>(R.id.tarjeta_notas).text = coffee.aromaticNotes

        val draw = AppCompatResources.getDrawable(holder.context, coffee.region.regionImage)
        holder.itemView.findViewById<ImageView>(R.id.icono_pequenno).setImageDrawable(draw)
    }

    override fun getItemCount(): Int {
        return list.length()
    }

    class CoffeeViewHolder(itemView: View, val context: Context) : RecyclerView.ViewHolder(itemView) {
        init {
            val layout = itemView.findViewById<LinearLayout>(R.id.base_tarjeta)
            layout.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val intent = Intent(context, CoffeeActivity::class.java)
                    intent.putExtra(CoffeeActivity.COFFEE_ID, position)
                    context.startActivity(intent)
                }
            }
        }
    }
}