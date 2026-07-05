package com.larrain.francisca_larrain_20260703.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class BasededatosHelper(
    context: Context,
    nombre: String? = NOMBRE_BD,
    factory: SQLiteDatabase.CursorFactory? = null,
    version: Int = VERSION_BD
) : SQLiteOpenHelper(context, nombre, factory, version) {

    companion object {
        const val NOMBRE_BD = "asistencia.db"
        const val VERSION_BD = 1
        const val TABLA_ASISTENCIA = "t_asistencia"
        const val COL_ID = "id"
        const val COL_RUT = "rut"
        const val COL_NOMBRE = "nombre"
        const val COL_APELLIDO = "apellido"
        const val COL_FECHA = "fecha"
        const val COL_HORA = "hora"
        const val COL_TIPO = "tipo_marca"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE $TABLA_ASISTENCIA (" +
                    "$COL_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "$COL_RUT TEXT NOT NULL, " +
                    "$COL_NOMBRE TEXT NOT NULL, " +
                    "$COL_APELLIDO TEXT NOT NULL, " +
                    "$COL_FECHA TEXT NOT NULL, " +
                    "$COL_HORA TEXT NOT NULL, " +
                    "$COL_TIPO TEXT NOT NULL)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLA_ASISTENCIA")
        onCreate(db)
    }
}