package com.example.restaurapp.modelo

class ItemMesa(val itemMenu: ItemMenu, var cantidad: Int) {
    fun calcularSubtotal(): Int {
        return itemMenu.obtenerPrecioInt() * cantidad
    }
}
