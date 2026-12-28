package co.edu.konradlorenz.gimnasio;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.sql.Connection;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ReservaServicioTest {

    // Números de los datos de prueba, con nombre para que se entiendan
    private static final int LAURA = 1, ANDRES = 2, SOFIA = 3, MATEO = 4;
    private static final int SPINNING = 1, YOGA = 2, BOXEO = 3;

    private Connection conexion;
    private ReservaServicio servicio;

    @BeforeEach // Cada prueba empieza con una base nueva
    void abrir() throws Exception {
        conexion = BaseDatos.crear("gimnasio.sql", "datos_gimnasio.sql");
        servicio = new ReservaServicio(conexion);
    }

    @AfterEach
    void cerrar() throws Exception {
        conexion.close();
    }

    @Test
    @DisplayName("CP-01 Un socio vigente puede reservar")
    void socioVigenteReserva() throws Exception {
        servicio.reservar(ANDRES, YOGA);
        assertEquals(1, servicio.contarInscritos(YOGA));
    }

    @Test
    @DisplayName("CP-02 Se puede reservar el último día de la membresía")
    void reservaElUltimoDia() {
        assertDoesNotThrow(() -> servicio.reservar(LAURA, YOGA));
    }

    @Test
    @DisplayName("CP-03 Un socio con membresía vencida no puede reservar")
    void socioVencidoNoReserva() {
        assertThrows(IllegalStateException.class, () -> servicio.reservar(SOFIA, YOGA));
    }

    @Test
    @DisplayName("CP-04 No se puede reservar una clase llena")
    void claseLlenaNoAcepta() {
        assertThrows(IllegalStateException.class, () -> servicio.reservar(MATEO, BOXEO));
    }

    @Test
    @DisplayName("CP-05 Los inscritos no incluyen las reservas canceladas")
    void inscritosSinCanceladas() throws Exception {
        assertEquals(4, servicio.contarInscritos(SPINNING));
    }

    @Test
    @DisplayName("CP-06 Si asisten 3 de 4 inscritos, la asistencia es 75 %")
    void porcentajeDeAsistencia() throws Exception {
        assertEquals(75.0, servicio.porcentajeAsistencia(SPINNING));
    }
}