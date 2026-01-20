package excecoes;

public class EspacoIndisponivelException extends Exception {
    public EspacoIndisponivelException() {
        super("Erro: Este espaço já está reservado para o horário solicitdo.");
    }
}