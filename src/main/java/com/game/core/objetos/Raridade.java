package com.game.core.objetos;

import java.util.Random;

public enum Raridade{

    COMUM(60),
    RARO(30),
    LENDARIO(10);

    private final int peso;

    Raridade(int peso) {
        this.peso = peso;
    }

    public int getPeso() {
        return peso;
    }

    private static final Random RANDOM = new Random();

    public static Raridade sortear() {
        int totalPeso = 0;

        for (Raridade r : values()) {
            totalPeso += r.peso;
        }

        int numeroSorteado = RANDOM.nextInt(totalPeso);

        int acumulado = 0;

        for (Raridade r : values()) {
            acumulado += r.peso;
            if (numeroSorteado < acumulado) {
                return r;
            }
        }

        throw new IllegalStateException("Erro ao sortear raridade");
    }
}

