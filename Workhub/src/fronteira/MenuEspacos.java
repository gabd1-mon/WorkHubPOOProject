package fronteira;

import controle.AdministradorSistema;
import entidades.Espaco;
import entidades.EstacaoTrabalho;
import java.util.Scanner;

public class MenuEspacos {

    public void exibirMenu(AdministradorSistema admin, Scanner scanner) {
        System.out.println("\n--- GESTÃO DE ESPAÇOS ---");
     //Falta criar Cadastrar Sala Reuniao e
        System.out.println("1. Cadastrar Estação de Trabalho");
        System.out.println("2. Listar Espaços");
        System.out.println("3. Voltar");
        System.out.print("Escolha: ");

        String op = scanner.nextLine();

        try {
            if (op.equals("1")) {
                System.out.print("ID (Número): ");
                int id = Integer.parseInt(scanner.nextLine());
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Valor por Hora: ");
                double valor = Double.parseDouble(scanner.nextLine());

                // Aqui estamos criando uma Estação, mas poderíamos criar Menu para SalaReuniao também
                Espaco e = new EstacaoTrabalho(id, nome, valor);
                admin.cadastrarEspaco(e);
                System.out.println(">> Sucesso: Espaço criado!");

            } else if (op.equals("2")) {
                System.out.println("\n--- Lista de Espaços ---");
                for (Espaco e : admin.listarEspacos()) {
                    System.out.println(e.getDescricaoCompleta());
                }
            }
        } catch (NumberFormatException e) {
            System.out.println(">> Erro: Digite um número válido para ID ou Valor.");
        } catch (Exception e) {
            System.out.println(">> ERRO: " + e.getMessage());
        }
    }
}