package com.game.core.armas.especificacao;


import com.game.core.armas.ArmaBase;
import com.game.core.objetos.Raridade;

public class Espada extends ArmaBase {

    public Espada() {
        super("Espada", Raridade.sortear() ,2.5);
    }

}
