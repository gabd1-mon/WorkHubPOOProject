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

    // --- O CÉREBRO: Realizar Reserva com Validação ---
    public void realizarReserva(Reserva novaReserva) throws Exception {

        // Regra de Negócio: Verificar se o espaço já está ocupado naquele horário
        // Percorre todas as reservas que já existem
        for (Reserva rExistente : repoReservas.listarTodas()) {

            // 1. É o mesmo espaço?
            if (rExistente.getEspaco().getId() == novaReserva.getEspaco().getId()) {

                // 2. Os horários batem? (Lógica de Interseção de datas)
                // Se (NovoInicio < AntigoFim) E (NovoFim > AntigoInicio), então cruza!
                boolean choqueHorario = novaReserva.getDataHoraInicio().isBefore(rExistente.getDataHoraFim()) &&
                        novaReserva.getDataHoraFim().isAfter(rExistente.getDataHoraInicio());

                if (choqueHorario) {
                    throw new Exception("Erro: O espaço já está reservado para este horário!");
                }
            }
        }

        // Se passou pelo loop sem dar erro, pode salvar!
        repoReservas.cadastrar(novaReserva);
    }

    public List<Reserva> listarReservas() {
        return repoReservas.listarTodas();
    }

    public void cancelarReserva(int id) throws Exception {
        repoReservas.remover(id);
    }

    // --- MÉTODOS DE RELATÓRIOS ---

    // 1. Calcular Faturamento Total
    public double calcularFaturamentoTotal() {
        double total = 0;
        // Percorre todas as reservas e soma o valor final de cada uma
        for (Reserva r : repoReservas.listarTodas()) {
            total += r.calcularValorTotal();
        }
        return total;
    }

    // 2. Filtrar Reservas por Cliente (Retorna uma lista só daquele CPF)
    public List<Reserva> buscarReservasDoCliente(String cpf) {
        List<Reserva> listaFiltrada = new ArrayList<>();

        for (Reserva r : repoReservas.listarTodas()) {
            // Se o CPF da reserva for igual ao CPF buscado, adiciona na lista
            if (r.getCliente().getCpf().equals(cpf)) {
                listaFiltrada.add(r);
            }
        }
        return listaFiltrada;
    }

    // 3. Relatório de Espaço Mais Utilizado (Extra para nota máxima!)
    public String gerarRelatorioOcupacao() {
        String relatorio = "";

        // Vamos percorrer cada espaço cadastrado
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