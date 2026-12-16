// Módulo "server": un programa Kotlin normal (JVM) que arranca un servidor web con Ktor.
plugins {
    alias(libs.plugins.kotlinJvm)            // Kotlin para la JVM
    alias(libs.plugins.kotlinSerialization)  // convierte objetos Kotlin <-> JSON
    application                              // permite ejecutarlo con: gradlew :server:run
}

dependencies {
    implementation(libs.ktor.server.core)                // el núcleo de Ktor
    implementation(libs.ktor.server.netty)               // el "motor" que escucha en un puerto
    implementation(libs.ktor.server.content.negotiation) // para recibir/enviar JSON
    implementation(libs.ktor.serialization.kotlinx.json) // el traductor JSON
    implementation(libs.mysql.connector)                 // driver para hablar con MySQL
    implementation(libs.jbcrypt)                         // para cifrar contraseñas (hash)
    implementation(libs.logback.classic)                 // muestra los mensajes (logs) en consola
    testImplementation(libs.kotlin.testJunit)
    testImplementation(libs.junit)
    testImplementation(libs.ktor.server.test.host)
}

// Cuál es la función main que hay que ejecutar
application {
    mainClass = "org.dam.project.server.ApplicationKt"
}
