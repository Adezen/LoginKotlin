package org.dam.project.server

import java.sql.Connection
import java.sql.DriverManager

// Aquí guardamos los datos para conectarnos a MySQL.
// Son los mismos que pusimos al crear el contenedor de Docker "mysql-dev".
object BaseDeDatos {

    // Dirección de la base de datos:
    //   jdbc:mysql://  -> vamos a usar MySQL
    //   localhost:3306 -> está en este ordenador, puerto 3306
    //   appdb          -> nombre de la base de datos
    private const val URL = "jdbc:mysql://localhost:3306/appdb"

    private const val USUARIO = "dev"        // usuario de MySQL
    private const val PASSWORD = "devpass"   // contraseña de MySQL

    // Abre una conexión nueva con MySQL.
    // Hay que cerrarla al terminar: por eso la usaremos con ".use { }",
    // que la cierra sola.
    fun conectar(): Connection = DriverManager.getConnection(URL, USUARIO, PASSWORD)
}
