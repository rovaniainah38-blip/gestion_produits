package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnexion {
    private static Connection connection = null;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                DbConfig config = new DbConfig();

                connection = DriverManager.getConnection(
                        config.getUrl(),
                        config.getUser(),
                        config.getPassword()
                );
                System.out.println("Connexion à la base de données réussie !");
            } catch (ClassNotFoundException e) {
                throw new SQLException("Driver MySQL non trouvé (mysql-connector-j).", e);
            }
        }
        return connection;
    }
}