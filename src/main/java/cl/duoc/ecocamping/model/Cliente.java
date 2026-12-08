package cl.duoc.ecocamping.model;

public class Cliente {
    //ATRIBUTOS PRIVADOS DEL CLIENTE
    private String codigo;
    private String nombreCompleto;
    private String telefono;

    //CONSTRUCTOR PARAMETRIZADO PARA CREAR UN CLIENTE
    public Cliente(String codigo, String nombreCompleto, String telefono) {
        setCodigo(codigo);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
    }

    // GETTERS Y SETTERS
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio");
        }
        this.codigo = codigo;
    }

    public String getNombreCompleto() {
        return nombreCompleto;

    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }
    // VALIDA QUE EL TELEFONO TENGA 9 DIGITOS
    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.matches("[0-9]{9}")) {
            throw new IllegalArgumentException("El telefono debe tener 9 digitos");
        }
        this.telefono = telefono;
    }
    // METODO QUE REPRESENTA LOS DATOS DEL CLIENTE COMO TEXTO
    @Override
    public String toString() {
        return "Cliente{" +
                "codigo='" + codigo + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
