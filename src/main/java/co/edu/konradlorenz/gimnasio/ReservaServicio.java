package co.edu.konradlorenz.gimnasio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Reservas y asistencia a las clases del gimnasio. */
public class ReservaServicio {

    private final Connection conexion;

    public ReservaServicio(Connection conexion) {
        this.conexion = conexion;
    }

    /** Reserva una clase si la membresía está vigente ese día y queda cupo. */
    public void reservar(int idSocio, int idClase) throws SQLException {
        double vigente = consultar("""
                SELECT COUNT(*)
                FROM socios s CROSS JOIN clases c
                WHERE s.id_socio = ? AND c.id_clase = ?
                  AND c.fecha <= s.vence_membresia""", idSocio, idClase);
        if (vigente == 0) {
            throw new IllegalStateException("La membresía no está vigente");
        }

        double cupo = consultar("SELECT cupo FROM clases WHERE id_clase = ?", idClase);
        if (contarInscritos(idClase) >= cupo) {
            throw new IllegalStateException("La clase no tiene cupos");
        }

        String sql = "INSERT INTO reservas (id_socio, id_clase, estado) VALUES (?, ?, 'RESERVADA')";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idSocio);
            ps.setInt(2, idClase);
            ps.executeUpdate();
        }
    }

    /** Personas inscritas en una clase, sin contar las que cancelaron. */
    public int contarInscritos(int idClase) throws SQLException {
        return (int) consultar("""
                SELECT COUNT(*)
                FROM reservas
                WHERE id_clase = ? AND estado <> 'CANCELADA'""", idClase);
    }

    /** Porcentaje de inscritos que asistió a la clase. */
    public double porcentajeAsistencia(int idClase) throws SQLException {
        return consultar("""
                SELECT 100.0 * COUNT(CASE WHEN estado = 'ASISTIO' THEN 1 END) / COUNT(*)
                FROM reservas
                WHERE id_clase = ? AND estado <> 'CANCELADA'""", idClase);
    }

    /** Ejecuta una consulta que devuelve un solo número. */
    private double consultar(String sql, int... parametros) throws SQLException {
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            for (int i = 0; i < parametros.length; i++) {
                ps.setInt(i + 1, parametros[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getDouble(1);
            }
        }
    }
}