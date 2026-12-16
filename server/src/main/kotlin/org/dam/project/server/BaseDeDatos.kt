package org.dam.project.server

import java.sql.Connection
import java.sql.DriverManager

object BaseDeDatos {
    private val url: String
        get() = System.getenv("PAYCRAFT_DB_URL") ?: "jdbc:mysql://localhost:3306/appdb"
    private val usuario: String
        get() = System.getenv("PAYCRAFT_DB_USER") ?: "dev"
    private val password: String
        get() = System.getenv("PAYCRAFT_DB_PASSWORD") ?: "devpass"

    fun conectar(): Connection = DriverManager.getConnection(url, usuario, password)
}
