package org.example;

public class CategoriaFlyweight {
    private String nome;
    private String departamento;

    public CategoriaFlyweight(String nome, String departamento) {
        this.nome = nome;
        this.departamento = departamento;
    }

    public String getNome() {
        return nome;
    }
}