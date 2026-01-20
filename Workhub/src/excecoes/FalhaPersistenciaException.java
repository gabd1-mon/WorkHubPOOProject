package excecoes;

public class FalhaPersistenciaException extends Exception {
    public FalhaPersistenciaException(String mensagem) {
        super("Erro de Arquivo: " + mensagem);
    }
}