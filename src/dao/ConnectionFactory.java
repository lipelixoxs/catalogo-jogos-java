package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    public Connection conectar() throws SQLException {
        String url = System.getenv().getOrDefault("DB_URL", "jdbc:postgresql://localhost:5432/lojadegames");
        String usuario = System.getenv().getOrDefault("DB_USER", "postgres");
        String senha = System.getenv("DB_PASSWORD");
        if (senha == null) {
            throw new SQLException("Defina DB_PASSWORD antes de executar.");
        }
        return DriverManager.getConnection(url, usuario, senha);
    }
}