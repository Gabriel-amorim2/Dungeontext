package com.game.core.entidades.player;


import com.game.core.armas.ArmaBase;
import com.game.core.dungeon.Salas;
import com.game.core.equipamentos.Armadura;
import com.game.core.inventario.Inventario;
import com.game.core.objetos.Itens;

public class Player {

    private double vida;
    private Inventario inventario;
    private ArmaBase arma;
    private Armadura armadura;


    public Salas entrar(Salas salas){

    }

    public Itens coletar(Itens item){

    }

    public Itens equipar(Itens itens){

    }

    public double getVida() {
        return vida;
    }

    public void setVida(double vida) {
        this.vida = vida;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }

    public ArmaBase getArma() {
        return arma;
    }

    public void setArma(ArmaBase arma) {
        this.arma = arma;
    }

    public Armadura getArmadura() {
        return armadura;
    }

    public void setArmadura(Armadura armadura) {
        this.armadura = armadura;
    }
}
