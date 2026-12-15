package dao;

import conexiones.conectorMySQL;
import modelos.Estudiante;
import java.sql.*;

public class EstudianteDAO {
    private conectorMySQL mySQL = new conectorMySQL();

    public void consultarEstudiantes() {
        String sql = "SELECT * FROM estudiantes;";
        try (Connection conexion = mySQL.conectar();
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(sql)) {

            while (resultado.next()) {
                System.out.println(
                        resultado.getInt("id") + " | " +
                                resultado.getString("nombre") + " | " +
                                resultado.getString("apellido") + " | " +
                                resultado.getString("carrera") + " | " +
                                resultado.getInt("edad") + " | " +
                                resultado.getDouble("promedio")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }
    }

    public void insertarEstudiante(Estudiante estudiante) {
        String sql = "INSERT INTO estudiantes (nombre, apellido, carrera, edad, promedio) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = mySQL.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, estudiante.getNombre());
            sentencia.setString(2, estudiante.getApellido());
            sentencia.setString(3, estudiante.getCarrera());
            sentencia.setInt(4, estudiante.getEdad());
            sentencia.setDouble(5, estudiante.getPromedio());

            sentencia.executeUpdate();
            System.out.println("Estudiante registrado con éxito.");

        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }
}
