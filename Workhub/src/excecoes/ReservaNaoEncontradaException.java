package excecoes;

public class ReservaNaoEncontradaException extends Exception {
    public ReservaNaoEncontradaException(int id) {
        super("Erro: Reserva com ID " + id + " não encontrada.");
    }
}