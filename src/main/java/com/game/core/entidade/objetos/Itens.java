package com.game.core.entidade.objetos;

public abstract class Itens {

    private String nome;
    private Raridade raridade;

    public Itens (String nome, Raridade raridade){
        this.nome = nome;
        this.raridade = raridade;
    }

    public String exibir() {
        return "nome='" + nome + '\'' +
                ", raridade=" + raridade.name();
    }
}
