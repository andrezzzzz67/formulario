import java.sql.Connection;
import java.sql.DriverManager;

public class conexion {

    private static final String URL = "jdbc:sqlite:clientes.db";

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
}