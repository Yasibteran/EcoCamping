package cl.duoc.ecocamping.model;

public class PruebaCliente {

    public static void main(String[] args) {

        // PRUEBA DE CREACION DE UN CLIENTE CON DATOS VALIDOS
        Cliente cliente1 = new Cliente("CLI-001", "Ana Perez", "912345678");

        System.out.println(cliente1);
        // PRUEBA DE CREACION DE UN CLIENTE CON TELEFONO INVALIDO
        try {
            Cliente cliente2 = new Cliente("CLI-002", "Pedro Soto", "12345");
            System.out.println(cliente2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
