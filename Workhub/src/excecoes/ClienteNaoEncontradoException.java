package excecoes;

public class ClienteNaoEncontradoException extends RuntimeException {
    public ClienteNaoEncontradoException(String cpf) {
        super("Erro: Cliente com CPF " + cpf + " não foi encontrado.");
    }
}
