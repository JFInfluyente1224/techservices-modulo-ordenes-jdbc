package com.techservices.moduloordenes.dao;

import com.techservices.moduloordenes.config.ConexionBD;
import com.techservices.moduloordenes.model.OrdenServicio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Objeto de Acceso a Datos (DAO) para ejecutar operaciones CRUD
 * (Inserción, Consulta, Actualización y Eliminación) mediante JDBC y PreparedStatement.
 * 
 * @author Juan Felipe Castañeda Cortes
 * @version 1.0
 */
public class OrdenServicioDAO {

    /**
     * INSERTAR (Create): Registra una nueva orden de servicio en la base de datos.
     * 
     * @param orden Objeto OrdenServicio con los datos a insertar
     * @return true si el registro fue insertado correctamente
     */
    public boolean insertarOrden(OrdenServicio orden) {
        String sqlInsercion = "INSERT INTO orden_servicio (codigo_orden, cliente_nombre, servicio_solicitado, "
                            + "tecnico_asignado, estado, valor_estimado) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sqlInsercion)) {

            sentencia.setString(1, orden.getCodigoOrden());
            sentencia.setString(2, orden.getClienteNombre());
            sentencia.setString(3, orden.getServicioSolicitado());
            sentencia.setString(4, orden.getTecnicoAsignado());
            sentencia.setString(5, orden.getEstado());
            sentencia.setBigDecimal(6, orden.getValorEstimado());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error JDBC al insertar orden de servicio: " + e.getMessage());
            return false;
        }
    }

    /**
     * CONSULTAR TODOS (Read): Obtiene el listado completo de órdenes de servicio.
     * 
     * @return Lista de objetos OrdenServicio almacenados
     */
    public List<OrdenServicio> listarOrdenes() {
        List<OrdenServicio> listaOrdenes = new ArrayList<>();
        String sqlConsulta = "SELECT id_orden, codigo_orden, cliente_nombre, servicio_solicitado, "
                           + "tecnico_asignado, estado, valor_estimado, fecha_registro "
                           + "FROM orden_servicio ORDER BY id_orden ASC";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sqlConsulta);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                OrdenServicio orden = new OrdenServicio(
                    resultado.getInt("id_orden"),
                    resultado.getString("codigo_orden"),
                    resultado.getString("cliente_nombre"),
                    resultado.getString("servicio_solicitado"),
                    resultado.getString("tecnico_asignado"),
                    resultado.getString("estado"),
                    resultado.getBigDecimal("valor_estimado"),
                    resultado.getTimestamp("fecha_registro")
                );
                listaOrdenes.add(orden);
            }

        } catch (SQLException e) {
            System.err.println("Error JDBC al consultar órdenes: " + e.getMessage());
        }
        return listaOrdenes;
    }

    /**
     * CONSULTAR POR CÓDIGO (Read): Busca una orden específica por su código único.
     * 
     * @param codigoOrden Código identificador (ej. ORD-2026-001)
     * @return Objeto OrdenServicio si existe, o null si no se encuentra
     */
    public OrdenServicio buscarOrdenPorCodigo(String codigoOrden) {
        String sqlBusqueda = "SELECT id_orden, codigo_orden, cliente_nombre, servicio_solicitado, "
                           + "tecnico_asignado, estado, valor_estimado, fecha_registro "
                           + "FROM orden_servicio WHERE codigo_orden = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sqlBusqueda)) {

            sentencia.setString(1, codigoOrden);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return new OrdenServicio(
                        resultado.getInt("id_orden"),
                        resultado.getString("codigo_orden"),
                        resultado.getString("cliente_nombre"),
                        resultado.getString("servicio_solicitado"),
                        resultado.getString("tecnico_asignado"),
                        resultado.getString("estado"),
                        resultado.getBigDecimal("valor_estimado"),
                        resultado.getTimestamp("fecha_registro")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Error JDBC al buscar orden por código: " + e.getMessage());
        }
        return null;
    }

    /**
     * ACTUALIZAR (Update): Modifica el estado, técnico asignado y valor de una orden existente.
     * 
     * @param orden Objeto OrdenServicio con los datos actualizados
     * @return true si la actualización afectó al menos una fila
     */
    public boolean actualizarOrden(OrdenServicio orden) {
        String sqlActualizacion = "UPDATE orden_servicio SET cliente_nombre = ?, servicio_solicitado = ?, "
                                + "tecnico_asignado = ?, estado = ?, valor_estimado = ? WHERE codigo_orden = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sqlActualizacion)) {

            sentencia.setString(1, orden.getClienteNombre());
            sentencia.setString(2, orden.getServicioSolicitado());
            sentencia.setString(3, orden.getTecnicoAsignado());
            sentencia.setString(4, orden.getEstado());
            sentencia.setBigDecimal(5, orden.getValorEstimado());
            sentencia.setString(6, orden.getCodigoOrden());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error JDBC al actualizar orden de servicio: " + e.getMessage());
            return false;
        }
    }

    /**
     * ELIMINAR (Delete): Elimina una orden de servicio según su código identificador.
     * 
     * @param codigoOrden Código de la orden a eliminar
     * @return true si el registro fue eliminado correctamente
     */
    public boolean eliminarOrden(String codigoOrden) {
        String sqlEliminacion = "DELETE FROM orden_servicio WHERE codigo_orden = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sqlEliminacion)) {

            sentencia.setString(1, codigoOrden);
            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error JDBC al eliminar orden de servicio: " + e.getMessage());
            return false;
        }
    }
}
