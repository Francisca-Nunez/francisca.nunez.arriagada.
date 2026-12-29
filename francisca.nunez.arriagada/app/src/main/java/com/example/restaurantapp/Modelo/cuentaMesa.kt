package com.example.restaurantapp.Modelo

class cuentaMesa {
    val items: MutableList <ItemMesa> = mutableListOf()
    var AceptarPropina: Boolean = true

fun agregarItem(ItemMenu: ItemMenu, cantidad: Int) {
    val ItemMesa = ItemMesa(ItemMenu,  cantidad)
    items.add(ItemMesa)
}
fun agregarItem(ItemMesa: ItemMesa) {
    items.add(ItemMesa)
}

    fun CalcularTotalSinPropina(): Int {
        var total = 0

        for (Item in items)  {
            total = total + Item.CalcularSubtotal()
        }
        return total
    }

    fun calcularPropina(): Int {
        if (AceptarPropina) {
            return CalcularTotalSinPropina() / 10
        } else {
            return 0
        }
    }

    fun CalcularConPropina(): Int {
        return CalcularTotalSinPropina() + calcularPropina()
    }
}
