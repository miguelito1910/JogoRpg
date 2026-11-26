package entities.Inimigos;

import entities.Personagem;

/**
 * Boss final: um dragão gigante com 2 metralhadoras.
 * Ataques: baforada de fogo, rajada das duas metralhadoras e mordida.
 * Abaixo de 30% de vida ele entra em fúria (mais dano e mais balas).
 */
public class DragaoGigante extends InimigoBase {

    private static final int DANO_BALA = 10;
    private static final int PRECISAO_BALA = 80; // % de balas que acertam

    private boolean furiaAnunciada = false;

    public DragaoGigante() {
        super("Dragão Gigante das 2 Metralhadoras", 750, 48, 800, 1200, 1000);
    }

    @Override
    public boolean isBoss() {
        return true;
    }

    @Override
    public void atacar(Personagem alvo) {
        boolean furia = getVidaAtual() * 100 / getVidaMax() < 30;
        if (furia && !furiaAnunciada) {
            furiaAnunciada = true;
            System.out.println("\n>>> O dragão ruge e entra em FÚRIA! Suas metralhadoras ficam em brasa! <<<\n");
        }

        int sorteio = SORTEIO.sorteioEvento(10);
        if (sorteio < 4) {
            baforada(alvo, furia);
        } else if (sorteio < 8) {
            rajada(alvo, furia);
        } else {
            mordida(alvo, furia);
        }
    }

    private void baforada(Personagem alvo, boolean furia) {
        int bruto = aplicarFuria(getAtaqueBase() * SORTEIO.entre(90, 110) / 100, furia);
        int dano = alvo.receberDano(bruto);
        System.out.println("O dragão cospe uma BAFORADA DE FOGO e causa " + dano + " de dano!");
    }

    private void mordida(Personagem alvo, boolean furia) {
        int bruto = aplicarFuria(getAtaqueBase() * 80 / 100, furia);
        int dano = alvo.receberDano(bruto);
        System.out.println("O dragão avança e te MORDE, causando " + dano + " de dano!");
    }

    private void rajada(Personagem alvo, boolean furia) {
        System.out.println("O dragão aponta as DUAS METRALHADORAS para você!");
        int totalGeral = 0;

        for (int arma = 1; arma <= 2; arma++) {
            int balas = furia ? SORTEIO.entre(4, 6) : SORTEIO.entre(3, 5);
            int acertos = 0;
            int totalArma = 0;

            for (int i = 0; i < balas; i++) {
                if (SORTEIO.chance(PRECISAO_BALA)) {
                    acertos++;
                    totalArma += alvo.receberDano(DANO_BALA);
                }
            }

            String lado = arma == 1 ? "esquerda" : "direita";
            System.out.println("  Metralhadora " + lado + ": " + acertos + "/" + balas + " balas acertaram (" + totalArma + " de dano)");
            totalGeral += totalArma;
        }

        System.out.println("A rajada causou " + totalGeral + " de dano no total!");
    }

    private int aplicarFuria(int dano, boolean furia) {
        return furia ? dano * 125 / 100 : dano;
    }
}
