package cl.duoc.ecocamping.dao;

import cl.duoc.ecocamping.conexion.Conexion;
import cl.duoc.ecocamping.model.Arriendo;
import cl.duoc.ecocamping.model.Cliente;
import cl.duoc.ecocamping.model.Carpa;
import cl.duoc.ecocamping.model.SacoDormir;

import java.sql.*;
import java.util.ArrayList;

public class ArriendoDAOBD implements ArriendoDAO{

    @Override
    public void insertar(Arriendo arriendo) {
        // CONSULTA PARA INSERTAR UN ARRIENDO
        String sql = "INSERT INTO arriendo (codigo, marca, modelo, " +
                "cantidad_dias, estado, codigo_cliente, tipo_arriendo, " +
                "capacidad_personas, impermeable, temperatura_minima, material) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.connection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, arriendo.getCodigo());
            ps.setString(2, arriendo.getMarca());
            ps.setString(3, arriendo.getModelo());
            ps.setInt(4, arriendo.getCantidadDias());
            ps.setString(5, arriendo.getEstado());
            ps.setString(6, arriendo.getCliente().getCodigo());

            // AQUI DIFERENCIAMOS LOS TIPOS DE ARRIENDO
            if (arriendo instanceof Carpa) {
                Carpa carpa = (Carpa) arriendo;

                ps.setString(7, "Carpa");
                ps.setInt(8,carpa.getCapacidadPersonas());
                ps.setBoolean(9, carpa.isImpermeable());
                ps.setNull(10, java.sql.Types.INTEGER);
                ps.setNull(11, Types.VARCHAR);
            }
            else if (arriendo instanceof SacoDormir) {
                SacoDormir saco =(SacoDormir) arriendo;

                ps.setString(7, "SacoDormir");
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.BOOLEAN);
                ps.setInt(10, saco.getTemperaturaMinima());
                ps.setString(11, saco.getMaterial());
            }


            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar arriendo", e);
        }

    }
    @Override
    public ArrayList<Arriendo> obtenerTodos() {
        // COLECCION PARA ALMACENAR LOS ARRIENDOS
        ArrayList<Arriendo> arriendos = new ArrayList<>();

        // CONSULTA PARA OBTENER LOS ARRIENDOS
        String sql = "SELECT a.*, c.nombre_completo, c.telefono " +
                "FROM arriendo a " +
                "INNER JOIN cliente c ON a.codigo_cliente = c.codigo";

        try (Connection conexion = Conexion.connection();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                // RECUPERAMOS EL CLIENTE
                Cliente cliente = new Cliente(
                        rs.getString("codigo_cliente"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono")
                );

                Arriendo arriendo;
                String tipo = rs.getString("tipo_arriendo");

                // IDENTIFICAMOS EL TIPO DE ARRIENDO
                if (tipo.equals("Carpa")) {
                    arriendo = new Carpa(
                            cliente,
                            rs.getInt("cantidad_dias"),
                            rs.getString("modelo"),
                            rs.getString("marca"),
                            rs.getString("codigo"),
                            rs.getInt("capacidad_personas"),
                            rs.getBoolean("impermeable")
                    );

                } else if (tipo.equals("SacoDormir")) {
                    arriendo = new SacoDormir(
                            cliente,
                            rs.getInt("cantidad_dias"),
                            rs.getString("modelo"),
                            rs.getString("marca"),
                            rs.getString("codigo"),
                            rs.getInt("temperatura_minima"),
                            rs.getString("material")
                    );

                } else {
                    throw new IllegalArgumentException("Tipo incorrecto");
                }

                // RECUPERAMOS EL ESTADO
                String estado = rs.getString("estado");

                if (estado.equals("Arrendado") || estado.equals("Devuelto")) {
                    arriendo.avanzarEstado();
                }

                if (estado.equals("Devuelto")) {
                    arriendo.avanzarEstado();
                }

                // AGREGAMOS EL ARRIENDO A LA COLECCION
                arriendos.add(arriendo);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar arriendos", e);
        }

        return arriendos;
    }


    @Override
    public void actualizar(Arriendo arriendo) {
        // CONSULTA PARA ACTUALIZAR UN ARRIENDO
        String sql = "UPDATE arriendo SET marca = ?, modelo = ?, " +
                "cantidad_dias = ?, estado = ?, codigo_cliente = ?, " +
                "capacidad_personas = ?, impermeable = ?, " +
                "temperatura_minima = ?, material = ? " +
                "WHERE codigo = ? AND estado <> 'Devuelto'";
        try (Connection conexion = Conexion.connection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, arriendo.getMarca());
            ps.setString(2, arriendo.getModelo());
            ps.setInt(3, arriendo.getCantidadDias());
            ps.setString(4, arriendo.getEstado());
            ps.setString(5, arriendo.getCliente().getCodigo());

            // AQUI DIFERENCIAMOS LOS TIPOS DE ARRIENDO
            if (arriendo instanceof Carpa) {
                Carpa carpa = (Carpa) arriendo;

                ps.setInt(6, carpa.getCapacidadPersonas());
                ps.setBoolean(7, carpa.isImpermeable());
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.VARCHAR);
            }
            else if (arriendo instanceof SacoDormir) {
                SacoDormir saco = (SacoDormir) arriendo;

                ps.setNull(6, Types.INTEGER);
                ps.setNull(7, Types.BOOLEAN);
                ps.setInt(8, saco.getTemperaturaMinima());
                ps.setString(9, saco.getMaterial());
            }

            ps.setString(10, arriendo.getCodigo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar arriendo", e);
        }
    }

    @Override
    public void eliminar(String codigo) {
        // CONSULTA PARA ELIMINAR UN ARRIENDO
        String sql = "DELETE FROM arriendo WHERE codigo = ? AND estado <> 'Devuelto'";
        try (Connection conexion = Conexion.connection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, codigo);

            int filas = ps.executeUpdate();

            if (filas == 0) {
                throw new IllegalArgumentException(
                        "El arriendo no existe o ya fue devuelto");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar arriendo", e);
        }
    }
}
