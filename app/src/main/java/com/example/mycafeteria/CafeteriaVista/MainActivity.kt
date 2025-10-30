package com.example.mycafeteria.CafeteriaVista

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mycafeteria.CafeteriaContrato.MainContrato
import com.example.mycafeteria.CafeteriaPresentador.MainPresenter
import com.example.mycafeteria.R

class MainActivity : AppCompatActivity(), MainContrato.Vista {
    private lateinit var spnCafes: Spinner
    private lateinit var btnVerDetalles: Button
    private lateinit var presentador: MainContrato.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        spnCafes = findViewById(R.id.spnVariedadCafe)
        btnVerDetalles = findViewById(R.id.btnVerDetalles)

        presentador = MainPresenter(this)
        presentador.cargarCafes()

        btnVerDetalles.setOnClickListener {
            presentador.onVerDetallesSeleccionado(spnCafes.selectedItemPosition)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun mostrarCafes(nombres: List<String>) {
        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnCafes.adapter = adaptador
    }

    override fun navegarADetalles(idCafe: Int) {
        val intent = Intent(this, DetailView::class.java)
        intent.putExtra("ID_CAFE", idCafe)
        startActivity(intent)
    }
}