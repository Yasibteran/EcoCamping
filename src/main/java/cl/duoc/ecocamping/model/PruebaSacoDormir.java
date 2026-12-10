package cl.duoc.ecocamping.model;

public class PruebaSacoDormir {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("CLI-001","Ana Perez","912345678");
        SacoDormir saco = new SacoDormir(cliente,3,"Explorer","Doite","ARR-0002",
                -10,"Sintetico");

        System.out.println("Codigo:"+ saco.getCodigo());
        System.out.println("Marca:"+ saco.getMarca());
        System.out.println("Modelo:"+ saco.getModelo());
        System.out.println("Dias:"+ saco.getCantidadDias());
        System.out.println("Temperatura minima:"+ saco.getTemperaturaMinima());
        System.out.println("Material:"+ saco.getMaterial());
        System.out.println("Estado:"+ saco.getEstado());
        System.out.println("Costo:"+ saco.calcularCosto());
        System.out.println("Descuento:"+ saco.calcularDescuento());

        //PRUEBA DE CAMBIO DE ESTADO
        saco.avanzarEstado();
        System.out.println("Nuevo estado:"+saco.getEstado());
        saco.avanzarEstado();
        System.out.println("Nuevo estado:"+saco.getEstado());

        //PRUEBA DE BLOQUEO DE MODIFICACIONES
        saco.setMaterial("Pluma");
    }
}
