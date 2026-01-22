package entidades;

public class SalaPrivada extends Espaco {


    public SalaPrivada(int id, String nome, double valorHora) {
        super(id, nome, valorHora);
    }

    @Override
    public String getTipo() {
        return "Sala Privada";
    }

    @Override
    public String getDescricaoCompleta() {
        return super.toString() + " | Tipo: " + getTipo();
    }
}