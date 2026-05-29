package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FlyweightTest {

    @Test
    public void testReusoDeCategoriaNaMemoria() {
        CategoriaFlyweight catEletronicos1 = CategoriaFactory.getCategoria("Eletrônicos", "Tecnologia");
        Produto celular = new Produto("CEL-123", catEletronicos1);

        CategoriaFlyweight catEletronicos2 = CategoriaFactory.getCategoria("Eletrônicos", "Tecnologia");
        Produto notebook = new Produto("NOTE-456", catEletronicos2);

        assertSame(catEletronicos1, catEletronicos2);
        assertEquals(1, CategoriaFactory.getTotalCategoriasNaMemoria());
        assertEquals("Produto NOTE-456 da categoria Eletrônicos", notebook.exibirDetalhes());
    }
}