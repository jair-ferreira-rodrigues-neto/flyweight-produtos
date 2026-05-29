package org.example;

import java.util.HashMap;
import java.util.Map;

public class CategoriaFactory {
    private static Map<String, CategoriaFlyweight> cache = new HashMap<>();

    public static CategoriaFlyweight getCategoria(String nome, String departamento) {
        if (!cache.containsKey(nome)) {
            cache.put(nome, new CategoriaFlyweight(nome, departamento));
        }
        return cache.get(nome);
    }

    public static int getTotalCategoriasNaMemoria() {
        return cache.size();
    }
}