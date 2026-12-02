
package org.dam.project.data

data class UsuarioPrueba(val usuario: String, val password: String, val nombre: String, val apellidos: String)

object UsuariosPrueba{
    val lista = listOf(
        UsuarioPrueba(usuario = "admin", password= "1234", nombre = "Administrador", apellidos = ""),
        UsuarioPrueba(usuario = "camarero1", password = "1234", nombre = "Pepe", apellidos = "Lopez"),
        UsuarioPrueba(usuario = "camarero2", password = "1234", nombre = "Soralla", apellidos = "Lopez")
    )
}
