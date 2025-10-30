package com.example.mycafeteria.CafeteriaPresentador

import com.example.mycafeteria.CafeteriaContrato.DetailContrato
import com.example.mycafeteria.CafeteriaModelo.CafeteriaModelo
import com.example.mycafeteria.CafeteriaModelo.VariedadCafe

class DetailPresenter(private val vista: DetailContrato.Vista) : DetailContrato.Presentador {

    private val modelo = CafeteriaModelo()
    private var cafe: VariedadCafe? = null

    override fun cargarCafe(id: Int) {
        cafe = modelo.obtenerCafePorId(id)
        cafe?.let {
            vista.mostrarDetalles(it)
        }
    }

    override fun calcularTotal(cantidad: Int) {
        cafe?.let {
            if (cantidad > it.stock) {
                vista.mostrarError("Stock insuficiente. Máximo: ${it.stock}")
                vista.mostrarTotal("$0.00")
            } else {
                vista.ocultarError()
                val total = it.precio * cantidad
                vista.mostrarTotal(String.format("$%.2f", total))
            }
        }
    }
}