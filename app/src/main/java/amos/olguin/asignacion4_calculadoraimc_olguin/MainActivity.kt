
package amos.olguin.asignacion4_calculadoraimc_olguin

import android.os.Bundle
import android.text.InputFilter
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    var input = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val pesoEditText: EditText = findViewById(R.id.editTextPeso)
        val alturaEditText: EditText = findViewById(R.id.editTextAltura)
        val calcular: Button = findViewById(R.id.buttonCalcular)
        val imc: TextView = findViewById(R.id.IMC)
        val rango: TextView = findViewById(R.id.range)

        val filtroAltura = InputFilter { source, start, end, dest, dstart, dend ->
            val nuevoTexto = dest.toString().substring(0, dstart) +
                    source.subSequence(start, end) +
                    dest.toString().substring(dend)

            val regex = Regex("^\\d{0,1}(\\.\\d{0,2})?\$")

            if (nuevoTexto.matches(regex)) null else ""
        }

        alturaEditText.filters = arrayOf(filtroAltura)

        val filtroPeso = InputFilter { source, start, end, dest, dstart, dend ->
            val nuevoTexto = dest.toString().substring(0, dstart) +
                    source.subSequence(start, end) +
                    dest.toString().substring(dend)

            val regex = Regex("^\\d{0,3}(\\.\\d{0,1})?\$")

            if (nuevoTexto.matches(regex)) null else ""
        }

        pesoEditText.filters = arrayOf(filtroPeso)

        calcular.setOnClickListener{

            if(input){

                calcular.text = "Calcular"
                pesoEditText.isEnabled = true
                alturaEditText.isEnabled = true
                alturaEditText.text.clear()
                pesoEditText.text.clear()
                imc.visibility = View.INVISIBLE
                rango.visibility = View.INVISIBLE
                input = false


            }else {
                if (pesoEditText.text.toString().isNotEmpty() && alturaEditText.text.toString()
                        .isNotEmpty()
                ) {

                    var peso = pesoEditText.text.toString().toDouble()
                    var altura = alturaEditText.text.toString().toDouble()

                    var imcText = calcularImc(peso, altura)

                    var datos = calcularRango(imcText)


                    rango.text = datos.get(0)
                    imc.text = String.format("%.5f", imcText.toString().toDouble())
                    val idColor = resources.getIdentifier(datos.get(1), "color", packageName)
                    rango.setBackgroundColor(ContextCompat.getColor(this, idColor))
                    calcular.text = "Recalcular"
                    pesoEditText.isEnabled = false
                    alturaEditText.isEnabled = false
                    imc.visibility = View.VISIBLE
                    rango.visibility = View.VISIBLE
                    input = true

                }
            }

        }



    }

    fun calcularImc(peso: Double, altura: Double): Double{

        var imc = 0.0
        imc = altura*altura

        return peso/imc

    }

    fun calcularRango(imc: Double): List<String> {

        var rango = ""
        var color = ""

        when{

            imc < 18.5 -> {
                rango = "Bajo peso"
                color = "greenish"}
            imc in 18.5..24.9 -> {
                rango = "Normal"
                color = "green"
            }
            imc in 25.0..29.9 -> {
                rango = "Sobrepeso"
                color = "yellow"
            }
            imc in 30.0..34.9 -> {
                rango = "Obecidad grado 1"
                color = "orange"
            }
            imc in 35.0..39.9 -> {
                rango = "Obesidad grado 2"
                color = "red"
            }
            imc > 40 -> {
                rango = "Obesidad grado 3"
                color = "brown"
            }
            else -> {
                rango = "Valor invalido"
                color = ""
            }

        }

        return listOf(rango, color)

    }
}