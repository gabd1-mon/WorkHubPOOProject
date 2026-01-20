package fronteira;

import controle.AdministradorSistema;
import entidades.Reserva;
import java.util.List;
import java.util.Scanner;

public class MenuRelatorios {

    public void exibirMenu(AdministradorSistema admin, Scanner scanner) {
        System.out.println("\n--- RELATÓRIOS GERENCIAIS ---");
        System.out.println("1. Faturamento Total");
        System.out.println("2. Histórico por Cliente");
        System.out.println("3. Ocupação dos Espaços");
        System.out.println("4. Voltar");
        System.out.print("Escolha: ");

        String op = scanner.nextLine();

        try {
            if (op.equals("1")) {
                double faturamento = admin.calcularFaturamentoTotal();
                System.out.println("\n=== FINANCEIRO ===");
                System.out.printf("Receita Total Bruta: R$ %.2f%n", faturamento);
                System.out.println("Total de Reservas: " + admin.listarReservas().size());

            } else if (op.equals("2")) {
                System.out.print("Digite o CPF do cliente: ");
                String cpf = scanner.nextLine();

                List<Reserva> historico = admin.buscarReservasDoCliente(cpf);

                if (historico.isEmpty()) {
                    System.out.println(">> Nenhuma reserva encontrada para este CPF.");
                } else {
                    System.out.println("\n=== HISTÓRICO DO CLIENTE ===");
                    for (Reserva r : historico) {
                        System.out.println(r.toString());
                    }
                }

            } else if (op.equals("3")) {
                System.out.println("\n=== ESTATÍSTICAS DE OCUPAÇÃO ===");
                // Chama aquele método que criamos no passo anterior
                System.out.println(admin.gerarRelatorioOcupacao());
            }

        } catch (Exception e) {
            System.out.println("Erro ao gerar relatório: " + e.getMessage());
        }
    }
}