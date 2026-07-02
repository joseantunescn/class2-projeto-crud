package cotiinformatica.repositories;

import cotiinformatica.entities.Cliente;

import java.sql.DriverManager;

public class ClienteRepository {

    private final String host;
    private final String user;
    private final String password;

    public ClienteRepository() {
        this.host = "jdbc:postgresql://localhost:5435/bd-clientes";
        this.user = "coti";
        this.password = "coti";
    }

    public void inserir(Cliente cliente) throws Exception {

        var connection = DriverManager.getConnection(host, user, password);
        var statement = connection.prepareStatement("INSERT INTO clientes (id, nome, email, cpf, data_hora_cadastro) VALUES (?, ?, ?, ?, ?)");
        statement.setObject(1, cliente.getId());
        statement.setString(2, cliente.getNome());
        statement.setString(3, cliente.getEmail());
        statement.setString(4, cliente.getCpf());
        statement.setTimestamp(5, java.sql.Timestamp.valueOf(cliente.getDataHoraCadastro()));
        statement.execute();
        connection.close();

    }

    public void consultarTodos() throws Exception {
        var connection = DriverManager.getConnection(host, user, password);
        var statement = connection.prepareStatement("SELECT * FROM clientes order by nome");
        var result = statement.executeQuery();
        while(result.next()) {
            System.out.println("ID: " + result.getObject("id"));
            System.out.println("Nome: " + result.getString("nome"));
            System.out.println("Email: " + result.getString("email"));
            System.out.println("CPF: " + result.getString("cpf"));
            System.out.println("Data e hora do cadastro: " + result.getTimestamp("data_hora_cadastro"));
            System.out.println("-----------------------------------");


        }

        connection.close();

    }

}
