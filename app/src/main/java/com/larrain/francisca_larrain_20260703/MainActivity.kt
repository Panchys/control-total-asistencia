package com.larrain.francisca_larrain_20260703

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.larrain.francisca_larrain_20260703.database.BasededatosAsistencia

class MainActivity : AppCompatActivity() {

    private lateinit var lvRegistros: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        lvRegistros = findViewById(R.id.lvRegistros)

        findViewById<Button>(R.id.btnMarcar).setOnClickListener {
            startActivity(Intent(this, AgregarActivity::class.java))
        }

        findViewById<Button>(R.id.btnCompartir).setOnClickListener { compartirUltimaMarca() }

        cargarLista()
    }

    override fun onResume() {
        super.onResume()
        cargarLista()
    }

    private fun cargarLista() {
        val registros = BasededatosAsistencia(this).getRegistros()
        lvRegistros.adapter = AdaptadorRegistros(this, registros)
    }

    private fun compartirUltimaMarca() {
        val registros = BasededatosAsistencia(this).getRegistros()
        if (registros.isEmpty()) {
            Toast.makeText(this, "No hay registros para compartir", Toast.LENGTH_SHORT).show()
            return
        }
        val r = registros.first()
        val texto = "Asistencia -> RUT: ${r.rut} | Fecha: ${r.fecha} | Hora: ${r.hora} | Marca: ${r.tipoMarca}"

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, texto)
        }
        startActivity(Intent.createChooser(intent, "Compartir asistencia"))
    }
}