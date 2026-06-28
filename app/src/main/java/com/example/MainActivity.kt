package com.example

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : ComponentActivity() {

    private lateinit var recyclerTareas: RecyclerView
    private lateinit var btnProductos: Button
    private lateinit var btnTareas: Button

    private val productos = listOf(
        Producto("Arroz 2Kg", R.drawable.imagen4, "Abastos", 5.25F),
        Producto("Azucar 2Kg", R.drawable.imagen4, "Abastos", 25.20F),
        Producto("Detergente", R.drawable.imagen4, "Limpieza", 10.20F),
        Producto("Aceite", R.drawable.imagen4, "Abastos", 12.20F),
        Producto("Dulces", R.drawable.imagen4, "Abastos", 11.20F),
        Producto("Atun", R.drawable.imagen4, "Abastos", 5.20F),
        Producto("Café", R.drawable.imagen4, "Abastos", 3.20F)
    )

    private val tareas = listOf(
        "Comprar pan",
        "Llamar a mamá",
        "Terminar proyecto",
        "Estudiar Android",
        "Ir al gimnasio"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerTareas = findViewById(R.id.recyclerTareas)
        btnProductos = findViewById(R.id.btnProductos)
        btnTareas = findViewById(R.id.btnTareas)

        recyclerTareas.layoutManager = LinearLayoutManager(this)

        // Show products by default as requested
        showProductsList()

        btnProductos.setOnClickListener {
            showProductsList()
        }

        btnTareas.setOnClickListener {
            showTasksList()
        }
    }

    private fun showProductsList() {
        recyclerTareas.adapter = ProductoAdapter(productos)

        // Update button colors and states visually
        btnProductos.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#007BFF"))
        btnProductos.setTextColor(Color.parseColor("#FFFFFF"))

        btnTareas.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#E9ECEF"))
        btnTareas.setTextColor(Color.parseColor("#495057"))
    }

    private fun showTasksList() {
        recyclerTareas.adapter = TareaAdapter(tareas)

        // Update button colors and states visually
        btnProductos.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#E9ECEF"))
        btnProductos.setTextColor(Color.parseColor("#495057"))

        btnTareas.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#007BFF"))
        btnTareas.setTextColor(Color.parseColor("#FFFFFF"))
    }
}
