package fronteira;

import controle.AdministradorSistema;
import entidades.*;
import java.util.Scanner;

public class MenuEspacos {

    public void exibirMenu(AdministradorSistema admin, Scanner scanner) {
        System.out.println("\n--- GESTÃO DE ESPAÇOS ---");
        System.out.println("1. Cadastrar Estação de Trabalho");
        System.out.println("2. Cadastrar Sala de Reunião");
        System.out.println("3. Sala Privada");
        System.out.println("4. Cadastrar Auditorio");
        System.out.println("5. Listar Espaços");
        System.out.println("6. Voltar");
        System.out.print("Escolha: ");

        String op = scanner.nextLine();

        try {
            if (op.equals("1") || op.equals("2") || op.equals("3")) {
                System.out.print("ID (Número): ");
                int id = Integer.parseInt(scanner.nextLine());

                System.out.print("Nome do Espaço: ");
                String nome = scanner.nextLine();

                System.out.print("Valor por Hora: ");
                double valor = Double.parseDouble(scanner.nextLine());

                if (op.equals("1")) {
                    Espaco e = new EstacaoTrabalho(id, nome, valor);
                    admin.cadastrarEspaco(e);
                    System.out.println(">> Sucesso: Estação de Trabalho criada!");

                } if (op.equals("2")) {
                    System.out.print("Capacidade de Pessoas: ");
                    int capacidade = Integer.parseInt(scanner.nextLine());

                    Espaco sala = new SalaReuniao(id, nome, valor, capacidade);
                    admin.cadastrarEspaco(sala);
                    System.out.println(">> Sucesso: Sala de Reunião criada!");
                }
                if (op.equals("3")) {
                    Espaco salaPri = new SalaPrivada(id, nome, valor);
                    admin.cadastrarEspaco(salaPri);
                    System.out.println(">> Sucesso: Sala Privada criada!");

                }
                else if (op.equals("4")) {
                    Espaco auditorio = new Auditorio(id, nome, valor);
                    admin.cadastrarEspaco(auditorio);
                    System.out.println(">> Sucesso: Auditorio criada!");
                }

            } else if (op.equals("5")) {
                System.out.println("\n--- Lista de Espaços ---");
                // Aqui o Polimorfismo brilha: ele lista Estações e Salas misturadas
                for (Espaco e : admin.listarEspacos()) {
                    System.out.println(e.getDescricaoCompleta());
                }
            }

        } catch (NumberFormatException e) {
            System.out.println(">> Erro: Digite números válidos para ID, Valor ou Capacidade.");
        } catch (Exception e) {
            System.out.println(">> ERRO: " + e.getMessage());
        }
    }
}