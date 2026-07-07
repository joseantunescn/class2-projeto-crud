package cotiinformatica.ConnectionFactories;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    // method to return the database connection
    public static Connection getConnection() throws Exception {

        var host = "jdbc:postgresql://localhost:5435/bd-clientes";
        var user = "coti";
        var pass = "coti";

        return DriverManager.getConnection(host, user, pass);
    }
}
