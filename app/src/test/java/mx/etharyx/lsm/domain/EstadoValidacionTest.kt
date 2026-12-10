package mx.etharyx.lsm.domain

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EstadoValidacionTest {
    @Test
    fun contenidoValidadoEsMostrable() {
        assertTrue(EstadoValidacion.VALIDADO.esMostrable())
    }

    @Test
    fun contenidoPendienteNoEsMostrable() {
        assertFalse(EstadoValidacion.PENDIENTE.esMostrable())
    }
}
