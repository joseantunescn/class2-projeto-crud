package cotiinformatica.repositories;

import cotiinformatica.ConnectionFactories.ConnectionFactory;
import cotiinformatica.entities.Cliente;

import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ClienteRepository {

    public void inserir(Cliente cliente) throws Exception {

        try (var connection = ConnectionFactory.getConnection()) {
            var statement = connection.prepareStatement("INSERT INTO clientes (id, nome, email, cpf, data_hora_cadastro) VALUES (?, ?, ?, ?, ?)");
            statement.setObject(1, cliente.getId());
            statement.setString(2, cliente.getNome());
            statement.setString(3, cliente.getEmail());
            statement.setString(4, cliente.getCpf());
            statement.setTimestamp(5, java.sql.Timestamp.valueOf(cliente.getDataHoraCadastro()));
            statement.execute();
        }
    }

    public List<Cliente> consultarTodos() throws Exception {
        try (var connection = ConnectionFactory.getConnection()) {
            var statement = connection.prepareStatement("SELECT * FROM clientes order by nome");
            var result = statement.executeQuery();

            var arrayList = new ArrayList<Cliente>();


            while (result.next()) {

                var cliente = new Cliente();

                cliente.setId((UUID) result.getObject("id"));
                cliente.setNome(result.getString("nome"));
                cliente.setEmail(result.getString("email"));
                cliente.setCpf(result.getString("cpf"));

                arrayList.add(cliente);

            }

            return arrayList;


        }

    }

    // method to update a client in the table
    public boolean atualizar(Cliente cliente) throws Exception {
        try (var connection = ConnectionFactory.getConnection()) {

            var statment = connection.prepareStatement(""" 
            update clientes set nome = ?, email = ?, cpf = ?, data_hora_cadastro = ? where id = ?""");

            statment.setString(1, cliente.getNome());
            statment.setString(2, cliente.getEmail());
            statment.setString(3, cliente.getCpf());
            statment.setTimestamp(4, java.sql.Timestamp.valueOf(cliente.getDataHoraAtualizacao  ()));
            statment.setObject(5, cliente.getId());
            return statment.executeUpdate() > 0;
        }


    }

    // method to delete a client in the table
    public boolean excluir(UUID id) throws Exception {
        try (var connection = ConnectionFactory.getConnection()) {

            var statment = connection.prepareStatement("delete from clientes where id = ?");

            statment.setObject(1, id);
            return statment.executeUpdate() > 0;
        }



    }
}


