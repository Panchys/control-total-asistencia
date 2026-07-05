package com.larrain.francisca_larrain_20260703

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.larrain.francisca_larrain_20260703.entidades.Registro

class AdaptadorRegistros(
    private val context: Context,
    private val registros: ArrayList<Registro>
) : BaseAdapter() {

    override fun getCount(): Int = registros.size
    override fun getItem(position: Int): Any = registros[position]
    override fun getItemId(position: Int): Long = registros[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val vista = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.elementos_lista, parent, false)

        val registro = registros[position]
        vista.findViewById<TextView>(R.id.tvNombreCompleto).text =
            "${registro.nombre} ${registro.apellido}"
        vista.findViewById<TextView>(R.id.tvRut).text = "RUT: ${registro.rut}"

        val tvDetalle = vista.findViewById<TextView>(R.id.tvDetalle)
        tvDetalle.text = "${registro.tipoMarca} • ${registro.fecha} ${registro.hora}"

        val color = if (registro.tipoMarca == "ENTRADA")
            ContextCompat.getColor(context, R.color.verde_entrada)
        else
            ContextCompat.getColor(context, R.color.rojo_salida)
        tvDetalle.setTextColor(color)

        return vista
    }
}