package com.adrian.CRUDReservas.dao;

import com.adrian.CRUDReservas.model.Reserva;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {

    // Cambiamos la consulta para que sea directa a la tabla reserva
    private final String SELECT_ALL = "SELECT * FROM reserva";

    public List<Reserva> obtenerTodas() {
        List<Reserva> lista = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(SELECT_ALL);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                // Pasamos los datos de la BD al modelo
                // Los dos últimos parámetros son "" porque ya no usamos nombres
                lista.add(new Reserva(
                        rs.getInt("id_recurso"),
                        rs.getInt("id_reserva_local"),
                        rs.getInt("id_usuario"),
                        rs.getString("fecha"),
                        rs.getString("hora_inicio"),
                        rs.getString("hora_fin"),
                        rs.getDouble("coste"),
                        rs.getInt("numero_plazas"),
                        rs.getString("motivo"),
                        rs.getString("observaciones"),
                        "", ""
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error en obtenerTodas Reservas: " + e.getMessage());
        }
        return lista;
    }

    public void guardar(Reserva r) {
        String sql = "INSERT INTO reserva (id_recurso, id_reserva_local, id_usuario, fecha, hora_inicio, hora_fin, coste, numero_plazas, motivo, observaciones) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE id_usuario=?, fecha=?, hora_inicio=?, hora_fin=?, coste=?, numero_plazas=?, motivo=?, observaciones=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql)) {

            // Parámetros del INSERT (1 al 10)
            pst.setInt(1, r.getIdRecurso());
            pst.setInt(2, r.getIdReservaLocal());
            pst.setInt(3, r.getIdUsuario());
            pst.setString(4, r.getFecha());
            pst.setString(5, r.getHoraInicio());
            pst.setString(6, r.getHoraFin());
            pst.setDouble(7, r.getCoste());
            pst.setInt(8, r.getNumeroPlazas());
            pst.setString(9, r.getMotivo());
            pst.setString(10, r.getObservaciones());

            // Parámetros del UPDATE (11 al 18)
            pst.setInt(11, r.getIdUsuario());
            pst.setString(12, r.getFecha());
            pst.setString(13, r.getHoraInicio());
            pst.setString(14, r.getHoraFin());
            pst.setDouble(15, r.getCoste());
            pst.setInt(16, r.getNumeroPlazas());
            pst.setString(17, r.getMotivo());
            pst.setString(18, r.getObservaciones());

            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al guardar reserva: " + e.getMessage());
        }
    }

    public boolean eliminar(int idRecurso, int idReservaLocal) {
        String sql = "DELETE FROM reserva WHERE id_recurso = ? AND id_reserva_local = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, idRecurso);
            pst.setInt(2, idReservaLocal);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar reserva: " + e.getMessage());
            return false;
        }
    }

    public List<Reserva> buscarReservas(String idRec, String idLoc, String idUser, String fecha) {
        List<Reserva> lista = new ArrayList<>();
        // Construimos una consulta que filtre si los campos no están vacíos
        String sql = "SELECT * FROM reserva WHERE 1=1";
        if (!idRec.isEmpty()) sql += " AND id_recurso = " + idRec;
        if (!idLoc.isEmpty()) sql += " AND id_reserva_local = " + idLoc;
        if (!idUser.isEmpty()) sql += " AND id_usuario = " + idUser;
        if (!fecha.isEmpty()) sql += " AND fecha = '" + fecha + "'";

        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                lista.add(new Reserva(
                        rs.getInt("id_recurso"), rs.getInt("id_reserva_local"), rs.getInt("id_usuario"),
                        rs.getString("fecha"), rs.getString("hora_inicio"), rs.getString("hora_fin"),
                        rs.getDouble("coste"), rs.getInt("numero_plazas"),
                        rs.getString("motivo"), rs.getString("observaciones"), "", ""
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error en búsqueda: " + e.getMessage());
        }
        return lista;
    }
}