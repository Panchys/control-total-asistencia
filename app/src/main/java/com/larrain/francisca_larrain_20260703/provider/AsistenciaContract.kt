package com.larrain.francisca_larrain_20260703.provider

import android.net.Uri

object AsistenciaContract {
    const val AUTHORITY = "com.larrain.francisca_larrain_20260703.provider"
    const val PATH_ASISTENCIA = "t_asistencia"

    val CONTENT_URI: Uri = Uri.parse("content://$AUTHORITY/$PATH_ASISTENCIA")

    const val MIME_TYPE_DIR = "vnd.android.cursor.dir/vnd.$AUTHORITY.$PATH_ASISTENCIA"
    const val MIME_TYPE_ITEM = "vnd.android.cursor.item/vnd.$AUTHORITY.$PATH_ASISTENCIA"

    const val COL_ID = "id"
    const val COL_RUT = "rut"
    const val COL_FECHA = "fecha"
    const val COL_HORA = "hora"
    const val COL_TIPO = "tipo_marca"
}