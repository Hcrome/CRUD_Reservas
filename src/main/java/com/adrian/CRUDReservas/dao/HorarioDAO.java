package com.adrian.CRUDReservas.dao;

import com.adrian.CRUDReservas.model.Horario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HorarioDAO {

    public List<Horario> obtenerTodos() {
        List<Horario> lista = new ArrayList<>();
        // CORREGIDO: La tabla es 'horario', no 'recurso'
        String sql = "SELECT * FROM horario";

        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                lista.add(new Horario(
                        rs.getInt("id_horario"),
                        rs.getString("dia_semana"),
                        rs.getString("hora_inicio"),
                        rs.getString("hora_fin")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar horarios: " + e.getMessage());
        }
        return lista;
    }

    public void guardar(Horario h) {
        // CORREGIDO: Quitamos 'capacidad' y ajustamos a la tabla 'horario'
        String sql = "INSERT INTO horario (id_horario, dia_semana, hora_inicio, hora_fin) " +
                "VALUES (?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE dia_semana=?, hora_inicio=?, hora_fin=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql)) {

            // Parámetros INSERT
            pst.setInt(1, h.getIdHorario());
            pst.setString(2, h.getDiaSemana());
            pst.setString(3, h.getHoraInicio());
            pst.setString(4, h.getHoraFin());

            // Parámetros UPDATE
            pst.setString(5, h.getDiaSemana());
            pst.setString(6, h.getHoraInicio());
            pst.setString(7, h.getHoraFin());

            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al guardar horario: " + e.getMessage());
        }
    }

    public boolean eliminar(int id) {
        // CORREGIDO: Tabla 'horario'
        String sql = "DELETE FROM horario WHERE id_horario = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar horario: " + e.getMessage());
            return false;
        }
    }

    public List<Horario> buscarMulticriterio(String idHor, String dia, String horaIni, String horaFin) {
        List<Horario> lista = new ArrayList<>();
        // CORREGIDO: Tabla 'horario'
        StringBuilder sql = new StringBuilder("SELECT * FROM horario WHERE 1=1");

        if (idHor != null && !idHor.isEmpty()) sql.append(" AND id_horario = ").append(idHor);
        if (dia != null && !dia.isEmpty()) sql.append(" AND dia_semana LIKE '%").append(dia).append("%'");
        if (horaIni != null && !horaIni.isEmpty()) sql.append(" AND hora_inicio LIKE '%").append(horaIni).append("%'");
        if (horaFin != null && !horaFin.isEmpty()) sql.append(" AND hora_fin LIKE '%").append(horaFin).append("%'");

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql.toString())) {

            while (rs.next()) {
                lista.add(new Horario(
                        rs.getInt("id_horario"),
                        rs.getString("dia_semana"),
                        rs.getString("hora_inicio"),
                        rs.getString("hora_fin")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error en búsqueda de horarios: " + e.getMessage());
        }
        return lista;
    }
}