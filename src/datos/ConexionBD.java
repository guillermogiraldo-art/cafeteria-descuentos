package datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Persistencia (UNIDAD III): conexión JDBC a SQLite con try-with-resources. */
public class ConexionBD {
    private static final String DRIVER = "org.sqlite.JDBC";
    private static final String URL = "jdbc:sqlite:cafeteria.db";

    /** Intenta conectar y ejecutar una consulta simple. Devuelve un mensaje para mostrar en la GUI. */
    public String probarConexion() {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            return "ERROR: no se encontró el driver JDBC de SQLite (" + DRIVER + ").\n"
                 + "Agregue sqlite-jdbc.jar al classpath.";
        }

        // try-with-resources: Connection, Statement y ResultSet se cierran automáticamente
        try (Connection conexion = DriverManager.getConnection(URL);
             Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery("SELECT sqlite_version()")) {
            String version = rs.next() ? rs.getString(1) : "desconocida";
            return "Conexión exitosa a SQLite (versión " + version + ").";
        } catch (SQLException e) {
            return "ERROR de base de datos: " + e.getMessage();
        }
    }
}
