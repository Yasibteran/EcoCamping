package cl.duoc.ecocamping.model;

import java.util.ArrayList;

public class PruebaArriendo {
    // METODO PRINCIPAL PARA PROBAR COLECCIONES Y POLIMORFISMO
    public static void main(String[] args) {

        // COLECCION PARA ALMACENAR ARRIENDOS
        ArrayList<Arriendo> arriendos = new ArrayList<>();
        // CREACION DEL CLIENTE
        Cliente cliente = new Cliente("CLI-001","Ana Perez","912345678");

        // CREACION DE LOS OBJETOS DE ARRIENDO
        Carpa carpa = new Carpa(cliente,7,"Explorer","Doite","ARR-0001",4);

        SacoDormir saco = new SacoDormir(cliente,3,"Adventure","Doite",
                "ARR-0002",-10,"Pluma");

        //AGREGAMOS OBJETOS A LA COLECCION
        arriendos.add(carpa);
        arriendos.add(saco);
        //RECORRERMOS LA COLECCION  DE ARRIENDOS
        for (Arriendo arriendo : arriendos){
            System.out.println("Codigo: " + arriendo.getCodigo());
            System.out.println("Costo: " + arriendo.calcularCosto());
        }
    }
}
