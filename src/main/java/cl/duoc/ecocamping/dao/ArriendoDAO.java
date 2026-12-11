package cl.duoc.ecocamping.dao;
import cl.duoc.ecocamping.model.Arriendo;
import java.util.ArrayList;

public interface ArriendoDAO {

    //METODO PARA INSERTAR UN ARRIENDO
    void insertar(Arriendo arriendo);

    // METODO PARA OBTENER TODOS LOS ARRIENDOS
    ArrayList<Arriendo> obtenerTodos();

    // METODO PARA ACTUALIZAR UN ARRIENDO
    void actualizar(Arriendo arriendo);

    // METODO PARA ELIMINAR UN ARRIENDO
    void eliminar(String codigo);

}
