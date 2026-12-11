package cl.duoc.ecocamping.dao;

import cl.duoc.ecocamping.model.Cliente;

public class PruebaClienteDAO {
    // METODO PRINCIPAL PARA PROBAR EL DAO
    public static void main(String[] args) {

        // CREACION DEL DAO
        ClienteDAO dao = new ClienteDAOBD();

        // CREACION DE UN CLIENTE DE PRUEBA
        Cliente cliente = new Cliente("CLI-099", "Pedro Perez", "987654321");

        // PRUEBA DE INSERTAR CLIENTE
        dao.insertar(cliente);
        System.out.println(dao.obtenerTodos());

// PRUEBA DE ACTUALIZAR CLIENTE
        cliente.setNombreCompleto("Pedro Soto");
        dao.actualizar(cliente);
        System.out.println(dao.obtenerTodos());

// PRUEBA DE ELIMINAR CLIENTE
        dao.eliminar("CLI-099");
        System.out.println(dao.obtenerTodos());

    }
}
