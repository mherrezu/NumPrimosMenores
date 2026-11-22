package com.example.numprimosmenores

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {

    // 1. Declaramos las variables que se inicializarán más tarde
    private lateinit var numIntroducido: EditText
    private lateinit var calcularBton: Button
    private lateinit var resText: TextView

    // 2. Función para abrir/generar la pantalla y lo que incluya
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main) // Carga el diseño XML

        // Inicializar las vistas. findViewById busca y conecta cada elemento XML con la variable
        numIntroducido = findViewById(R.id.txtNumero)
        calcularBton = findViewById(R.id.btnGenerar)
        resText = findViewById(R.id.lblResultado)

        // Configuramos el listener del botón y funcionalidades
        calcularBton.setOnClickListener {
            generarPrimos()
        }
    }

    // 3. Función con la lógica principal para recibir el número del usuario y
    // para mostrtar por pantalla los números primos correspondientes
    private fun generarPrimos() {
        // Recogemos el número introducido y lo convertimos en String
        val inputText = numIntroducido.text.toString()

        // Validamos que el campo no esté vacío
        if (inputText.isEmpty()) {
            resText.text = "Por favor, introduce un número"
            return
        }

        // Validamos que sea un número válido y positivo
        val numero = inputText.toIntOrNull()
        if (numero == null || numero <= 0) {
            resText.text = "\"$inputText\" no es un número entero válido"
            return
        }

        // Generamos los números primos llamando a la función extraerPrimos
        val primos = extraerPrimos(numero)

        // Mostrar el resultado una vez tenemos los números primos menores
        if (primos.isEmpty()) {
            resText.text = "No hay números primos menores que $numero"
        } else if (primos.size == 1){
            resText.text = "El número primo más pequeño que $numero son: ${primos.joinToString(", ")}"
        } else {
            resText.text = "Los números primos más pequeños que $numero son: ${primos.joinToString(", ")}"
        }
    }

    // Función que crea y devuelve la lista de los números primos menores que el dado
    private fun extraerPrimos(limite: Int):  List<Int> {
        // Si el número dado es menor de 2 devolvemos lista vacía ya que 0 y 1 no se consideran primos
        if (limite <= 2) return emptyList()

        // Inicializamos la variable lista de primos
        val primos = mutableListOf<Int>()

        // Recorremos los números enteros uno por uno hasta el limite (until excluye el límite superior)
        for (numero in 2 until limite) {
            // Comprobamos uno a uno si es primo. Si lo es, se añade a la lista
            if (esPrimo(numero)) {
                primos.add(numero)
            }
        }

        return primos
    }

    // Función para la comprobación de si el número es primo o no
    private fun esPrimo(numero: Int): Boolean {
        if (numero < 2) return false
        if (numero == 2) return true
        if (numero % 2 == 0) return false

        // Calculamos la raíz cuadrada con sqrt(), que solo acepta Double y luego lo casteamos a Int
        val raiz = sqrt(numero.toDouble()).toInt()

        // Sacamos los primos desde el 3 (primer número impar después del 2) hasta la raíz cuadrada
        // En este bucle analizamos solo los impares, saltando de 2 en 2 con 'step 2'
        for (i in 3..raiz step 2) {
            // Si alguna división es exacta no es primo y no hace falta seguir
            if (numero % i == 0) return false
        }

        return true
    }
}