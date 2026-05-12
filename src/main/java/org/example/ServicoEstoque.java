package org.example;

import java.util.HashMap;
import java.util.Map;

public class ServicoEstoque {

    private final Map<String, Integer> estoque = new HashMap<>();

    public void adicionarProduto(String produto, int quantidade) {
        estoque.put(produto, estoque.getOrDefault(produto, 0) + quantidade);
    }

    public boolean verificarDisponibilidade(String produto, int quantidade) {
        return estoque.getOrDefault(produto, 0) >= quantidade;
    }

    public void reservar(String produto, int quantidade) {
        int atual = estoque.getOrDefault(produto, 0);
        if (atual < quantidade)
            throw new IllegalStateException("Estoque insuficiente para: " + produto);
        estoque.put(produto, atual - quantidade);
    }

    public int getQuantidade(String produto) {
        return estoque.getOrDefault(produto, 0);
    }
}