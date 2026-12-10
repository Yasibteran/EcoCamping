package cl.duoc.ecocamping.model;
//CLASE HIJA REPRESENTA EL ARRIENDO DE UNA CARPA
public class Carpa extends Arriendo implements Descontable{

    //ATRIBUTOS PRIVADOS PROPIOS DE UNA CARPA
    private int capacidadPersonas;
    private boolean impermeable;

    //CONSTRUCTOR PARAMETRIZADO DE CARPA
    public Carpa(Cliente cliente,
                 int cantidadDias,
                 String modelo,
                 String marca,
                 String codigo,
                 int capacidadPersonas,
                 boolean impermeable) {

        super(cliente, cantidadDias, modelo, marca, codigo);
        // ACÁ VALIDAMOS QUE LA CAPACIDAD SEA ENTRE 1 Y 8 PERSONAS
        setCapacidadPersonas(capacidadPersonas);
        setImpermeable(impermeable);
    }

    // CONSTRUCTOR SOBRECARGADO DE CARPA
    public Carpa(Cliente cliente,
                 int cantidadDias,
                 String modelo,
                 String marca,
                 String codigo,
                 int capacidadPersonas){
        this(cliente,cantidadDias,modelo,marca,codigo,capacidadPersonas,false);


    }


    public int getCapacidadPersonas() {
        return capacidadPersonas;
    }

    public void setCapacidadPersonas(int capacidadPersonas) {
        validarModificacion();
        if (capacidadPersonas < 1 || capacidadPersonas > 8) {
            throw new IllegalArgumentException("Debe seleccionar entre 1 y 8 personas");
        }

        this.capacidadPersonas = capacidadPersonas;
    }

    public boolean isImpermeable() {
        return impermeable;
    }
    // VALIDA QUE SE PUEDA MODIFICAR LA IMPERMEABILIDAD DE LA CARPA
    public void setImpermeable(boolean impermeable) {
       validarModificacion();
        this.impermeable = impermeable;
    }
    //METODO PARA CALCULAR EL COSTO  DEL ARRIENDO DE UNA CARPA
    @Override
    public double calcularCosto() {
        double costo = getCantidadDias()*10000 ;

        if (isImpermeable()) {
            // CALCULAMOS EL COSTO  DEL ARRIENDO DE UNA CARPA Y SUMAMOS EL RECARGO DEL 20 %
            costo = costo + (costo * 0.20);
        }
        return costo;
    }
    // METODO PARA CALCULAR EL DESCUENTO DEL ARRIENDO
    @Override
    public double calcularDescuento() {
        double descuento = 0;
        if (getCantidadDias() >= 7) {
            descuento = calcularCosto()*0.05;
        }
        return descuento;
    }
}
