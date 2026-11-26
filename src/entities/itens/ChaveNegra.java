package entities.itens;

import entities.Personagem;

/**
 * Dropada pelo Fantasma do Rei (5%). Com ela na mochila o Covil do Dragão fica liberado.
 */
public class ChaveNegra extends Item {

    public ChaveNegra() {
        super("Chave Negra", 0);
    }

    @Override
    public String getTipo() { return "Item de Missão"; }

    @Override
    public String getResumo() { return "abre o Covil do Dragão"; }

    @Override
    public boolean isVendavel() { return false; }

    @Override
    public boolean ocupaEspaco() { return false; }

    @Override
    public boolean usar(Personagem personagem) {
        System.out.println("A Chave Negra pulsa em suas mãos. Escolha o Covil do Dragão no menu de exploração.");
        return false;
    }
}
