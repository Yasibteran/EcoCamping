package cl.duoc.ecocamping.dao;

import cl.duoc.ecocamping.conexion.Conexion;
import cl.duoc.ecocamping.model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteDAOBD implements ClienteDAO {

    @Override
    public void insertar(Cliente cliente) {
        // CONSULTA PARA INSERTAR UN CLIENTE
        String sql = "INSERT INTO cliente (codigo, nombre_completo, telefono) VALUES (?, ?, ?)";

        try (Connection conexion = Conexion.connection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, cliente.getCodigo());
            ps.setString(2, cliente.getNombreCompleto());
            ps.setString(3, cliente.getTelefono());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar cliente", e);

        }
    }

    @Override
    public ArrayList<Cliente> obtenerTodos() {
        // COLECCION PARA ALMACENAR LOS CLIENTES
        ArrayList<Cliente> clientes = new ArrayList<>();

// CONSULTA PARA OBTENER TODOS LOS CLIENTES
        String sql = "SELECT * FROM cliente";
        try (Connection conexion = Conexion.connection();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // RECORREMOS LOS CLIENTES DE LA BASE DE DATOS
            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getString("codigo"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono")
                );

                clientes.add(cliente);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar clientes", e);
        }

        return clientes;

    }

    @Override
    public void actualizar(Cliente cliente) {
        // CONSULTA PARA ACTUALIZAR UN CLIENTE
        String sql = "UPDATE cliente SET nombre_completo = ?, telefono = ? WHERE codigo = ?";
        try (Connection conexion = Conexion.connection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombreCompleto());
            ps.setString(2, cliente.getTelefono());
            ps.setString(3, cliente.getCodigo());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar cliente", e);
        }

    }

    @Override
    public void eliminar(String codigo) {
        // CONSULTA PARA ELIMINAR UN CLIENTE
        String sql = "DELETE FROM cliente WHERE codigo = ?";

        try (Connection conexion = Conexion.connection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar cliente", e);


        }
    }
}
