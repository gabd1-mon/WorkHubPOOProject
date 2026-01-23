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
        System.out.println("2. Cancelar Reserva");
        System.out.println("3. Voltar");
        System.out.print("Escolha: ");

        String op = scanner.nextLine();

        if (op.equals("1")) {
            cadastrarReserva(admin, scanner);
        } else if (op.equals("2")) {
            cancelarReserva(admin, scanner);
        }
    }

    // --- CADASTRO (ID DA RESERVA É AUTOMÁTICO) ---
    private void cadastrarReserva(AdministradorSistema admin, Scanner scanner) {
        try {
            System.out.println("\n--- NOVA RESERVA ---");

            // 1. Identifica o Cliente
            System.out.print("CPF do Cliente: ");
            String cpf = scanner.nextLine();
            Cliente cliente = admin.buscarCliente(cpf);
            // Se o buscarCliente lançar exceção, ele já pula pro catch lá embaixo

            // 2. O Usuário ESCOLHE o espaço (Manual)
            System.out.print("ID do Espaço desejado: ");
            int idEspaco = Integer.parseInt(scanner.nextLine());
            Espaco espaco = admin.buscarEspaco(idEspaco);
            if (espaco == null) throw new Exception("Espaço não encontrado.");

            // 3. Datas
            System.out.println("Digite as datas (ex: 25/10/2025 14:00)");
            System.out.print("Início: ");
            String strInicio = scanner.nextLine();
            LocalDateTime inicio = LocalDateTime.parse(strInicio, formatador);

            System.out.print("Fim: ");
            String strFim = scanner.nextLine();
            LocalDateTime fim = LocalDateTime.parse(strFim, formatador);

            // 4. SISTEMA GERA O ID DA RESERVA (Automático)
            int idReserva = (int)(Math.random() * 10000); // Gera número entre 0 e 9999

            Reserva r = new Reserva(idReserva, cliente, espaco, inicio, fim);
            admin.realizarReserva(r);

            // Mostra o "Ticket" para o usuário
            System.out.println(">> SUCESSO! Reserva realizada.");
            System.out.println(">> ANOTE O NÚMERO DA RESERVA: " + idReserva); // Importante mostrar!
            System.out.printf(">> Valor Total: R$ %.2f%n", r.calcularValorTotal());

        } catch (Exception e) {
            System.out.println(">> FALHA NA RESERVA: " + e.getMessage());
        }
    }


    private void cancelarReserva(AdministradorSistema admin, Scanner scanner) {
        System.out.println("\n--- CANCELAR RESERVA ---");
        System.out.print("Digite o ID da Reserva que deseja cancelar: ");

        try {
            int id = Integer.parseInt(scanner.nextLine());

            admin.cancelarReserva(id);

            System.out.println(">> SUCESSO: Reserva #" + id + " foi cancelada.");

        } catch (NumberFormatException e) {
            System.out.println(">> Erro: O ID deve ser apenas números.");
        } catch (Exception e) {
            System.out.println(">> ERRO: " + e.getMessage());
        }
    }
}