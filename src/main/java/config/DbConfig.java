package config;

public class DbConfig {
    private final String url = "jdbc:mysql://localhost:3306/gestion_produits";
    private final String user = "root";
    private final String password = "";

    public String getUrl() {
        return url;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }
}