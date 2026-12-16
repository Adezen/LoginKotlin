package org.dam.project.server


object UsuarioDao : RepositorioUsuarios {
    override fun buscarPorNombre(nombre: String): Usuario? {
        BaseDeDatos.conectar().use { conexion ->
            val sql = """
                SELECT u.id, u.nombre, u.password_hash,
                       r.id AS rol_id, r.nombre AS rol_nombre
                FROM usuarios u
                LEFT JOIN roles r ON r.id = u.rol_id
                WHERE u.nombre = ? AND u.borrado_en IS NULL
            """.trimIndent()

            conexion.prepareStatement(sql).use { consulta ->
                consulta.setString(1, nombre)
                consulta.executeQuery().use { resultado ->
                    if (!resultado.next()) return null

                    val rolId = resultado.getInt("rol_id")
                    val rol = if (resultado.wasNull()) null else Rol(
                        id = rolId,
                        nombre = resultado.getString("rol_nombre")
                    )
                    return Usuario(
                        id = resultado.getInt("id"),
                        nombre = resultado.getString("nombre"),
                        passwordHash = resultado.getString("password_hash"),
                        rol = rol
                    )
                }
            }
        }
    }

    fun crear(nombre: String, password: String, rolId: Int? = null) {
        val hash = PasswordHasher.generar(password)

        BaseDeDatos.conectar().use { conexion ->
            val sql = "INSERT INTO usuarios (nombre, password_hash, rol_id) VALUES (?, ?, ?)"
            conexion.prepareStatement(sql).use { consulta ->
                consulta.setString(1, nombre)
                consulta.setString(2, hash)
                if (rolId == null) consulta.setNull(3, java.sql.Types.INTEGER)
                else consulta.setInt(3, rolId)
                consulta.executeUpdate()
            }
        }
    }

    fun comprobarLogin(nombre: String, password: String): Usuario? {
        val usuario = buscarPorNombre(nombre) ?: return null
        return if (PasswordHasher.verificar(password, usuario.passwordHash)) usuario else null
    }

    fun contar(): Int {
        BaseDeDatos.conectar().use { conexion ->
            conexion.createStatement().use { consulta ->
                consulta.executeQuery("SELECT COUNT(*) FROM usuarios").use { resultado ->
                    resultado.next()
                    return resultado.getInt(1)
                }
            }
        }
    }
}
