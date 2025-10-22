package com.example.boton_acumulado

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var sumaTotal = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar todos los botones
        val btn1: Button = findViewById(R.id.btn1)
        val btn2: Button = findViewById(R.id.btn2)
        val btn3: Button = findViewById(R.id.btn3)
        val btn4: Button = findViewById(R.id.btn4)
        val btn5: Button = findViewById(R.id.btn5)
        val btn6: Button = findViewById(R.id.btn6)
        val btn7: Button = findViewById(R.id.btn7)
        val btn8: Button = findViewById(R.id.btn8)
        val btn9: Button = findViewById(R.id.btn9)
        val btn10: Button = findViewById(R.id.btn10)
        val btn11: Button = findViewById(R.id.btn11)
        val btn12: Button = findViewById(R.id.btn12)

        btn1.setOnClickListener {
            sumaTotal += 1
            showToast("Suma actual: $sumaTotal")
        }

        btn2.setOnClickListener {
            sumaTotal += 2
            showToast("Suma actual: $sumaTotal")
        }

        btn3.setOnClickListener {
            sumaTotal += 3
            showToast("Suma actual: $sumaTotal")
        }

        btn4.setOnClickListener {
            sumaTotal += 4
            showToast("Suma actual: $sumaTotal")
        }

        btn5.setOnClickListener {
            sumaTotal += 5
            showToast("Suma actual: $sumaTotal")
        }

        btn6.setOnClickListener {
            sumaTotal += 6
            showToast("Suma actual: $sumaTotal")
        }

        btn7.setOnClickListener {
            sumaTotal += 7
            showToast("Suma actual: $sumaTotal")
        }

        btn8.setOnClickListener {
            sumaTotal += 8
            showToast("Suma actual: $sumaTotal")
        }

        btn9.setOnClickListener {
            sumaTotal += 9
            showToast("Suma actual: $sumaTotal")
        }

        btn10.setOnClickListener {
            sumaTotal += 10
            showToast("Suma actual: $sumaTotal")
        }

        btn11.setOnClickListener {
            sumaTotal += 11
            showToast("Suma actual: $sumaTotal")
        }

        btn12.setOnClickListener {
            sumaTotal += 12
            showToast("Suma actual: $sumaTotal")
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}