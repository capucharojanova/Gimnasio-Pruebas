package co.edu.konradlorenz.gimnasio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** Crea la base de datos del gimnasio en la memoria. */
public final class BaseDatos {

    private BaseDatos() { }

    /** Abre una base nueva y ejecuta los archivos .sql en el orden recibido. */
    public static Connection crear(String... archivos) throws SQLException {
        Connection conexion = DriverManager.getConnection("jdbc:h2:mem:");
        try (Statement sentencia = conexion.createStatement()) {
            for (String archivo : archivos) {
                sentencia.execute("RUNSCRIPT FROM 'classpath:" + archivo + "'");
            }
        }
        return conexion;
    }
}