package com.empresa.dao;

import com.empresa.modelo.Empleado;
import com.empresa.util.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class EmpleadoDAO {

    private static final String INSERT_EMPLEADO = "INSERT INTO empleados (nombre, departamento) VALUES (?, ?)";
    private static final String SELECT_ALL_EMPLEADOS = "SELECT id, nombre, departamento FROM empleados ORDER BY id ASC";

    
    public boolean insertarEmpleado(Empleado empleado) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_EMPLEADO)) {

            if (conn == null) { return false; }

            ps.setString(1, empleado.getNombre());
            ps.setString(2, empleado.getDepartamento());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error SQL al insertar empleado: " + e.getMessage());
            return false;
        }
    }

    
    public List<Empleado> listarEmpleados() {
        List<Empleado> empleados = new ArrayList<>();

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_EMPLEADOS);
             ResultSet rs = ps.executeQuery()) {

            if (conn == null) { return empleados; }

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String departamento = rs.getString("departamento");

                Empleado empleado = new Empleado(id, nombre, departamento);
                empleados.add(empleado);
            }
        } catch (SQLException e) {
            System.err.println("Error SQL al listar empleados: " + e.getMessage());
        }

        return empleados;
    }
}
