package com.example.restaurantapp.Modelo
class ItemMesa(
    var ItemMenu: ItemMenu,
    var cantidad: Int)
 {
    fun CalcularSubtotal(): Int {
        return ItemMenu.precio.toInt() * cantidad
    }
}
