package com.example.atividades.java;

public class NotaFiscal {
    private Long id;
    private String cliente;
    private Double valor;

    public NotaFiscal(Long id, String cliente, Double valor) {
        this.id = id;
        this.cliente = cliente;
        this.valor = valor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
}
