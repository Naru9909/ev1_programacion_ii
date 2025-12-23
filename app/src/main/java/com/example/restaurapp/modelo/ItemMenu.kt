package com.example.restaurapp.modelo

class ItemMenu(val nombre: String, val precio: String) {
    fun obtenerPrecioInt(): Int {
        val precioLimpio = precio.replace("[^0-9]".toRegex(), "")
        return if (precioLimpio.isNotEmpty()) precioLimpio.toInt() else 0
    }
}
