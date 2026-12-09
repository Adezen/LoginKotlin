package org.dam.project.server

import org.mindrot.jbcrypt.BCrypt

// DAO = "Data Access Object": la ÚNICA clase que escribe SQL sobre la tabla usuarios.
// El resto del programa le pide cosas y no sabe nada de SQL.
object UsuarioDao {

    // Busca un usuario por su nombre. Devuelve null si no existe (o está borrado).
    fun buscarPorNombre(nombre: String): Usuario? {
        BaseDeDatos.conectar().use { conexion ->
            // Los "?" se rellenan después. NUNCA pegues el texto del usuario
            // directamente en el SQL: así evitamos la "inyección SQL".
            val sql = "SELECT id, nombre, password_hash FROM usuarios " +
                      "WHERE nombre = ? AND borrado_en IS NULL"

            conexion.prepareStatement(sql).use { consulta ->
                consulta.setString(1, nombre)          // rellena el primer "?"
                val resultado = consulta.executeQuery() // ejecuta el SELECT

                // resultado.next() pasa a la siguiente fila; si no hay, devuelve false
                return if (resultado.next()) {
                    Usuario(
                        id = resultado.getInt("id"),
                        nombre = resultado.getString("nombre"),
                        passwordHash = resultado.getString("password_hash")
                    )
                } else {
                    null
                }
            }
        }
    }

    // Crea un usuario nuevo. La contraseña NO se guarda tal cual:
    // se guarda su "hash" (una versión cifrada que no se puede deshacer).
    fun crear(nombre: String, password: String) {
        val hash = BCrypt.hashpw(password, BCrypt.gensalt())

        BaseDeDatos.conectar().use { conexion ->
            val sql = "INSERT INTO usuarios (nombre, password_hash) VALUES (?, ?)"
            conexion.prepareStatement(sql).use { consulta ->
                consulta.setString(1, nombre)
                consulta.setString(2, hash)
                consulta.executeUpdate() // INSERT/UPDATE/DELETE usan executeUpdate
            }
        }
    }

    // Comprueba usuario y contraseña. Devuelve el usuario si son correctos, o null.
    fun comprobarLogin(nombre: String, password: String): Usuario? {
        val usuario = buscarPorNombre(nombre) ?: return null // no existe -> null

        // BCrypt compara la contraseña escrita con el hash guardado.
        // Si en la tabla no hay un hash válido (p. ej. alguien escribió "1234" a mano
        // desde Adminer), BCrypt lanza un error. En ese caso no dejamos entrar.
        val correcta = try {
            BCrypt.checkpw(password, usuario.passwordHash)
        } catch (e: IllegalArgumentException) {
            println("El usuario '$nombre' tiene una contraseña sin cifrar en la base de datos")
            false
        }
        return if (correcta) usuario else null
    }

    // Cuenta cuántos usuarios hay en la tabla
    fun contar(): Int {
        BaseDeDatos.conectar().use { conexion ->
            conexion.createStatement().use { consulta ->
                val resultado = consulta.executeQuery("SELECT COUNT(*) FROM usuarios")
                resultado.next()
                return resultado.getInt(1) // la primera (y única) columna
            }
        }
    }
}
