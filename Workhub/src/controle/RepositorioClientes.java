package controle;

import entidades.Cliente;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import excecoes.*;

public class RepositorioClientes {

    // O "Banco de Dados" na memória
    // Chave: CPF (String) | Valor: Objeto Cliente
    private HashMap<String, Cliente> clientes;

    // Nome do arquivo onde vamos salvar (Baseado no slide POO-Aula15)
    private final String ARQUIVO = "clientes.dat";

    public RepositorioClientes() {
        this.clientes = new HashMap<>();
        carregarDados(); // Tenta ler o arquivo assim que o sistema liga
    }

    // Método para adicionar um cliente novo
    public void cadastrar(Cliente c) throws Exception {
        if (clientes.containsKey(c.getCpf())) {
            throw new ClienteJaCadastradoException(c.getCpf());
        }

        this.clientes.put(c.getCpf(), c); // Salva na memória
        salvarDados(); // Salva no arquivo imediatamente (Regra do PDF) [cite: 217]
    }

    // Retorna uma lista simples para exibirmos nos relatórios depois
    public List<Cliente> listarTodos() {
        return new ArrayList<>(clientes.values());
    }

    // Busca um cliente específico pelo CPF
    public Cliente buscarPorCpf(String cpf) {
        return clientes.get(cpf);
    }

    // --- Parte de Arquivos (Baseado no slide POO-Aula15) ---

    // Salva o HashMap inteiro no disco [cite: 102]
    private void salvarDados() {
        try {
            // Cria o fluxo de saída para o arquivo
            FileOutputStream fos = new FileOutputStream(ARQUIVO);
            // Cria o serializador de objetos (Slide pág 11) [cite: 284]
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            // Escreve o MAPA inteiro de uma vez só!
            oos.writeObject(clientes);

            oos.close();
        } catch (IOException e) {
          throw new ErroSalvarDadosException();
        }
    }

    // Lê o arquivo do disco para a memória [cite: 216]
    @SuppressWarnings("unchecked")
    private void carregarDados() {
        File arquivo = new File(ARQUIVO);

        // Se o arquivo não existir (primeira vez que roda), não faz nada
        if (!arquivo.exists()) {
            return;
        }

        try {
            // Cria o fluxo de entrada (Slide pág 12) [cite: 282]
            FileInputStream fis = new FileInputStream(arquivo);
            ObjectInputStream ois = new ObjectInputStream(fis);

            // Lê o objeto e converte (cast) de volta para HashMap
            this.clientes = (HashMap<String, Cliente>) ois.readObject();

            ois.close();
        } catch (Exception e) {
            throw new ErroCarregarDadosException();
        }
    }
}