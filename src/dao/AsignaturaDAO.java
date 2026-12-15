package dao;
import conexiones.conectorMySQL;
import modelos.Asignatura;

import java.sql.*;

public class AsignaturaDAO {
    private conectorMySQL mySQL=new conectorMySQL();

    public void consultarAsignatua() {
        String sql = "SELECT * FROM asignaturas;";
        try (Connection conexion = mySQL.conectar();
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(sql)) {

            while (resultado.next()) {
                System.out.println(
                        resultado.getInt("id") + " | " +
                                resultado.getString("codigo") + " | " +
                                resultado.getString("nombre") + " | " +
                                resultado.getInt("creditos") + " | " +
                                resultado.getInt("horas")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }
    }
    public void insertarAsignatura(Asignatura asignatura) {
        String sql = "INSERT INTO asignaturas (codigo, nombre, creditos, horas) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conexion = mySQL.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, asignatura.getCodigo());
            sentencia.setString(2, asignatura.getNombre());
            sentencia.setInt(3, asignatura.getCreditos());
            sentencia.setInt(4, asignatura.getHoras());

            sentencia.executeUpdate();
            System.out.println("Asignatura registrada con éxito.");

        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }
}
