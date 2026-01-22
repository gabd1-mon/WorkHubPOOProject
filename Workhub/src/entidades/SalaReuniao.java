package entidades;

public class SalaReuniao extends Espaco {
    private int capacidade;

    public SalaReuniao(int id, String nome, double valorHora, int  capacidade) {
        super(id, nome, valorHora);
        this.capacidade = capacidade;
    }

    @Override
    public String getTipo() {
        return "Sala de Reuniao";
    }

    @Override
    public String getDescricaoCompleta() {
        return super.toString() + " Tipo: " + getTipo() + "Capacidade: " + capacidade;
    }
}