package entities.Inimigos;

import entities.Personagem;
import entities.itens.Item;
import service.SorteiaEvento;

public class InimigoBase {

    protected static final SorteiaEvento SORTEIO = new SorteiaEvento();

    private final String nome;
    private final int vidaMax;
    private int vidaAtual;
    private final int ataqueBase;
    private final int ouroMin;
    private final int ouroMax;
    private final int xp;

    // Item raro que o inimigo pode deixar cair ao morrer (ex.: Chave Negra)
    private Item dropRaro;
    private int chanceDrop;

    public InimigoBase(String nome, int vida, int ataqueBase, int ouroMin, int ouroMax, int xp) {
        this.nome = nome;
        this.vidaMax = vida;
        this.vidaAtual = vida;
        this.ataqueBase = ataqueBase;
        this.ouroMin = ouroMin;
        this.ouroMax = ouroMax;
        this.xp = xp;
    }

    // Define um drop raro com a chance em porcentagem. Retorna o próprio inimigo para encadear.
    public InimigoBase comDrop(Item item, int chancePorcentagem) {
        this.dropRaro = item;
        this.chanceDrop = chancePorcentagem;
        return this;
    }

    // Rola o dado do drop. Retorna o item ou null se não caiu nada.
    public Item sortearDrop() {
        if (dropRaro != null && SORTEIO.chance(chanceDrop)) {
            return dropRaro;
        }
        return null;
    }

    // Ataque padrão. Chefes sobrescrevem este método com ataques especiais.
    public void atacar(Personagem alvo) {
        int bruto = ataqueBase * SORTEIO.entre(85, 115) / 100;
        int dano = alvo.receberDano(bruto);
        System.out.println(nome + " atacou e causou " + dano + " de dano!");
    }

    public boolean isBoss() {
        return false;
    }

    // Métodos de combate
    public boolean estaVivo() {
        return this.vidaAtual > 0;
    }

    public void receberDano(int dano) {
        this.vidaAtual -= dano;
        if (this.vidaAtual < 0) {
            this.vidaAtual = 0;
        }
    }

    public void resetarVida() {
        this.vidaAtual = this.vidaMax;
    }

    // Getters
    public String getNome() { return nome; }
    public int getVidaAtual() { return vidaAtual; }
    public int getVidaMax() { return vidaMax; }
    public int getAtaqueBase() { return ataqueBase; }
    public int getOuroMin() { return ouroMin; }
    public int getOuroMax() { return ouroMax; }
    public int getXp() { return xp; }
}
