package entidades;

import java.io.Serializable; // Importante para salvar em arquivo
import java.time.LocalDate;  // Para trabalhar com datas modernas no Java

// "implements Serializable" é o selo que permite salvar esse objeto em arquivo .dat
public class Cliente implements Serializable {

    // Atributos privados (Encapsulamento - Regra de Ouro da OO)
    private String cpf;
    private String nome;
    private String email;
    private String telefone;
    private LocalDate dataCadastro;

    // Construtor: O método que "nasce" o objeto
    public Cliente(String cpf, String nome, String email, String telefone) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.dataCadastro = LocalDate.now(); // Pega a data atual do sistema automaticamente
    }

    // Getters e Setters: Como os atributos são privados, precisamos desses métodos para acessá-los
    // Dica: Na maioria das IDEs você pode gerar isso automático (Botão direito -> Generate -> Getters and Setters)

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;

    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }
    // Não criamos setDataCadastro pois a data é definida na criação (construtor)

    // toString: Transforma o objeto em texto bonito para imprimir no console depois
    @Override
    public String toString() {
        return "Cliente [CPF=" + cpf + ", Nome=" + nome + ", Email=" + email + "]";
    }
}