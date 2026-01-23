package excecoes;

public class EscreveuErradoException extends RuntimeException {
    public EscreveuErradoException() {
        super("Voce escreveu alguma coisa esrada");
    }
}
