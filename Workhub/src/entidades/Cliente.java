package entidades;

import java.io.Serializable; // Importante para salvar em arquivo
import java.time.LocalDate;  // Para trabalhar com datas modernas no Java


public class Cliente implements Serializable {


    private String cpf;
    private String nome;
    private String email;
    private String telefone;
    private LocalDate dataCadastro;


    public Cliente(String cpf, String nome, String email, String telefone) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.dataCadastro = LocalDate.now();
    }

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
    @Override
    public String toString() {
        return "Cliente [CPF=" + cpf + ", Nome=" + nome + ", Email=" + email + "]";
    }
}