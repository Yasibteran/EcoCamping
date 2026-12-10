package cl.duoc.ecocamping.model;

public class PruebaCarpa {
    // METODO PRINCIPAL PARA REALIZAR LAS PRUEBAS DE CARPA
    public static void main(String[] args) {
      Cliente cliente = new Cliente("CLI-001","Ana Perez","912345678");

      //CREACION DE UNA CARPA PARA REALIZAR PRUEBAS

     Carpa carpa = new Carpa(cliente,7,"Explorer",
             "Doite","ARR-0001",4,
             true);
     System.out.println("Codigo: " + carpa.getCodigo());
     System.out.println("Marca: " + carpa.getMarca());
     System.out.println("Modelo: " + carpa.getModelo());
     System.out.println("Cantidad de dias: " + carpa.getCantidadDias());
     System.out.println("Capacidad:" + carpa.getCapacidadPersonas());
     System.out.println("Impermeable: " + carpa.isImpermeable());
     System.out.println("Estado: " + carpa.getEstado());
     System.out.println("Costo: " + carpa.calcularCosto());
     System.out.println("Descuento: " + carpa.calcularDescuento());

     //PRUEBA DE CAMBIO DE ESTADO
        carpa.avanzarEstado();
        System.out.println("Nuevo estado:"+carpa.getEstado());
        carpa.avanzarEstado();
        System.out.println("Nuevo estado:"+carpa.getEstado());
        // PRUEBA DE BLOQUEO DEL ESTADO FINAL
        //carpa.avanzarEstado();
        //PRUEBA DE BLOQUEO DE MODIFICACIONES
        //carpa.setCapacidadPersonas(6);

    }


}
