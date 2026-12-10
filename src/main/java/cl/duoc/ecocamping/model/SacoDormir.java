package cl.duoc.ecocamping.model;

public class SacoDormir extends Arriendo implements Descontable
{
   //ATRIBUTOS PRIVADOS PROPIOS DE SACO DORMIR
   private int temperaturaMinima;
    private String material;

    public SacoDormir(Cliente cliente,
                      int cantidadDias,
                      String modelo,
                      String marca,
                      String codigo,
                      int temperaturaMinima,
                      String material) {
        super(cliente, cantidadDias, modelo, marca, codigo);
        setTemperaturaMinima (temperaturaMinima);
        setMaterial(material);

    }

    public int getTemperaturaMinima() {
        return temperaturaMinima;
    }
//VALIDAMOS QUE LA TEMPERATURA ESTE ENTRE-20 Y15 GRADOS
    public void setTemperaturaMinima(int temperaturaMinima) {
        validarModificacion();

        if (temperaturaMinima < -20 || temperaturaMinima > 15) {
            throw new IllegalArgumentException("La temperatura debe estar entre -20 y 15 grados");
        }


        this.temperaturaMinima = temperaturaMinima;

    }

    public String getMaterial() {
        return material;
    }

    //VALIDA QUE EL MATERIAL SEA SINTETICO O PLUMA
    public void setMaterial(String material) {
        validarModificacion();

        //CONDICIONES DE VALIDACION
        if(!"Sintetico".equalsIgnoreCase(material)&&
                !"Pluma".equalsIgnoreCase(material)) {
            throw new IllegalArgumentException("El material debe ser Sintetico o Pluma");
        }

        this.material = material;

    }

    @Override
    public double calcularCosto() {
        double costo = getCantidadDias()* 5000;
        if("Pluma".equalsIgnoreCase(material)) {
            costo = costo +(costo * 0.10);
        }
        return costo;
    }

    @Override
    public double calcularDescuento() {
        double descuento = 0;
        if (getCantidadDias()>=7) {
            descuento = calcularCosto() * 0.05;

        }
            return descuento;

    }
}
