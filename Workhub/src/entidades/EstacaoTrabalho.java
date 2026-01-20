package entidades;

public class EstacaoTrabalho extends Espaco {

    // Construtor
    public EstacaoTrabalho(int id, String nome, double valorHora) {
        // "super" chama o construtor do pai (Espaco) para guardar esses dados lá
        super(id, nome, valorHora);
    }

    // --- Implementação dos Métodos Abstratos ---

    @Override
    public String getTipo() {
        return "Estação de Trabalho";
    }

    @Override
    public String getDescricaoCompleta() {
        // Reaproveita o toString() do pai e adiciona o tipo
        return super.toString() + " | Tipo: " + getTipo();
    }
}