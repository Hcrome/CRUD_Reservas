package com.adrian.CRUDReservas.dao;

import com.adrian.CRUDReservas.model.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // 1. SELECT corregido con los nombres: telefono_guardia y telefono_movil
    private final String SELECT_BASE = "SELECT u.*, adm.telefono_guardia as tlf_adm, norm.telefono_movil as tlf_norm, norm.direccion " +
            "FROM usuario u " +
            "LEFT JOIN administrador adm ON u.id_usuario = adm.id_usuario " +
            "LEFT JOIN usuarionormal norm ON u.id_usuario = norm.id_usuario";

    public List<Usuario> obtenerTodos() {
        List<Usuario> lista = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(SELECT_BASE);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                lista.add(extraerUsuario(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }
        return lista;
    }

    public List<Usuario> buscarMulticriterio(String id, String correo, String nombre, String tipo, String fecha, String tlf, String dir) {
        List<Usuario> lista = new ArrayList<>();
        // Usamos la SELECT_BASE que ya tiene los JOINS hechos
        StringBuilder sql = new StringBuilder(SELECT_BASE + " WHERE 1=1");

        // Filtros de la tabla principal (usamos alias 'u.' para evitar ambigüedades)
        if (id != null && !id.isEmpty()) sql.append(" AND u.id_usuario = ").append(id);
        if (correo != null && !correo.isEmpty()) sql.append(" AND u.correo_electronico LIKE '%").append(correo).append("%'");
        if (nombre != null && !nombre.isEmpty()) sql.append(" AND u.nombre LIKE '%").append(nombre).append("%'");
        if (fecha != null && !fecha.isEmpty()) sql.append(" AND u.fecha_nacimiento LIKE '%").append(fecha).append("%'");
        if (tipo != null && !tipo.isEmpty()) sql.append(" AND u.tipo_usuario = '").append(tipo).append("'");

        // Filtros de las tablas específicas
        // Buscamos el teléfono en ambos campos (guardia y móvil)
        if (tlf != null && !tlf.isEmpty()) {
            sql.append(" AND (adm.telefono_guardia LIKE '%").append(tlf)
                    .append("%' OR norm.telefono_movil LIKE '%").append(tlf).append("%')");
        }

        // Filtro de dirección
        if (dir != null && !dir.isEmpty()) {
            sql.append(" AND norm.direccion LIKE '%").append(dir).append("%'");
        }

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql.toString())) {

            while (rs.next()) {
                lista.add(extraerUsuario(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error en búsqueda de usuarios: " + e.getMessage());
        }
        return lista;
    }

    public void guardar(Usuario u) {
        String sqlPrincipal = "INSERT INTO usuario (id_usuario, correo_electronico, contraseña, nombre, fecha_nacimiento, tipo_usuario) " +
                "VALUES (?, ?, ?, ?, ?, ?) ON DUPLICATE KEY UPDATE correo_electronico=?, contraseña=?, nombre=?, fecha_nacimiento=?, tipo_usuario=?";

        try (Connection con = Conexion.conectar()) {
            con.setAutoCommit(false);

            try (PreparedStatement pst = con.prepareStatement(sqlPrincipal)) {
                pst.setInt(1, u.getIdUsuario());
                pst.setString(2, u.getCorreo());
                pst.setString(3, u.getContraseña());
                pst.setString(4, u.getNombreUsuario());
                pst.setString(5, u.getFecha());
                pst.setString(6, u.getTipoUsuario());
                pst.setString(7, u.getCorreo());
                pst.setString(8, u.getContraseña());
                pst.setString(9, u.getNombreUsuario());
                pst.setString(10, u.getFecha());
                pst.setString(11, u.getTipoUsuario());
                pst.executeUpdate();
            }

            // 2. Lógica de guardado con nombres de columna específicos
            if ("Administrador".equalsIgnoreCase(u.getTipoUsuario())) {
                // Usamos telefono_guardia
                String sqlAdm = "INSERT INTO administrador (id_usuario, telefono_guardia) VALUES (?, ?) ON DUPLICATE KEY UPDATE telefono_guardia=?";
                try (PreparedStatement pst = con.prepareStatement(sqlAdm)) {
                    pst.setInt(1, u.getIdUsuario());
                    pst.setString(2, u.getTelefono());
                    pst.setString(3, u.getTelefono());
                    pst.executeUpdate();
                }
            } else {
                // Usamos telefono_movil y direccion
                String sqlNorm = "INSERT INTO usuarionormal (id_usuario, telefono_movil, direccion) VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE telefono_movil=?, direccion=?";
                try (PreparedStatement pst = con.prepareStatement(sqlNorm)) {
                    pst.setInt(1, u.getIdUsuario());
                    pst.setString(2, u.getTelefono());
                    pst.setString(3, u.getDireccion());
                    pst.setString(4, u.getTelefono());
                    pst.setString(5, u.getDireccion());
                    pst.executeUpdate();
                }
            }
            con.commit();
        } catch (SQLException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    // El método extraerUsuario no cambia porque ya usábamos los alias 'tlf_adm' y 'tlf_norm'
    private Usuario extraerUsuario(ResultSet rs) throws SQLException {
        String tipo = rs.getString("tipo_usuario");
        String tlf = ("Administrador".equalsIgnoreCase(tipo)) ? rs.getString("tlf_adm") : rs.getString("tlf_norm");
        String dir = rs.getString("direccion");

        return new Usuario(
                rs.getInt("id_usuario"),
                rs.getString("correo_electronico"),
                rs.getString("contraseña"),
                rs.getString("nombre"),
                rs.getString("fecha_nacimiento"),
                tipo,
                tlf,
                dir
        );
    }


    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuario WHERE id_usuario = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}