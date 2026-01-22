package entidades;

public class EstacaoTrabalho extends Espaco {


    public EstacaoTrabalho(int id, String nome, double valorHora) {
        super(id, nome, valorHora);
    }


    @Override
    public String getTipo() {
        return "Estação de Trabalho";
    }

    @Override
    public String getDescricaoCompleta() {
        return super.toString() + " | Tipo: " + getTipo();
    }
}