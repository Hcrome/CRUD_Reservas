package com.adrian.CRUDReservas.dao;

import com.adrian.CRUDReservas.model.Recurso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecursoDAO {

    public List<Recurso> obtenerTodos() {
        List<Recurso> lista = new ArrayList<>();
        String sql = "SELECT * FROM recurso";

        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                lista.add(new Recurso(
                        rs.getInt("id_recurso"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getString("ubicacion"),
                        rs.getInt("capacidad")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar recursos: " + e.getMessage());
        }
        return lista;
    }

    // Método para Guardar (Insertar o Actualizar)
    public void guardar(Recurso r) {
        // Usamos esta sintaxis de MySQL para que si el ID existe, lo actualice, y si no, lo cree
        String sql = "INSERT INTO recurso (id_recurso, nombre, descripcion, ubicacion, capacidad) " +
                "VALUES (?, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE nombre=?, descripcion=?, ubicacion=?, capacidad=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, r.getIdRecurso());
            pst.setString(2, r.getNombre());
            pst.setString(3, r.getDescripcion());
            pst.setString(4, r.getUbicacion());
            pst.setInt(5, r.getCapacidad());

            // Parámetros para el UPDATE
            pst.setString(6, r.getNombre());
            pst.setString(7, r.getDescripcion());
            pst.setString(8, r.getUbicacion());
            pst.setInt(9, r.getCapacidad());

            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al guardar recurso: " + e.getMessage());
        }
    }

    // Método para Eliminar
    public boolean eliminar(int id) {
        String sql = "DELETE FROM recurso WHERE id_recurso = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            int filasAfectadas = pst.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar recurso: " + e.getMessage());
            return false;
        }
    }

    public List<Recurso> buscarMulticriterio(String id, String nombre,String desc, String ubi, String cap) {
        List<Recurso> lista = new ArrayList<>();
        // Base de la consulta
        StringBuilder sql = new StringBuilder("SELECT * FROM recurso WHERE 1=1");

        // Vamos añadiendo filtros solo si el usuario escribió algo
        if (id != null && !id.isEmpty()) sql.append(" AND id_recurso = ").append(id);
        if (nombre != null && !nombre.isEmpty()) sql.append(" AND nombre LIKE '%").append(nombre).append("%'");
        if (ubi != null && !ubi.isEmpty()) sql.append(" AND ubicacion LIKE '%").append(ubi).append("%'");
        if (desc != null && !desc.isEmpty()) sql.append(" AND descripcion LIKE '%").append(desc).append("%'");
        if (cap != null && !cap.isEmpty()) sql.append(" AND capacidad = ").append(cap);

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql.toString())) {

            while (rs.next()) {
                lista.add(new Recurso(
                        rs.getInt("id_recurso"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getString("ubicacion"),
                        rs.getInt("capacidad")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error en búsqueda dinámica: " + e.getMessage());
        }
        return lista;
    }
}