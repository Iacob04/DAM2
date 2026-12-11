// MainActivity.kt
package com.example.tareas

// Imports añadidos: el modelo entregó solo un "fragmento" sin ellos
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tareas.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: TareaAdapter
    private var tareas: List<Tarea> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = TareaAdapter { tarea -> alternarCompletada(tarea) }
        binding.rvTareas.layoutManager = LinearLayoutManager(this)
        binding.rvTareas.adapter = adapter

        tareas = listOf(
            Tarea(1, "Estudiar Kotlin", "Repasar ListAdapter y DiffUtil", false, System.currentTimeMillis()),
            Tarea(2, "Entregar práctica", "Subir el proyecto al aula virtual", false, System.currentTimeMillis()),
            Tarea(3, "Hacer la compra", "Leche, pan y fruta", true, System.currentTimeMillis())
        )
        adapter.submitList(tareas)
    }

    private fun alternarCompletada(tarea: Tarea) {
        tareas = tareas.map {
            if (it.id == tarea.id) it.copy(completada = !it.completada) else it
        }
        adapter.submitList(tareas)
    }
}
