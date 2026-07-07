package cotiinformatica.controllers;

import cotiinformatica.entities.Cliente;
import cotiinformatica.repositories.ClienteRepository;

import java.util.Scanner;
import java.util.UUID;

public class ClienteController {

    private final Scanner scanner;

    public ClienteController() {
        this.scanner = new Scanner(System.in);
    }

    public void cadastrarCliente() {

        System.out.println("\nCADASTRO DE CLIENTE\n");

        var cliente = new Cliente();

        System.out.println("Digite o nome do cliente:");
        cliente.setNome(scanner.nextLine());
        System.out.println("Digite o email do cliente:");
        cliente.setEmail(scanner.nextLine());
        System.out.println("Digite o CPF do cliente:");
        cliente.setCpf(scanner.nextLine());

        var clienteRepository = new ClienteRepository();
        try {
            clienteRepository.inserir(cliente);
            System.out.println("Cliente cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar cliente: " + e.getMessage());
        }
    }

    public void atualizarCliente() {

        System.out.println("\nATUALIZACAO DE CLIENTE\n");


        var cliente = new Cliente();

        System.out.println("Digite o ID do cliente:");
        cliente.setId(UUID.fromString(scanner.nextLine()));
        System.out.println("Digite o nome do cliente:");
        cliente.setNome(scanner.nextLine());
        System.out.println("Digite o email do cliente:");
        cliente.setEmail(scanner.nextLine());
        System.out.println("Digite o CPF do cliente:");
        cliente.setCpf(scanner.nextLine());

        cliente.setDataHoraAtualizacao(java.time.LocalDateTime.now());

        var clienteRepository = new ClienteRepository();

        try {
            if(clienteRepository.atualizar(cliente)) {
                System.out.println("Cliente atualizado com sucesso!");
            }
            else {
                System.out.println("Cliente não encontrado!");
            }
        } catch (Exception e) {
            System.out.println("Erro ao atualizar cliente: " + e.getMessage());
        }
    }

    public void excluirCliente() {

        System.out.println("\nEXCLUSAO DE CLIENTE\n");


        var cliente = new Cliente();

        System.out.println("Digite o ID do cliente:");
        var id = UUID.fromString(scanner.nextLine());


        var clienteRepository = new ClienteRepository();

        try {
            if(clienteRepository.excluir(id)) {
                System.out.println("Cliente excluido com sucesso!");
            }
            else {
                System.out.println("Cliente não encontrado!");
            }
        } catch (Exception e) {
            System.out.println("Erro ao excluir cliente: " + e.getMessage());
        }
    }

    public void listarAllClientes() {

        System.out.println("\nLISTA DE CLIENTES\n");

        var clienteRepository = new ClienteRepository();

        try {

            for ( var cliente : clienteRepository.consultarTodos()) {

                System.out.println("ID: " + cliente.getId() + "\nNome: " + cliente.getNome() + "\nEmail: " + cliente.getEmail() + "\nCPF: " + cliente.getCpf() + "\nData de Cadastro: " + cliente.getDataHoraCadastro() + "\nData de Atualizacao: " + cliente.getDataHoraAtualizacao() + "\n");

            }

        }
        catch (Exception e) {
            System.out.println("Erro ao listar clientes: " + e.getMessage());
        }

    }


}
