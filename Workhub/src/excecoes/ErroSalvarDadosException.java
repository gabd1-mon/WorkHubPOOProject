package excecoes;

public class ErroSalvarDadosException extends RuntimeException {
    public ErroSalvarDadosException() {
        super("Erro ao salvar dados");
    }
}
