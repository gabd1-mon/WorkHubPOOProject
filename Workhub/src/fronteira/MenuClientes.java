package fronteira;

import controle.AdministradorSistema;
import entidades.Cliente;
import java.util.Scanner;

public class MenuClientes {

    public void exibirMenu(AdministradorSistema admin, Scanner scanner) {
        System.out.println("\n--- GESTÃO DE CLIENTES ---");
        System.out.println("1. Cadastrar Cliente");
        System.out.println("2. Listar Clientes");
        System.out.println("3. Voltar");
        System.out.print("Escolha: ");

        String op = scanner.nextLine();

        try {
            if (op.equals("1")) {
                System.out.print("CPF: ");
                String cpf = scanner.nextLine();
                System.out.print("Nome: ");
                String nome = scanner.nextLine();

                // Criação e Cadastro
                Cliente c = new Cliente(cpf, nome, "email@padrao.com", "0000-0000");
                admin.cadastrarCliente(c);
                System.out.println(">> Sucesso: Cliente cadastrado!");

            } else if (op.equals("2")) {
                System.out.println("\n--- Lista de Clientes ---");
                for (Cliente c : admin.listarClientes()) {
                    System.out.println(c);
                }
            }
        } catch (Exception e) {
            System.out.println(">> ERRO: " + e.getMessage());
        }
    }
}