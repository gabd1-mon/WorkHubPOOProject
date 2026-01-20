package excecoes;

public class ErroCarregarDadosException extends RuntimeException {
    public ErroCarregarDadosException() {

        super("Erro ao carregar dados");
    }
}
