package org.dam.project


interface Platform {
    val name: String
}

expect fun getPlatform(): Platform