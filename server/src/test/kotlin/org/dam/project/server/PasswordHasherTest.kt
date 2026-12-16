package org.dam.project.server

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class PasswordHasherTest {
    @Test
    fun guardaHashEnLugarDeContrasena() {
        val hash = PasswordHasher.generar("miclave")
        assertNotEquals("miclave", hash)
        assertTrue(PasswordHasher.verificar("miclave", hash))
    }

    @Test
    fun rechazaHashInvalidoOContrasenaErronea() {
        assertFalse(PasswordHasher.verificar("incorrecta", PasswordHasher.generar("miclave")))
        assertFalse(PasswordHasher.verificar("miclave", "texto-plano"))
    }
}
