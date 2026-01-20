package excecoes;

public class EspacoJaCadastradoException extends Exception {
    public EspacoJaCadastradoException(int id) {
        super("Erro: Já existe um espaço cadastrado com o ID " + id);
    }
}