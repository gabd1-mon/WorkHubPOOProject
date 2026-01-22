package controle;

import entidades.Cliente;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import excecoes.*;

public class RepositorioClientes {


    // Chave: CPF | Valor: Objeto Cliente
    private HashMap<String, Cliente> clientes;


    private final String ARQUIVO = "clientes.dat";

    public RepositorioClientes() {
        this.clientes = new HashMap<>();
        carregarDados();
    }

    // Método para adicionar um cliente novo
    public void cadastrar(Cliente c) throws Exception {
        if (clientes.containsKey(c.getCpf())) {
            throw new ClienteJaCadastradoException(c.getCpf());
        }

        this.clientes.put(c.getCpf(), c);
        salvarDados();
    }

    // Retorna uma lista simples para exibirmos nos relatórios depois
    public List<Cliente> listarTodos() {
        return new ArrayList<>(clientes.values());
    }


    public Cliente buscarPorCpf(String cpf) {
        return clientes.get(cpf);
    }



    // Salva o HashMap inteiro no disco
    private void salvarDados() {
        try {
            FileOutputStream fos = new FileOutputStream(ARQUIVO);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(clientes);

            oos.close();
        } catch (IOException e) {
          throw new ErroSalvarDadosException();
        }
    }

    private void carregarDados() {
        File arquivo = new File(ARQUIVO);


        if (!arquivo.exists()) {
            return;
        }

        try {
            FileInputStream fis = new FileInputStream(arquivo);
            ObjectInputStream ois = new ObjectInputStream(fis);

            this.clientes = (HashMap<String, Cliente>) ois.readObject();

            ois.close();
        } catch (Exception e) {
            throw new ErroCarregarDadosException();
        }
    }
}