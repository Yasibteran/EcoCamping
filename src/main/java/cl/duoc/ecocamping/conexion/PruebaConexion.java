package cl.duoc.ecocamping.conexion;
import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {
    // METODO PRINCIPAL PARA PROBAR LA CONEXION

    public static void main(String[] args) {
        try {
            Connection conexion = Conexion.connection();
            System.out.println("Conexion exitosa");
            conexion.close();
        } catch (SQLException e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }
    }
}