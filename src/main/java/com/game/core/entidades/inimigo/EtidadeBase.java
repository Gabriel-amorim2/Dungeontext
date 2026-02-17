package com.game.core.entidades.inimigo;

import com.game.core.entidades.Entidade;

public  class EtidadeBase implements Entidade {
    private double nome;
    private double dano;
    private double vida;


    @Override
    public Double Atacar() {
        return null;
    }

    @Override
    public Double Defender() {
        return null;
    }
}
