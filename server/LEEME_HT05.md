# HT-05 - Usuarios y roles en el servidor

El código original tiene consultas a `usuarios` (`id`, `nombre`, `password_hash`, `borrado_en`), pero el PNG del diseño de BD muestra una tabla `usuario` diferente.

Hay que acordar primero con el equipo qué esquema MySQL se está usando.

- Base de datos nueva y vacía: ejecutar `sql/01_instalacion_desde_cero.sql` sobre `appdb`.
- Tabla `usuarios` existente con las cuatro columnas anteriores: ejecutar `sql/02_adaptar_tabla_usuarios_existente.sql` una sola vez. No ejecutarlo si ya existe `rol_id` o la clave foránea. Hacer copia de seguridad antes.
- Si vuestro esquema es el del PNG, estos scripts no son una migración directa: necesitan adaptación al diseño definitivo.
- Crear en `roles` los nombres acordados por el equipo y vincular cada usuario mediante `usuarios.rol_id`. Un usuario sin rol no debe obtener permisos.

El endpoint real es `POST /api/login` (también se mantiene `/login` por compatibilidad). Recibe JSON `{"usuario":"...","password":"..."}`. Devuelve `ok`, `nombre`, `usuarioId` y `rol` en un login correcto. No devuelve el hash ni la contraseña. Responde `401` si falla la autenticación, `400` ante un JSON inválido y `503` si MySQL no está disponible. Si no se asignó rol al usuario, se rechaza el login.

Las pruebas automáticas están en `server/src/test`. Se ejecutan con `./gradlew :server:test` o `gradlew.bat :server:test` (Windows). Usan repositorios de prueba y no requieren una base de datos MySQL real. El comportamiento de MySQL real requiere integración con el esquema acordado.

Para ejecutar el servidor: `./gradlew :server:run` o en Windows `gradlew.bat :server:run`. Se requiere MySQL disponible y una tabla compatible.

La creación automática de usuarios de demostración está desactivada. No se crean cuentas con contraseñas conocidas al arrancar.

Credenciales MySQL: variables de entorno `PAYCRAFT_DB_URL`, `PAYCRAFT_DB_USER` y `PAYCRAFT_DB_PASSWORD`, con los valores originales de desarrollo como alternativa.

Las contraseñas de usuarios nuevos se convierten en hash BCrypt antes de guardarse. Nunca insertar contraseñas en texto plano directamente en MySQL.
