package cl.duoc.ecocamping.dao;

import cl.duoc.ecocamping.model.Arriendo;
import cl.duoc.ecocamping.model.Cliente;
import cl.duoc.ecocamping.model.Carpa;
import cl.duoc.ecocamping.model.SacoDormir;

public class PruebaArriendoDAO {
    public static void main(String[] args) {
        ClienteDAO clienteDAO = new ClienteDAOBD();
        ArriendoDAO arriendoDAO = new ArriendoDAOBD();

        // PRUEBA DE INSERCION DE CLIENTE
        Cliente cliente = new Cliente(
                "CLI-098", "Ana Perez", "912345678");

        // CREACION DE ARRIENDOS DE PRUEBA
        Arriendo carpa = new Carpa(
                cliente, 7, "Explorer", "Doite",
                "ARR-0098", 4, true);

        Arriendo saco = new SacoDormir(
                cliente, 3, "Adventure", "Doite",
                "ARR-0099", -10, "Pluma");

// PRUEBA DE ESTADO DEVUELTO
        for (Arriendo arriendo : arriendoDAO.obtenerTodos()) {
            if (arriendo.getCodigo().equals("ARR-0098")) {
                arriendo.avanzarEstado();
                arriendoDAO.actualizar(arriendo);
            }
        }

// PRUEBA DE ELIMINACION BLOQUEADA
        try {
            arriendoDAO.eliminar("ARR-0098");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

// MOSTRAMOS LOS ARRIENDOS REGISTRADOS
        for (Arriendo arriendo : arriendoDAO.obtenerTodos()) {
            System.out.println(arriendo.getCodigo());
            System.out.println(arriendo.getEstado());
            System.out.println(arriendo.calcularCosto());
        }
    }
}
