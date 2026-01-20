package fronteira;

import controle.AdministradorSistema;
import entidades.Cliente;
import entidades.Espaco;
import entidades.Reserva;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class MenuReservas {

    private DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public void exibirMenu(AdministradorSistema admin, Scanner scanner) {
        System.out.println("\n--- GESTÃO DE RESERVAS ---");
        System.out.println("1. Nova Reserva");
        System.out.println("2. Cancelar Reserva"); // <--- Opção Nova
        System.out.println("3. Voltar");
        System.out.print("Escolha: ");

        String op = scanner.nextLine();

        if (op.equals("1")) {
            cadastrarReserva(admin, scanner);
        } else if (op.equals("2")) {
            cancelarReserva(admin, scanner); // <--- Chama o método novo
        }
    }

    // --- Lógica de Cadastro (que você já tinha) ---
    private void cadastrarReserva(AdministradorSistema admin, Scanner scanner) {
        try {
            System.out.println("\n--- NOVA RESERVA ---");
            System.out.print("CPF do Cliente: ");
            String cpf = scanner.nextLine();
            Cliente cliente = admin.buscarCliente(cpf);

            System.out.print("ID do Espaço: ");
            int idEspaco = Integer.parseInt(scanner.nextLine());
            Espaco espaco = admin.buscarEspaco(idEspaco);
            if (espaco == null) throw new Exception("Espaço não encontrado.");

            System.out.println("Digite as datas (ex: 25/10/2025 14:00)");
            System.out.print("Início: ");
            String strInicio = scanner.nextLine();
            LocalDateTime inicio = LocalDateTime.parse(strInicio, formatador);

            System.out.print("Fim: ");
            String strFim = scanner.nextLine();
            LocalDateTime fim = LocalDateTime.parse(strFim, formatador);

            int idReserva = (int)(Math.random() * 10000);
            Reserva r = new Reserva(idReserva, cliente, espaco, inicio, fim);

            admin.realizarReserva(r);

            System.out.println(">> SUCESSO! Reserva realizada (ID: " + idReserva + ")");
            System.out.printf(">> Valor Total: R$ %.2f%n", r.calcularValorTotal());

        } catch (Exception e) {
            System.out.println(">> FALHA NA RESERVA: " + e.getMessage());
        }
    }

    // --- Lógica de Cancelamento (NOVA) ---
    private void cancelarReserva(AdministradorSistema admin, Scanner scanner) {
        System.out.println("\n--- CANCELAR RESERVA ---");
        System.out.print("Digite o ID da Reserva que deseja cancelar: ");

        try {
            int id = Integer.parseInt(scanner.nextLine());

            admin.cancelarReserva(id);

            System.out.println(">> SUCESSO: Reserva #" + id + " foi cancelada e removida.");

        } catch (NumberFormatException e) {
            System.out.println(">> Erro: O ID deve ser um número.");
        } catch (Exception e) {
            System.out.println(">> ERRO: " + e.getMessage());
        }
    }
}