package cotiinformatica.controllers;

import cotiinformatica.entities.Cliente;
import cotiinformatica.repositories.ClienteRepository;

import java.util.Scanner;

public class ClienteController {

    private final Scanner scanner;

    public ClienteController() {
        this.scanner = new Scanner(System.in);
    }

    public void cadastrarCliente() {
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
            clienteRepository.consultarTodos();
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar cliente: " + e.getMessage());
        }
    }

}
