package org.dam.project.server

import org.mindrot.jbcrypt.BCrypt

object PasswordHasher {
    fun generar(password: String): String {
        require(password.isNotBlank())
        return BCrypt.hashpw(password, BCrypt.gensalt(12))
    }

    fun verificar(password: String, passwordHash: String): Boolean {
        if (password.isEmpty()) return false
        return try {
            BCrypt.checkpw(password, passwordHash)
        } catch (_: IllegalArgumentException) {
            false
        }
    }
}
