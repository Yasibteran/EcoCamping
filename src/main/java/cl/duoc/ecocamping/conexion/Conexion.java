package cl.duoc.ecocamping.conexion;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    //DATOS DE CONEXION A MYSQL
    private static final String URL = "jdbc:mysql://localhost:3306/ecocamping";
    private static final String USUARIO = "root";
    private static final String CLAVE = System.getenv("MYSQL_CLAVE");
    //METODO PARA CONECTAR A MYSQL
    public static Connection connection() throws SQLException{
        return DriverManager.getConnection(URL,USUARIO,CLAVE);
    }
}
