package service;

import java.util.Random;

public class SorteiaEvento {

    private static final Random RANDOM = new Random();

    // Retorna um número de 0 até (bound - 1)
    public int sorteioEvento(int bound) {
        return RANDOM.nextInt(bound);
    }

    // Retorna true com a chance (em %) informada. Ex.: chance(5) = 5% de chance
    public boolean chance(int porcentagem) {
        return RANDOM.nextInt(100) < porcentagem;
    }

    // Número entre min e max (inclusive)
    public int entre(int min, int max) {
        return min + RANDOM.nextInt(max - min + 1);
    }
}
