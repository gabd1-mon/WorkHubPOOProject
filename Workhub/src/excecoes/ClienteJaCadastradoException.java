package excecoes;

public class ClienteJaCadastradoException extends Exception {
    public ClienteJaCadastradoException(String cpf) {
        super("Erro: Já existe um cliente cadastrado com o CPF " + cpf);
    }
}