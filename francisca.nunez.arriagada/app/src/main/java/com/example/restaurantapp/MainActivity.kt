package com.example.restaurantapp

import android.icu.text.NumberFormat
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.widget.SwitchCompat
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale


import com.example.restaurantapp.Modelo.ItemMenu
import com.example.restaurantapp.Modelo.ItemMesa
import com.example.restaurantapp.Modelo.cuentaMesa

class MainActivity : AppCompatActivity() {

    private lateinit var edtCantidadPastel: EditText
    private lateinit var edtCantidadCazuela: EditText

    private lateinit var txtTotalSinPropina: TextView
    private lateinit var txtTotalPropina: TextView
    private lateinit var txtTotal: TextView

    private lateinit var switchPropina: SwitchCompat

    private lateinit var cuenta: cuentaMesa

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // se vincular componentes
        edtCantidadPastel = findViewById(R.id.edtCantidadPastel)
        edtCantidadCazuela = findViewById(R.id.edtcantidadcazuela)

        txtTotalSinPropina = findViewById(R.id.txtTotalSinPropina)
        txtTotalPropina = findViewById(R.id.txtTotalPropina)
        txtTotal = findViewById(R.id.txtTotal)

        switchPropina = findViewById(R.id.switchPropina)

        // se crear los productos
        val pastel = ItemMenu("Pastel de Choclo", "12000")
        val cazuela = ItemMenu("Cazuela", "10000")

        // se crear cuenta mesa
        cuenta = cuentaMesa()

        cuenta.agregarItem(pastel, 0)
        cuenta.agregarItem(cazuela, 0)

        // cambios en cantidad de pastel
        edtCantidadPastel.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                cuenta.items[0].cantidad = cantidad
                ActualizaCuenta()
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // cambios en cantidad de cazuela
        edtCantidadCazuela.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                cuenta.items[1].cantidad = cantidad
                ActualizaCuenta()
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        switchPropina.setOnCheckedChangeListener { _, isChecked ->
            cuenta.AceptarPropina = isChecked
            ActualizaCuenta()
        }
        ActualizaCuenta()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        ActualizaCuenta()
    }

    private fun ActualizaCuenta() {

        val comida = cuenta.CalcularTotalSinPropina()
        val propina = cuenta.calcularPropina()
        val total = cuenta.CalcularConPropina()
        val formato = NumberFormat.getNumberInstance(Locale("es","CL"))

        txtTotalSinPropina.text = "Comida: $${formato.format(comida)}"
        txtTotalPropina.text = "Propina: $${formato.format(propina)}"
        txtTotal.text = "Total: $${formato.format(total)}"
    }
}
