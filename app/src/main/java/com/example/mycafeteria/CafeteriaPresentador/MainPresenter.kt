package com.example.mycafeteria.CafeteriaPresentador

import com.example.mycafeteria.CafeteriaContrato.MainContrato
import com.example.mycafeteria.CafeteriaModelo.CafeteriaModelo
import com.example.mycafeteria.CafeteriaModelo.VariedadCafe

class MainPresenter(private val vista: MainContrato.Vista) : MainContrato.Presentador {

    private val modelo = CafeteriaModelo()
    private var listaCafes = emptyList<VariedadCafe>()

    override fun cargarCafes() {
        listaCafes = modelo.obtenerVariedadesDeCafe()
        val nombres = listaCafes.map { it.nombre }
        vista.mostrarCafes(nombres)
    }

    override fun onVerDetallesSeleccionado(posicion: Int) {
        if (posicion in listaCafes.indices) {
            val cafeSeleccionado = listaCafes[posicion]
            vista.navegarADetalles(cafeSeleccionado.id)
        }
    }
}