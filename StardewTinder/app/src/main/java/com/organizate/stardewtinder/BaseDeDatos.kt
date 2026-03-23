package com.organizate.stardewtinder

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class BaseDeDatos (contexto: Context) : SQLiteOpenHelper(contexto, NOMBRE_BASE_DATOS,
    null, VERSION_BASE_DATOS){
    override fun onCreate(baseDeDatos: SQLiteDatabase) {
        val crearTabla = """
            CREATE TABLE $NOMBRE_TABLA (
                $COLUMNA_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMNA_NOMBRE TEXT,
                $COLUMNA_CORREO TEXT,
                $COLUMNA_CONTRA TEXT
            )
        """.trimIndent()
        baseDeDatos.execSQL(crearTabla)
    }

    override fun onUpgrade(baseDeDatos: SQLiteDatabase, versionVieja: Int, versionNueva: Int) {
        baseDeDatos.execSQL("DROP TABLE IF EXISTS $NOMBRE_TABLA")
        onCreate(baseDeDatos)
    }

    fun insertarUsuario(nombre : String, correo: String, contra: String): Boolean {
        val baseDeDatos = this.writableDatabase
        val valores = ContentValues ()

        valores.put(COLUMNA_NOMBRE, nombre)
        valores.put(COLUMNA_CORREO, correo)
        valores.put(COLUMNA_CONTRA, contra)

        val resultado = baseDeDatos.insert(NOMBRE_TABLA, null, valores)

        baseDeDatos.close()
        return resultado != -1L
    }

    //VALIDACIÓN PARA VERIFICAR QUE NO SE DUPLIQUE EL REGISTRO DEL CORREO
    fun correoExiste(correo: String): Boolean {
        val baseDeDatos = this.readableDatabase
        val query = "SELECT 1 FROM $NOMBRE_TABLA WHERE $COLUMNA_CORREO = ?"
        val cursor = baseDeDatos.rawQuery(query, arrayOf(correo))

        val existe = cursor.count > 0

        cursor.close()
        baseDeDatos.close()

        return existe
    }

    /*
    fun obtenerDatos(): List<String> {
        val lista = mutableListOf<String>()
        val selectQuery = "SELECT * FROM $NOMBRE_TABLA"
        val baseDeDatos = this.readableDatabase
        val cursor = baseDeDatos.rawQuery(selectQuery, null)
        if (cursor.moveToFirst()) {
            do {
                val nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMNA_NOMBRE))
                lista.add(nombre)
            } while (cursor.moveToNext())
        }
        cursor.close()
        baseDeDatos.close()
        return lista
    }*/

    companion object {
        private const val VERSION_BASE_DATOS = 1
        private const val NOMBRE_BASE_DATOS = "miBaseDeDatos.db"
        private const val NOMBRE_TABLA = "TablaNombres"
        private const val COLUMNA_ID = "id"
        private const val COLUMNA_NOMBRE = "nombre"
        private const val COLUMNA_CORREO = "correo"
        private const val COLUMNA_CONTRA = "contra"
    }

    //VERIFICAR SI EL USUARIO EXISTE
    fun verificarUsuario(correo: String, contra: String): Boolean {

        val baseDeDatos = this.readableDatabase

        val query = """
        SELECT 1 FROM $NOMBRE_TABLA
        WHERE $COLUMNA_CORREO = ?
        AND $COLUMNA_CONTRA = ?
    """.trimIndent()

        val cursor = baseDeDatos.rawQuery(query, arrayOf(correo, contra))

        val existe = cursor.count > 0

        cursor.close()
        baseDeDatos.close()

        return existe
    }

}