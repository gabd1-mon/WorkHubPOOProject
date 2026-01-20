package entidades;
import java.io.Serializable;

public class Armario implements ServicoAdicional {
    private int qtddias;
    private double precopDia = 5.50;
    public Armario(int qtddias) {
        this.qtddias = qtddias;
    }


    @Override
    public String getDescricao() {
        return "Quantidade de dias"+ this.qtddias +"Preco por dia:"+ precopDia;
    }

    @Override
    public double getValor() {
        return qtddias * precopDia;
    }
}
