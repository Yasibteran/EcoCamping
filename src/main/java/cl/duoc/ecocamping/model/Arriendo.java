package cl.duoc.ecocamping.model;

//CLASE ABSTRACTA QUE REPRESENTA UN ARRIENDO
public abstract class Arriendo {

    //ATRIBUTOS PRIVADOS DEL ARRIENDO

    private String codigo;
    private String marca;
    private String modelo;
    private int cantidadDias;
    private Cliente cliente;
    private String estado;

    // CONSTRUCTOR PARAMETRIZADO DE ARRIENDO

    public Arriendo(Cliente cliente, int cantidadDias, String modelo, String marca, String codigo) {
        // VALIDA LOS DATOS MEDIANTE SETTERS
        setCliente(cliente);
        setCantidadDias(cantidadDias);
        setModelo(modelo);
        setMarca(marca);
        //VALIDA EL FORMATO DEL CODIGO DE ARRIENDO
        if (codigo == null || !codigo.matches("ARR-[0-9]{4}")) {
            throw new IllegalArgumentException("El codigo debe tener el formato ARR-0000");
        }
        this.codigo = codigo;
        //TODO ARRIENDO NUEVO EMPIEZA EN ESTADO RESERVADO
        this.estado = "Reservado";
    }

    public String getMarca() {
        return marca;
    }
    // VALIDA QUE LA MARCA NO ESTE VACIA
    public void setMarca(String marca) {
        validarModificacion();

        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("La marca no puede estar vacia");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    // VALIDA QUE EL MODELO NO SE ENCUENTRE VACIO
    public void setModelo(String modelo) {
        validarModificacion();
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("Modelo no puede estar vacio");
        }
        this.modelo = modelo;
    }

    public int getCantidadDias() {
        return cantidadDias;
    }
    // VALIDA QUE LA CANTIDAD DE DIAS SEA ENTRE 1 Y 30
    public void setCantidadDias(int cantidadDias) {
        validarModificacion();
        if (cantidadDias < 1 || cantidadDias > 30) {
            throw new IllegalArgumentException("La cantidad de dias debe estar entre 1 y 30");
        }
        this.cantidadDias = cantidadDias;
    }

    public Cliente getCliente() {
        return cliente;
    }
    // VALIDA QUE EL ARRIENDO TENGA UN CLIENTE ASOCIADO
    public void setCliente(Cliente cliente) {
        validarModificacion();
        if (cliente == null) {
            throw new IllegalArgumentException("Debe seleccionar un cliente");
        }
        this.cliente = cliente;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getEstado() {
        return estado;
    }
    //METODO ABSTRACTO PARA CALCULAR EL COSTRO DEL ARRIENDO
    public abstract double calcularCosto();

    // METODO PARA AVANZAR AL SIGUIENTE ESTADO DE ARRIENDO
    public void avanzarEstado(){
        if ("Reservado".equals(estado)) {
            estado = "Arrendado";
        }else if ("Arrendado".equals(estado)) {
            estado = "Devuelto";
        } else {
            throw new IllegalStateException("El arriendo ya fue devuelto");
        }

    }
    //VALIDA QUE EL ARRIENDO NO SE ENCUENTRE DEVUELTO
    public void validarModificacion(){
        if ("Devuelto".equals(estado)) {
            throw new IllegalStateException("No se puede modificar un arriendo devuelto");
        }
    }
}
