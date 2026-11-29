package com.techservices.web.dao;

import com.techservices.web.config.ConexionBD;
import com.techservices.web.model.OrdenServicio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para operaciones CRUD sobre la tabla orden_servicio desde los Servlets.
 * 
 * @author Juan Felipe Castañeda Cortes
 */
public class OrdenServicioDAO {

    public boolean insertarOrden(OrdenServicio orden) {
        String sql = "INSERT INTO orden_servicio (codigo_orden, cliente_nombre, servicio_solicitado, "
                   + "tecnico_asignado, estado, valor_estimado) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, orden.getCodigoOrden());
            ps.setString(2, orden.getClienteNombre());
            ps.setString(3, orden.getServicioSolicitado());
            ps.setString(4, orden.getTecnicoAsignado());
            ps.setString(5, orden.getEstado());
            ps.setBigDecimal(6, orden.getValorEstimado());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<OrdenServicio> listarOrdenes(String filtroEstado) {
        List<OrdenServicio> lista = new ArrayList<>();
        boolean tieneFiltro = (filtroEstado != null && !filtroEstado.trim().isEmpty() && !"TODOS".equalsIgnoreCase(filtroEstado));
        String sql = tieneFiltro
                ? "SELECT * FROM orden_servicio WHERE estado = ? ORDER BY id_orden DESC"
                : "SELECT * FROM orden_servicio ORDER BY id_orden DESC";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (tieneFiltro) {
                ps.setString(1, filtroEstado);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new OrdenServicio(
                        rs.getInt("id_orden"),
                        rs.getString("codigo_orden"),
                        rs.getString("cliente_nombre"),
                        rs.getString("servicio_solicitado"),
                        rs.getString("tecnico_asignado"),
                        rs.getString("estado"),
                        rs.getBigDecimal("valor_estimado"),
                        rs.getTimestamp("fecha_registro")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public OrdenServicio buscarPorId(int idOrden) {
        String sql = "SELECT * FROM orden_servicio WHERE id_orden = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idOrden);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new OrdenServicio(
                        rs.getInt("id_orden"),
                        rs.getString("codigo_orden"),
                        rs.getString("cliente_nombre"),
                        rs.getString("servicio_solicitado"),
                        rs.getString("tecnico_asignado"),
                        rs.getString("estado"),
                        rs.getBigDecimal("valor_estimado"),
                        rs.getTimestamp("fecha_registro")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean actualizarOrden(OrdenServicio orden) {
        String sql = "UPDATE orden_servicio SET codigo_orden = ?, cliente_nombre = ?, servicio_solicitado = ?, "
                   + "tecnico_asignado = ?, estado = ?, valor_estimado = ? WHERE id_orden = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, orden.getCodigoOrden());
            ps.setString(2, orden.getClienteNombre());
            ps.setString(3, orden.getServicioSolicitado());
            ps.setString(4, orden.getTecnicoAsignado());
            ps.setString(5, orden.getEstado());
            ps.setBigDecimal(6, orden.getValorEstimado());
            ps.setInt(7, orden.getIdOrden());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarOrden(int idOrden) {
        String sql = "DELETE FROM orden_servicio WHERE id_orden = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idOrden);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
