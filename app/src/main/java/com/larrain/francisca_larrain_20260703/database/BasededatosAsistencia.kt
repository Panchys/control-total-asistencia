package com.larrain.francisca_larrain_20260703.database

import android.content.ContentValues
import android.content.Context
import com.larrain.francisca_larrain_20260703.entidades.Registro

class BasededatosAsistencia(private val context: Context) {

    private val helper = BasededatosHelper(context)

    fun insertar(registro: Registro): Long {
        val db = helper.writableDatabase
        val valores = ContentValues().apply {
            put(BasededatosHelper.COL_RUT, registro.rut)
            put(BasededatosHelper.COL_NOMBRE, registro.nombre)
            put(BasededatosHelper.COL_APELLIDO, registro.apellido)
            put(BasededatosHelper.COL_FECHA, registro.fecha)
            put(BasededatosHelper.COL_HORA, registro.hora)
            put(BasededatosHelper.COL_TIPO, registro.tipoMarca)
        }
        val id = db.insert(BasededatosHelper.TABLA_ASISTENCIA, null, valores)
        db.close()
        return id
    }

    fun getRegistros(): ArrayList<Registro> {
        val lista = ArrayList<Registro>()
        val db = helper.readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM ${BasededatosHelper.TABLA_ASISTENCIA} ORDER BY ${BasededatosHelper.COL_ID} DESC",
            null
        )
        if (cursor.moveToFirst()) {
            do {
                lista.add(
                    Registro(
                        id = cursor.getInt(0),
                        rut = cursor.getString(1),
                        nombre = cursor.getString(2),
                        apellido = cursor.getString(3),
                        fecha = cursor.getString(4),
                        hora = cursor.getString(5),
                        tipoMarca = cursor.getString(6)
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return lista
    }
}