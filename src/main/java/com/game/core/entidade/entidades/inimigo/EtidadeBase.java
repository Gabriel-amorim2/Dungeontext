package com.game.core.entidade.entidades.inimigo;

import com.game.core.entidade.entidades.Entidade;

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
