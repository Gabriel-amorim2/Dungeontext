package com.game.core.armas.especificacao;

import com.game.core.armas.ArmaBase;
import com.game.core.objetos.Raridade;

public class Arco extends ArmaBase {

    public Arco() {
        super("Arco",Raridade.sortear() ,1.5);
    }



}
