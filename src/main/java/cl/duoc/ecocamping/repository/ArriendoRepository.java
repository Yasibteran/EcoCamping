package cl.duoc.ecocamping.repository;

import cl.duoc.ecocamping.dao.ArriendoDAO;
import cl.duoc.ecocamping.model.Arriendo;
import java.util.ArrayList;

public class ArriendoRepository {
    // ATRIBUTO PARA ACCEDER AL DAO
    private final ArriendoDAO dao;

    // CONSTRUCTOR DEL REPOSITORY
    public ArriendoRepository(ArriendoDAO dao) {
        this.dao = dao;
    }

    // REGISTRAR UN ARRIENDO
    public void insertar(Arriendo arriendo) {
        dao.insertar(arriendo);
    }

    // OBTENER TODOS LOS ARRIENDOS
    public ArrayList<Arriendo> obtenerTodos() {
        return dao.obtenerTodos();
    }

    // ACTUALIZAR UN ARRIENDO
    public void actualizar(Arriendo arriendo) {
        Arriendo actual = buscarPorCodigo(arriendo.getCodigo());

        actual.validarModificacion();

        // VALIDAMOS LOS CAMBIOS DE ESTADO
        String estadoActual = actual.getEstado();
        String estadoNuevo = arriendo.getEstado();

        if (estadoActual.equals("Reservado")
                && estadoNuevo.equals("Devuelto")) {
            throw new IllegalArgumentException(
                    "No se puede saltar un estado");
        }

        if (estadoActual.equals("Arrendado")
                && estadoNuevo.equals("Reservado")) {
            throw new IllegalArgumentException(
                    "No se puede retroceder de estado");
        }

        dao.actualizar(arriendo);
    }

    // ELIMINAR UN ARRIENDO
    public void eliminar(String codigo) {
        dao.eliminar(codigo);
    }
    // BUSCAR UN ARRIENDO POR CODIGO
    public Arriendo buscarPorCodigo(String codigo) {
        for (Arriendo arriendo : dao.obtenerTodos()) {
            if (arriendo.getCodigo().equals(codigo)) {
                return arriendo;
            }
        }

        throw new IllegalArgumentException("Arriendo no encontrado");
    }
}
