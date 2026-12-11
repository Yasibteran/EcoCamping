package cl.duoc.ecocamping.dao;

import cl.duoc.ecocamping.model.Cliente;
import java.util.ArrayList;

public interface ClienteDAO {
    //METODO PARA INSERTAR UN CLIENTE
    void insertar(Cliente cliente);

    // METODO PARA OBTENER TODOS LOS CLIENTES
    ArrayList<Cliente> obtenerTodos();

    // METODO PARA ACTUALIZAR UN CLIENTE
    void actualizar(Cliente cliente);

    // METODO PARA ELIMINAR UN CLIENTE
    void eliminar(String codigo);
}
