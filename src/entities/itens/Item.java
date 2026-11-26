package entities.itens;

import entities.Personagem;

/**
 * Base de todo item do jogo. Qualquer item pode ser "usado" pelo personagem:
 * poção cura, arma/armadura equipa, chave negra apenas mostra uma dica.
 */
public abstract class Item {

    private final String nome;
    private final int preco;

    protected Item(String nome, int preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() { return nome; }
    public int getPreco() { return preco; }

    // A loja compra de volta por metade do preço
    public int getPrecoVenda() { return preco / 2; }

    public boolean isVendavel() { return true; }

    // Itens de missão não ocupam espaço na mochila
    public boolean ocupaEspaco() { return true; }

    // Equipamentos sobrescrevem isso para exigir classe e nível
    public boolean podeSerUsadoPor(Personagem personagem) { return true; }

    public String motivoBloqueio(Personagem personagem) { return ""; }

    public abstract String getTipo();

    // Texto curto dos efeitos. Ex.: "+9 Ataque"
    public abstract String getResumo();

    /**
     * Usa o item no personagem.
     * @return true se o item foi consumido (e deve sair do inventário)
     */
    public abstract boolean usar(Personagem personagem);

    @Override
    public String toString() {
        return "[" + getTipo() + "] " + nome + " (" + getResumo() + ")";
    }
}
