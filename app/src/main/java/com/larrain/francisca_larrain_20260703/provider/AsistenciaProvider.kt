package com.larrain.francisca_larrain_20260703.provider

import android.content.ContentProvider
import android.content.ContentUris
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.net.Uri
import com.larrain.francisca_larrain_20260703.database.BasededatosHelper

class AsistenciaProvider : ContentProvider() {

    companion object {
        private const val ASISTENCIAS = 1
        private const val ASISTENCIA_ID = 2

        private val uriMatcher = UriMatcher(UriMatcher.NO_MATCH).apply {
            addURI(AsistenciaContract.AUTHORITY, AsistenciaContract.PATH_ASISTENCIA, ASISTENCIAS)
            addURI(AsistenciaContract.AUTHORITY, "${AsistenciaContract.PATH_ASISTENCIA}/#", ASISTENCIA_ID)
        }
    }

    private lateinit var helper: BasededatosHelper

    override fun onCreate(): Boolean {
        helper = BasededatosHelper(context!!)
        return true
    }

    override fun query(
        uri: Uri, projection: Array<String>?, selection: String?,
        selectionArgs: Array<String>?, sortOrder: String?
    ): Cursor {
        val db = helper.readableDatabase
        val columnas = projection ?: arrayOf(
            AsistenciaContract.COL_ID,
            AsistenciaContract.COL_RUT,
            AsistenciaContract.COL_FECHA,
            AsistenciaContract.COL_HORA,
            AsistenciaContract.COL_TIPO
        )
        val cursor = when (uriMatcher.match(uri)) {
            ASISTENCIAS -> db.query(
                BasededatosHelper.TABLA_ASISTENCIA, columnas,
                selection, selectionArgs, null, null, sortOrder
            )
            ASISTENCIA_ID -> db.query(
                BasededatosHelper.TABLA_ASISTENCIA, columnas,
                "${BasededatosHelper.COL_ID} = ?",
                arrayOf(uri.lastPathSegment), null, null, sortOrder
            )
            else -> throw IllegalArgumentException("URI desconocida: $uri")
        }
        cursor.setNotificationUri(context!!.contentResolver, uri)
        return cursor
    }

    override fun insert(uri: Uri, values: ContentValues?): Uri {
        val db = helper.writableDatabase
        val id = db.insert(BasededatosHelper.TABLA_ASISTENCIA, null, values)
        context!!.contentResolver.notifyChange(uri, null)
        return ContentUris.withAppendedId(AsistenciaContract.CONTENT_URI, id)
    }

    override fun update(
        uri: Uri, values: ContentValues?, selection: String?, selectionArgs: Array<String>?
    ): Int {
        val db = helper.writableDatabase
        val filas = db.update(BasededatosHelper.TABLA_ASISTENCIA, values, selection, selectionArgs)
        context!!.contentResolver.notifyChange(uri, null)
        return filas
    }

    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<String>?): Int {
        val db = helper.writableDatabase
        val filas = db.delete(BasededatosHelper.TABLA_ASISTENCIA, selection, selectionArgs)
        context!!.contentResolver.notifyChange(uri, null)
        return filas
    }

    override fun getType(uri: Uri): String = when (uriMatcher.match(uri)) {
        ASISTENCIAS -> AsistenciaContract.MIME_TYPE_DIR
        ASISTENCIA_ID -> AsistenciaContract.MIME_TYPE_ITEM
        else -> throw IllegalArgumentException("URI desconocida: $uri")
    }
}