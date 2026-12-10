package mx.etharyx.lsm.domain

/**
 * Estado de validación de un elemento de contenido educativo.
 * Solo el contenido validado por personas especializadas, incluidas personas usuarias de LSM, es mostrable.
 */
enum class EstadoValidacion {
    PENDIENTE,
    VALIDADO,
}

fun EstadoValidacion.esMostrable(): Boolean = this == EstadoValidacion.VALIDADO
