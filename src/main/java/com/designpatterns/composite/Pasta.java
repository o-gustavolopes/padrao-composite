package com.designpatterns.composite;

import java.util.ArrayList;
import java.util.List;

public class Pasta implements IElementoSistema {
    String nome;
    List<IElementoSistema> elementos;

    public Pasta(String nome) {
        this.nome = nome;
        this.elementos = new ArrayList<>();
    }

    public void adicionar(IElementoSistema iElementoSistema) {
        elementos.add(iElementoSistema);
    }

    public void remover(IElementoSistema iElementoSistema) {
        elementos.remove(iElementoSistema);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int getTamanho() {
        int total = 0;
        for (IElementoSistema iElementoSistema : elementos) {
            total = total + iElementoSistema.getTamanho();
        }
        return total;
    }

    public int getQuantidadeFilhos() {
        return elementos.size();
    }
}
