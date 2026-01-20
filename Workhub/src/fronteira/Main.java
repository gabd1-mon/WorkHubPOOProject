package fronteira;

import controle.AdministradorSistema;
import java.util.Scanner;

public class Main {

    // Instância única do sistema (O Cérebro)
    private static AdministradorSistema admin = new AdministradorSistema();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Instancia os sub-menus
        MenuClientes menuClientes = new MenuClientes();
        MenuEspacos menuEspacos = new MenuEspacos();
        MenuReservas menuReservas = new MenuReservas();
        MenuRelatorios menuRelatorios = new MenuRelatorios();

        System.out.println("=== SISTEMA WORKHUB INICIADO ===");

        while (true) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Gerenciar Clientes");
            System.out.println("2. Gerenciar Espaços");
            System.out.println("3. Nova Reserva");
            System.out.println("4. Relatórios");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");

            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    menuClientes.exibirMenu(admin, scanner);
                    break;
                case "2":
                    menuEspacos.exibirMenu(admin, scanner);
                    break;
                case "3":
                    menuReservas.exibirMenu(admin, scanner);
                    break;
                case "4":
                    menuRelatorios.exibirMenu(admin, scanner);
                    break;
                case "0":
                    System.out.println("Salvando dados e encerrando...");
                    return; // Sai do programa
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}