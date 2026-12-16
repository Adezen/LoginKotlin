package org.dam.project.server

interface RepositorioUsuarios {
    fun buscarPorNombre(nombre: String): Usuario?
}
