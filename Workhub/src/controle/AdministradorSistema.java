package controle;

import entidades.*; // Importa todas as entidades (Cliente, Espaco, Reserva)
import excecoes.*;

import java.util.ArrayList;
import java.util.List;

public class AdministradorSistema {

    // O Gerente tem acesso a todas as gavetas (Repositórios)
    private RepositorioClientes repoClientes;
    private RepositorioEspacos repoEspacos;
    private RepositorioReservas repoReservas;

    public AdministradorSistema() {
        // Ao ligar o sistema, ele abre as gavetas (carrega os arquivos)
        this.repoClientes = new RepositorioClientes();
        this.repoEspacos = new RepositorioEspacos();
        this.repoReservas = new RepositorioReservas();
    }

    // --- Gerenciamento de Clientes (Passa direto para o repositório) ---
    public void cadastrarCliente(Cliente c) throws Exception {
        repoClientes.cadastrar(c);
    }

    public List<Cliente> listarClientes() {
        return repoClientes.listarTodos();
    }

    public Cliente buscarCliente(String cpf) {
       Cliente c = repoClientes.buscarPorCpf(cpf);
        if (c == null) {
            // AQUI ESTÁ O SEGREDO: Se não achou, LANÇA O ERRO!
            throw new ClienteNaoEncontradoException(cpf);
        }

        return c;
    }

    // --- Gerenciamento de Espaços ---
    public void cadastrarEspaco(Espaco e) throws Exception {
        repoEspacos.cadastrar(e);
    }

    public List<Espaco> listarEspacos() {
        return repoEspacos.listarTodos();
    }

    public Espaco buscarEspaco(int id) {
        return repoEspacos.buscarPorId(id);
    }


    public void realizarReserva(Reserva novaReserva) throws Exception {

        for (Reserva rExistente : repoReservas.listarTodas()) {


            if (rExistente.getEspaco().getId() == novaReserva.getEspaco().getId()) {


                boolean choqueHorario = novaReserva.getDataHoraInicio().isBefore(rExistente.getDataHoraFim()) &&
                        novaReserva.getDataHoraFim().isAfter(rExistente.getDataHoraInicio());

                if (choqueHorario) {
                    throw new Exception("Erro: O espaço já está reservado para este horário!");
                }
            }
        }


        repoReservas.cadastrar(novaReserva);
    }

    public List<Reserva> listarReservas() {
        return repoReservas.listarTodas();
    }

    public void cancelarReserva(int id) throws Exception {
        repoReservas.remover(id);
    }



    // 1. Calcular Faturamento Total
    public double calcularFaturamentoTotal() {
        double total = 0;
        for (Reserva r : repoReservas.listarTodas()) {
            total += r.calcularValorTotal();
        }
        return total;
    }

    // 2. Filtrar Reservas por Cliente (Retorna uma lista só daquele CPF)
    public List<Reserva> buscarReservasDoCliente(String cpf) {
        List<Reserva> listaFiltrada = new ArrayList<>();

        for (Reserva r : repoReservas.listarTodas()) {
            if (r.getCliente().getCpf().equals(cpf)) {
                listaFiltrada.add(r);
            }
        }
        return listaFiltrada;
    }

    // 3. Relatório de Espaço Mais Utilizado
    public String gerarRelatorioOcupacao() {
        String relatorio = "";

        for (Espaco e : repoEspacos.listarTodos()) {
            int contagem = 0;
            // Para cada espaço, conta quantas vezes ele aparece nas reservas
            for (Reserva r : repoReservas.listarTodas()) {
                if (r.getEspaco().getId() == e.getId()) {
                    contagem++;
                }
            }
            relatorio += "Espaço: " + e.getNome() + " | Total Reservas: " + contagem + "\n";
        }
        return relatorio;
    }
}