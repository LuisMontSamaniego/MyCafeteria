package com.example.mycafeteria.CafeteriaContrato

import com.example.mycafeteria.CafeteriaModelo.VariedadCafe

interface DetailContrato {
    interface Vista {
        fun mostrarDetalles(cafe: VariedadCafe)
        fun mostrarTotal(total: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }

    interface Presentador {
        fun cargarCafe(id: Int)
        fun calcularTotal(cantidad: Int)
    }
}