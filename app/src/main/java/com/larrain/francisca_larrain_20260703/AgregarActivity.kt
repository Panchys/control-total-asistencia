package com.larrain.francisca_larrain_20260703

import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.larrain.francisca_larrain_20260703.database.BasededatosAsistencia
import com.larrain.francisca_larrain_20260703.entidades.Registro
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AgregarActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar)

        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        btnGuardar.setOnClickListener { registrar() }
    }

    private fun registrar() {
        val rut = findViewById<TextInputEditText>(R.id.etRut).text.toString().trim()
        val nombre = findViewById<TextInputEditText>(R.id.etNombre).text.toString().trim()
        val apellido = findViewById<TextInputEditText>(R.id.etApellido).text.toString().trim()
        val tipo = if (findViewById<RadioButton>(R.id.rbEntrada).isChecked) "ENTRADA" else "SALIDA"

        if (rut.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
            Toast.makeText(this, "Debe completar todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val ahora = Date()
        val fecha = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(ahora)
        val hora = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(ahora)

        val registro = Registro(0, rut, nombre, apellido, fecha, hora, tipo)
        val id = BasededatosAsistencia(this).insertar(registro)

        if (id > 0) {
            Toast.makeText(
                this,
                "Marca de asistencia ($tipo) guardada correctamente",
                Toast.LENGTH_LONG
            ).show()
            finish()
        } else {
            Toast.makeText(this, "Error al guardar la marca", Toast.LENGTH_SHORT).show()
        }
    }
}