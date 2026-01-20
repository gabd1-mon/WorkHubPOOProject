package controle;

import entidades.Reserva;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class RepositorioReservas {

    // Chave: ID da Reserva (Integer) | Valor: Objeto Reserva
    private HashMap<Integer, Reserva> reservas;
    private final String ARQUIVO = "reservas.dat";

    public RepositorioReservas() {
        this.reservas = new HashMap<>();
        carregarDados();
    }

    public void cadastrar(Reserva r) throws Exception {
        if (reservas.containsKey(r.getId())) {
            throw new Exception("Erro: Já existe uma reserva com o ID " + r.getId());
        }

        this.reservas.put(r.getId(), r);
        salvarDados();
    }

    public List<Reserva> listarTodas() {
        return new ArrayList<>(reservas.values());
    }

    // Método extra: Vai ser útil para cancelar uma reserva depois
    public void remover(int id) throws Exception {
        if (!reservas.containsKey(id)) {
            throw new Exception("Reserva não encontrada para cancelamento.");
        }
        reservas.remove(id);
        salvarDados(); // Atualiza o arquivo removendo a reserva
    }

    // --- Persistência (Igual aos anteriores) ---

    private void salvarDados() {
        try {
            FileOutputStream fos = new FileOutputStream(ARQUIVO);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(reservas);
            oos.close();
        } catch (IOException e) {
            System.out.println("Erro ao salvar reservas: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void carregarDados() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) return;

        try {
            FileInputStream fis = new FileInputStream(arquivo);
            ObjectInputStream ois = new ObjectInputStream(fis);
            this.reservas = (HashMap<Integer, Reserva>) ois.readObject();
            ois.close();
        } catch (Exception e) {
            System.out.println("Erro ao carregar reservas: " + e.getMessage());
        }
    }
}