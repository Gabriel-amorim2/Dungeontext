package com.game.core.armas;

import com.game.core.objetos.Raridade;

public abstract class ArmaBase implements Arma {

    private String nome;
    private double danoAdicional;
    private Raridade raridade;

    public ArmaBase(String nome, Raridade raridade, double danoAdicional) {
        this.nome = nome;
        this.raridade = raridade;
        this.danoAdicional = danoAdicional;
    }

    @Override
    public double calcularDano() {
        return danoAdicional * raridade.getPeso();
    }


}
