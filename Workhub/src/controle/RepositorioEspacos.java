package controle;

import entidades.Espaco;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import excecoes.*;

public class RepositorioEspacos {

    // Armazena qualquer filho de Espaco (EstacaoTrabalho, SalaReuniao, etc.)
    // Chave: ID (Integer) | Valor: Objeto Espaco
    private HashMap<Integer, Espaco> espacos;
    private final String ARQUIVO = "espacos.dat";

    public RepositorioEspacos() {
        this.espacos = new HashMap<>();
        carregarDados(); // Tenta ler o arquivo ao iniciar
    }

    public void cadastrar(Espaco e) throws Exception {
        // Verifica se já existe um espaço com esse ID
        if (espacos.containsKey(e.getId())) {
            throw new EspacoJaCadastradoException(e.getId());
        }

        this.espacos.put(e.getId(), e);
        salvarDados();
    }

    // Busca rápida pelo ID
    public Espaco buscarPorId(int id) {
        return espacos.get(id);
    }

    // Retorna lista para relatórios
    public List<Espaco> listarTodos() {
        return new ArrayList<>(espacos.values());
    }

    // --- Parte de Arquivos (Igualzinho ao Slide Aula 15) ---

    private void salvarDados() {
        try {
            FileOutputStream fos = new FileOutputStream(ARQUIVO);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(espacos);
            oos.close();
        } catch (IOException e) {
            throw new ErroSalvarDadosException();
        }
    }

    @SuppressWarnings("unchecked")
    private void carregarDados() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()){
            return;
        }

        try {
            FileInputStream fis = new FileInputStream(arquivo);
            ObjectInputStream ois = new ObjectInputStream(fis);
            this.espacos = (HashMap<Integer, Espaco>) ois.readObject();
            ois.close();
        } catch (Exception e) {
            throw new ErroCarregarDadosException();
        }
    }
}