package entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime; // Para datas e horas
import java.time.temporal.ChronoUnit; // Para calcular diferença de horas
import java.util.ArrayList;
import java.util.List;

public class Reserva implements Serializable {




    private int id;
    private Cliente cliente;
    private Espaco espaco;
    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraFim;

    // Lista de serviços extras (Polimorfismo: aceita Café, Armário, etc.)
    private List<ServicoAdicional> servicos;

    // Construtor
    public Reserva(int id, Cliente cliente, Espaco espaco, LocalDateTime inicio, LocalDateTime fim) {
        this.id = id;
        this.cliente = cliente;
        this.espaco = espaco;
        this.dataHoraInicio = inicio;
        this.dataHoraFim = fim;
        this.servicos = new ArrayList<>();
    }


    public void adicionarServico(ServicoAdicional servico) {
        this.servicos.add(servico);
    }


    public double calcularValorTotal() {
        // 1. Calcula quantas horas ficou (diferença entre fim e inicio)
        long horas = ChronoUnit.HOURS.between(dataHoraInicio, dataHoraFim);
        if (horas < 1) horas = 1;
        double custoEspaco = horas * espaco.getValorHora();
        double custoServicos = 0;
        for (ServicoAdicional s : servicos) {
            custoServicos += s.getValor();
        }

        return custoEspaco + custoServicos;
    }


    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Espaco getEspaco() { return espaco; }
    public LocalDateTime getDataHoraInicio() { return dataHoraInicio; }
    public LocalDateTime getDataHoraFim() { return dataHoraFim; }
    public List<ServicoAdicional> getServicos() { return servicos; }

    @Override
    public String toString() {
        return "Reserva #" + id +
                " | Cliente: " + cliente.getNome() +
                " | Espaço: " + espaco.getNome() +
                " | Total: R$ " + calcularValorTotal();
    }
}