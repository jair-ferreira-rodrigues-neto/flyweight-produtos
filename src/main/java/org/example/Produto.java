package org.example;

public class Produto {
    private String sku;
    private CategoriaFlyweight categoria;

    public Produto(String sku, CategoriaFlyweight categoria) {
        this.sku = sku;
        this.categoria = categoria;
    }

    public String exibirDetalhes() {
        return "Produto " + sku + " da categoria " + categoria.getNome();
    }
}