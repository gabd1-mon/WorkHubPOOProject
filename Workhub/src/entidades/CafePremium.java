package entidades;
import java.io.Serializable;

public class CafePremium implements ServicoAdicional {
    private int qtdPessoas;
    private final double precopPessoa = 15.0;
    public CafePremium(int qtdPessoas) {
        this.qtdPessoas = qtdPessoas;
    }




    @Override
    public String getDescricao() {
        return "Cafe Premium para" + qtdPessoas + " pessoas";
    }

    @Override
    public double getValor() {
        return qtdPessoas * precopPessoa;
    }
}
