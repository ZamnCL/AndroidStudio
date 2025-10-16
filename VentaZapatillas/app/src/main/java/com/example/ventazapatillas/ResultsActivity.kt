// Asegúrate de que este sea el nombre de tu paquete
package com.example.ventazapatillas

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
// Importación para ViewBinding
import com.example.ventazapatillas.databinding.ActivityResultsBinding

class ResultsActivity : AppCompatActivity() {

    // Variable para acceder a los componentes del layout de esta pantalla
    private lateinit var binding: ActivityResultsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Prepara el binding y conecta con el diseño (activity_results.xml)
        binding = ActivityResultsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Llama a la función para recibir y mostrar los datos
        mostrarResultados()

        // Configura el evento de clic para el botón "Volver"
        binding.btnVolver.setOnClickListener {
            // Cierra esta pantalla y regresa a la anterior (MainActivity)
            finish()
        }
    }

    // Función que recupera los datos del Intent y los pone en los TextViews
    private fun mostrarResultados() {
        // Recupera el paquete de datos que envió la MainActivity
        val extras = intent.extras
        if (extras != null) {
            // Obtiene cada dato usando su clave
            val color = extras.getString("COLOR")
            val talla = extras.getString("TALLA")
            val detallePrecio = extras.getString("PRECIO_ZAPATILLA_DETALLE")
            val valorEntrega = extras.getString("VALOR_ENTREGA")
            val datosEntrega = extras.getString("DATOS_ENTREGA")
            val total = extras.getString("TOTAL")

            // Asigna los datos a los componentes de texto (TextViews)
            binding.tvColor.text = "Color de la zapatilla: $color"
            binding.tvTalla.text = "Talla: $talla"
            binding.tvPrecioZapatilla.text = "Detalle zapatilla:\n$detallePrecio"
            binding.tvValorEntrega.text = "Valor de entrega: $valorEntrega"
            binding.tvDatosEntrega.text = "Datos de entrega:\n$datosEntrega"
            binding.tvTotal.text = "Total a pagar: $total"
        }
    }
}