package entidades;

public class SalaPrivada extends Espaco {

    // Construtor
    public SalaPrivada(int id, String nome, double valorHora) {
        // "super" chama o construtor do pai (Espaco) para guardar esses dados lá
        super(id, nome, valorHora);
    }

    // --- Implementação dos Métodos Abstratos ---

    @Override
    public String getTipo() {
        return "Sala Privada";
    }

    @Override
    public String getDescricaoCompleta() {
        // Reaproveita o toString() do pai e adiciona o tipo
        return super.toString() + " | Tipo: " + getTipo();
    }
}