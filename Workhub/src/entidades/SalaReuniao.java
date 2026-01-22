package entidades;

public class SalaReuniao extends Espaco {


    public SalaReuniao(int id, String nome, double valorHora) {
        super(id, nome, valorHora);
    }

    @Override
    public String getTipo() {
        return "Sala de Reuniao";
    }

    @Override
    public String getDescricaoCompleta() {
        return super.toString() + " | Tipo: " + getTipo();
    }
}