package co.edu.konradlorenz.gimnasio;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.Connection;
import java.sql.ResultSet;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Prueba simple: comprueba que Java, JUnit y H2 funcionan juntos. */
class EntornoTest {

    @Test
    @DisplayName("CP-00 La base se crea y carga 6 socios")
    void cargaLosSocios() throws Exception {
        try (Connection conexion = BaseDatos.crear("gimnasio.sql", "datos_gimnasio.sql")) {
            ResultSet rs = conexion.createStatement().executeQuery("SELECT COUNT(*) FROM socios");
            rs.next();
            assertEquals(6, rs.getInt(1));
        }
    }
}