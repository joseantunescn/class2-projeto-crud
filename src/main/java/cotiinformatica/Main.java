package cotiinformatica;

import cotiinformatica.controllers.ClienteController;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        System.out.println("\nSISTEMA DE GERENCIAMENTO DE CLIENTES\n");
        System.out.println("1) CADASTRAR CLIENTE");
        System.out.println("2) ATUALIZAR CLIENTE");
        System.out.println("3) EXCLUIR CLIENTE");
        System.out.println("4) LISTA DE CLIENTES");
        System.out.println("0) EXIT");

        var scanner = new Scanner(System.in);


        var clienteController = new ClienteController();

        int option = -1;
        while (option != 0) {
            System.out.println("Digite a opção desejada:");
            option = Integer.parseInt(scanner.nextLine());
            switch (option) {
                case 1:
                    clienteController.cadastrarCliente();
                    break;
                case 2:
                    clienteController.atualizarCliente();
                    break;
                case 3:
                    clienteController.excluirCliente();
                    break;
                case 4:
                    clienteController.listarAllClientes();
                    break;
                default:
                    System.out.println("OPCAO INVALIDA");
                    break;
            }


        }
    }
}
