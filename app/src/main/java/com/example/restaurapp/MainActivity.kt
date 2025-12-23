package com.example.restaurapp

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import com.example.restaurapp.modelo.CuentaMesa
import com.example.restaurapp.modelo.ItemMenu
import com.example.restaurapp.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var etCantidadPastel: EditText
    private lateinit var etCantidadCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var switchPropina: SwitchCompat
    private lateinit var tvMontoComida: TextView
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvTotalFinal: TextView

    private val cuentaMesa = CuentaMesa()
    private lateinit var itemPastel: ItemMesa
    private lateinit var itemCazuela: ItemMesa
    private val currencyFormat = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etCantidadPastel = findViewById(R.id.etCantidadPastel)
        etCantidadCazuela = findViewById(R.id.etCantidadCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        switchPropina = findViewById(R.id.switchPropina)
        tvMontoComida = findViewById(R.id.tvMontoComida)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvTotalFinal = findViewById(R.id.tvTotalFinal)

        val pastelMenu = ItemMenu("Pastel de Choclo", "12000")
        val cazuelaMenu = ItemMenu("Cazuela", "10000")

        itemPastel = ItemMesa(pastelMenu, 0)
        itemCazuela = ItemMesa(cazuelaMenu, 0)

        cuentaMesa.agregarItem(itemPastel)
        cuentaMesa.agregarItem(itemCazuela)


        etCantidadPastel.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                itemPastel.cantidad = cantidad
                actualizarUI()
            }
        })

        etCantidadCazuela.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                itemCazuela.cantidad = cantidad
                actualizarUI()
            }
        })

        switchPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarUI()
        }
    }

    private fun actualizarUI() {
        tvSubtotalPastel.text = currencyFormat.format(itemPastel.calcularSubtotal())
        tvSubtotalCazuela.text = currencyFormat.format(itemCazuela.calcularSubtotal())

        tvMontoComida.text = "Monto Comida: ${currencyFormat.format(cuentaMesa.calcularTotalSinPropina())}"
        tvMontoPropina.text = "Monto Propina: ${currencyFormat.format(cuentaMesa.calcularPropina())}"
        tvTotalFinal.text = "TOTAL FINAL: ${currencyFormat.format(cuentaMesa.calcularTotalConPropina())}"
    }
}
