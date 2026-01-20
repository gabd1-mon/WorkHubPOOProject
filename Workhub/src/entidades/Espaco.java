package entidades;

import java.io.Serializable;

// "abstract" impede que alguém faça "new Espaco()". Só as filhas podem ser criadas.
public abstract class Espaco implements Serializable {

    // Atributos privados (Encapsulamento) [cite: 80]
    private int id;
    private String nome;
    private double valorHora;
    private boolean disponivel;

    // Construtor
    public Espaco(int id, String nome, double valorHora) {
        this.id = id;
        this.nome = nome;
        this.valorHora = valorHora;
        this.disponivel = true; // Todo espaço começa livre por padrão
    }

    // --- Getters e Setters ---
    public int getId() {
        return id;
    }

    // Não criamos setId pois o ID geralmente não muda depois de criado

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

    public boolean isDisponivel() { // Para booleanos, o padrão é "is" em vez de "get"
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    // --- Métodos Abstratos ---
    // Obrigam as classes filhas (Sala, Auditorio) a terem esses métodos [cite: 82]
    public abstract String getTipo();

    public abstract String getDescricaoCompleta();

    // toString genérico para ajudar nos testes
    @Override
    public String toString() {
        return "ID: " + id + " | " + nome + " | R$" + valorHora + "/h";
    }
}