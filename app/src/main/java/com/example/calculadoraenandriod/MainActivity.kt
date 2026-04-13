package com.example.calculadoraenandriod

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {

    private lateinit var etNumero1: EditText
    private lateinit var etNumero2: EditText
    private lateinit var tvResultado: TextView
    private lateinit var tvHistorial: TextView
    private lateinit var tvContador: TextView

    private lateinit var btnSumar: Button
    private lateinit var btnRestar: Button
    private lateinit var btnMultiplicar: Button
    private lateinit var btnDividir: Button
    private lateinit var btnPorcentaje: Button
    private lateinit var btnExponencial: Button
    private lateinit var btnRaiz: Button
    private lateinit var btnIntercambiar: Button
    private lateinit var btnLimpiar: Button

    private var contadorOperaciones = 0

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNumero1 = findViewById(R.id.etNumero1)
        etNumero2 = findViewById(R.id.etNumero2)
        tvResultado = findViewById(R.id.tvResultado)
        tvHistorial = findViewById(R.id.tvHistorial)
        tvContador = findViewById(R.id.tvContador)

        btnSumar = findViewById(R.id.btnSumar)
        btnRestar = findViewById(R.id.btnRestar)
        btnMultiplicar = findViewById(R.id.btnMultiplicar)
        btnDividir = findViewById(R.id.btnDividir)
        btnPorcentaje = findViewById(R.id.btnPorcentaje)
        btnExponencial = findViewById(R.id.btnExponencial)
        btnRaiz = findViewById(R.id.btnRaiz)
        btnIntercambiar = findViewById(R.id.btnIntercambiar)
        btnLimpiar = findViewById(R.id.btnLimpiar)

        btnSumar.setOnClickListener { calcularOperacion("+") }
        btnRestar.setOnClickListener { calcularOperacion("-") }
        btnMultiplicar.setOnClickListener { calcularOperacion("*") }
        btnDividir.setOnClickListener { calcularOperacion("/") }
        btnPorcentaje.setOnClickListener { calcularOperacion("%") }
        btnExponencial.setOnClickListener { calcularOperacion("**") }
        btnRaiz.setOnClickListener { calcularOperacion("#") }

        btnIntercambiar.setOnClickListener {
            intercambiarValores()
        }

        btnLimpiar.setOnClickListener {
            reinicioCompleto()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun calcularOperacion(operacion: String) {
        if (operacion == "#") {
            val texto1 = etNumero1.text.toString()

            if (texto1.isEmpty()) {
                mostrarError("Error: complete el campo Número 1")
                return
            }

            val numero1 = texto1.toDoubleOrNull()

            if (numero1 == null) {
                mostrarError("Error: ingrese un valor numérico válido")
                return
            }

            if (numero1 < 0) {
                mostrarError("Error: no existen raíces de números negativos")
                return
            }

            val resultado = sqrt(numero1)
            val redondeado = redondear(resultado)

            tvResultado.text = "Resultado: $redondeado"
            cambiarColorResultado(operacion)

            val historial = "√$numero1 = $redondeado"
            tvHistorial.text = "Última operación: $historial"

            incrementarContador()
            return
        }

        val texto1 = etNumero1.text.toString()
        val texto2 = etNumero2.text.toString()

        if (texto1.isEmpty() || texto2.isEmpty()) {
            mostrarError("Error: complete ambos campos")
            return
        }

        val numero1 = texto1.toDoubleOrNull()
        val numero2 = texto2.toDoubleOrNull()

        if (numero1 == null || numero2 == null) {
            mostrarError("Error: ingrese valores numéricos válidos")
            return
        }

        val resultado = when (operacion) {
            "+" -> numero1 + numero2
            "-" -> numero1 - numero2
            "*" -> numero1 * numero2
            "/" -> {
                if (numero2 == 0.0) {
                    mostrarError("Error: no se puede dividir entre cero")
                    return
                }
                numero1 / numero2
            }
            "%" -> {
                // porcentaje del primer número respecto al segundo
                if (numero2 == 0.0) {
                    mostrarError("Error: no se puede calcular porcentaje respecto a cero")
                    return
                }
                (numero1 / numero2) * 100
            }
            "**" -> numero1.pow(numero2)
            else -> {
                mostrarError("Operación no válida")
                return
            }
        }

        val redondeado = redondear(resultado)

        tvResultado.text = if (operacion == "%") {
            "Resultado: $redondeado%"
        } else {
            "Resultado: $redondeado"
        }

        cambiarColorResultado(operacion)

        val historial = crearTextoHistorial(numero1, numero2, operacion, redondeado)
        tvHistorial.text = "Última operación: $historial"

        incrementarContador()
    }

    private fun redondear(valor: Double): Double {
        return String.format("%.2f", valor).toDouble()
    }

    @SuppressLint("SetTextI18n")
    private fun mostrarError(mensaje: String) {
        tvResultado.text = mensaje
        tvResultado.setTextColor(Color.RED)
    }

    private fun cambiarColorResultado(operacion: String) {
        val color = when (operacion) {
            "+" -> Color.parseColor("#2E7D32")   // verde
            "-" -> Color.parseColor("#C62828")   // rojo
            "*" -> Color.parseColor("#1565C0")   // azul
            "/" -> Color.parseColor("#6A1B9A")   // morado
            "%" -> Color.parseColor("#EF6C00")   // naranja
            "**" -> Color.parseColor("#00897B")  // verde agua
            "#" -> Color.parseColor("#5D4037")   // café
            else -> Color.BLACK
        }
        tvResultado.setTextColor(color)
    }

    private fun crearTextoHistorial(
        num1: Double,
        num2: Double,
        operacion: String,
        resultado: Double
    ): String {
        return when (operacion) {
            "+" -> "$num1 + $num2 = $resultado"
            "-" -> "$num1 - $num2 = $resultado"
            "*" -> "$num1 × $num2 = $resultado"
            "/" -> "$num1 ÷ $num2 = $resultado"
            "%" -> "$num1 es el $resultado% de $num2"
            "**" -> "$num1 ^ $num2 = $resultado"
            else -> "Operación no válida"
        }
    }

    private fun intercambiarValores() {
        val valor1 = etNumero1.text.toString()
        val valor2 = etNumero2.text.toString()

        etNumero1.setText(valor2)
        etNumero2.setText(valor1)
    }

    @SuppressLint("SetTextI18n")
    private fun incrementarContador() {
        contadorOperaciones++
        tvContador.text = "Operaciones realizadas: $contadorOperaciones"
    }

    @SuppressLint("SetTextI18n")
    private fun reinicioCompleto() {
        etNumero1.setText("")
        etNumero2.setText("")
        tvResultado.text = "Resultado:"
        tvResultado.setTextColor(Color.BLACK)
        tvHistorial.text = "Última operación:"
        contadorOperaciones = 0
        tvContador.text = "Operaciones realizadas: 0"
    }
}