package entidades;

import java.io.Serializable;


public abstract class Espaco implements Serializable {


    private int id;
    private String nome;
    private double valorHora;
    private boolean disponivel;


    public Espaco(int id, String nome, double valorHora) {
        this.id = id;
        this.nome = nome;
        this.valorHora = valorHora;
        this.disponivel = true; // Todo espaço começa livre por padrão
    }


    public int getId() {
        return id;
    }



    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValorHora() {
        return valorHora;
    }

    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }


    public abstract String getTipo();

    public abstract String getDescricaoCompleta();

    // toString genérico para ajudar nos testes
    @Override
    public String toString() {
        return "ID: " + id + " | " + nome + " | R$" + valorHora + "/h";
    }
}