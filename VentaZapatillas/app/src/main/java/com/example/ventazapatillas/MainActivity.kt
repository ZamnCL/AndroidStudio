// Asegúrate de que este sea el nombre de tu paquete
package com.example.ventazapatillas

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
// Esta es la importación clave para que ViewBinding funcione
import com.example.ventazapatillas.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Variable para acceder a todos los componentes del layout (botones, textos, etc.)
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Prepara el binding para poder usarlo
        binding = ActivityMainBinding.inflate(layoutInflater)
        // Conecta este archivo de código con su archivo de diseño (activity_main.xml)
        setContentView(binding.root)

        // Llama a las funciones para configurar la pantalla
        configurarSpinnerTallas()
        configurarListeners()
    }

    // Función para llenar el menú desplegable (Spinner) con las tallas
    private fun configurarSpinnerTallas() {
        val tallas = arrayOf("Seleccione una talla", "Entre 22 cm a 25 cm", "Entre 25.5 cm a 27 cm", "Entre 27.5 cm a 29.5 cm")
        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, tallas)
        binding.spinnerTallas.adapter = adaptador
    }

    // Función para manejar todos los eventos (clics en botones, cambios de selección)
    private fun configurarListeners() {
        // Evento que se activa cuando cambia la selección de entrega
        binding.rgEntrega.setOnCheckedChangeListener { _, idSeleccionado ->
            if (idSeleccionado == R.id.rbDespacho) {
                // Si elige "Entrega", muestra los campos para la dirección y el teléfono
                binding.etDireccion.visibility = View.VISIBLE
                binding.etTelefono.visibility = View.VISIBLE
            } else {
                // Si elige "Retiro", los oculta
                binding.etDireccion.visibility = View.GONE
                binding.etTelefono.visibility = View.GONE
            }
        }

        // Evento que se activa al hacer clic en el botón "Comprar"
        binding.btnComprar.setOnClickListener {
            if (validarCampos()) {
                // Si todos los campos son válidos, calcula y pasa a la siguiente pantalla
                calcularYEnviarDatos()
            }
        }
    }

    // Función para verificar que el usuario ha llenado toda la información necesaria
    private fun validarCampos(): Boolean {
        if (binding.rgColors.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Debe seleccionar un color", Toast.LENGTH_SHORT).show()
            return false
        }
        if (binding.spinnerTallas.selectedItemPosition == 0) {
            Toast.makeText(this, "Debe seleccionar una talla", Toast.LENGTH_SHORT).show()
            return false
        }
        if (binding.rgEntrega.checkedRadioButtonId == R.id.rbDespacho) {
            if (binding.etDireccion.text.isEmpty() || binding.etTelefono.text.isEmpty()) {
                Toast.makeText(this, "Debe ingresar dirección y teléfono para el despacho", Toast.LENGTH_SHORT).show()
                return false
            }
        }
        return true // Si todas las validaciones pasan, devuelve verdadero
    }

    // Función que hace todos los cálculos y prepara los datos para la siguiente pantalla
    private fun calcularYEnviarDatos() {
        val precioBase = 20000

        // Obtiene el texto del color seleccionado
        val colorTexto = when (binding.rgColors.checkedRadioButtonId) {
            R.id.rbBlanco -> "Blanco"
            R.id.rbNegro -> "Negro"
            R.id.rbRojo -> "Rojo"
            else -> ""
        }
        // Obtiene la posición de la talla seleccionada (1, 2, o 3)
        val indiceTalla = binding.spinnerTallas.selectedItemPosition

        // Calcula el recargo según la talla y el color
        val recargo = when (indiceTalla) {
            1 -> when (colorTexto) { // Talla 1
                "Blanco" -> 5000
                "Negro" -> 9000
                "Rojo" -> 10000
                else -> 0
            }
            2 -> when (colorTexto) { // Talla 2
                "Blanco" -> 4000
                "Negro" -> 13000
                "Rojo" -> 16000
                else -> 0
            }
            3 -> when (colorTexto) { // Talla 3
                "Blanco" -> 0
                "Negro" -> 17000
                "Rojo" -> 0
                else -> 0
            }
            else -> 0
        }

        // Calcula el costo de la entrega
        var costoEntrega = 0
        var datosEntrega = "Retiro en domicilio"
        if (binding.rgEntrega.checkedRadioButtonId == R.id.rbDespacho) {
            costoEntrega = 5000
            datosEntrega = "Dirección: ${binding.etDireccion.text}\nTeléfono: ${binding.etTelefono.text}"
        }

        // Calcula los totales finales
        val precioFinalZapatilla = precioBase + recargo
        val totalAPagar = precioFinalZapatilla + costoEntrega

        // Prepara el "paquete" (Intent) para enviar los datos a la otra pantalla
        val intent = Intent(this, ResultsActivity::class.java).apply {
            putExtra("COLOR", colorTexto)
            putExtra("TALLA", binding.spinnerTallas.selectedItem.toString())
            val detallePrecio = "Precio base: $$precioBase\nRecargo: $$recargo\nSubtotal: $$precioFinalZapatilla"
            putExtra("PRECIO_ZAPATILLA_DETALLE", detallePrecio)
            putExtra("VALOR_ENTREGA", "$$costoEntrega")
            putExtra("DATOS_ENTREGA", datosEntrega)
            putExtra("TOTAL", "$$totalAPagar")
        }
        // Inicia la nueva pantalla y envía el paquete de datos
        startActivity(intent)
    }
}