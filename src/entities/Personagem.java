package entities;

import entities.itens.Arma;
import entities.itens.Armadura;
import service.CatalogoItens;
import service.SorteiaEvento;

public class Personagem {

    // Resultado de um ataque: o dano causado e se foi crítico
    public record ResultadoAtaque(int dano, boolean critico) {
    }

    private final String nome;
    private final ClassePersonagem classe;
    private final Inventario inventario = new Inventario();
    private final SorteiaEvento sorteio = new SorteiaEvento();

    private int nivel = 1;
    private int xp = 0;
    private int vidaMax;
    private int vida;
    private int ataqueBase;
    private int defesaBase;
    private int ouro = 50;

    private Arma arma;
    private Armadura armadura;
    private boolean bossDerrotado = false;

    public Personagem(String nome, ClassePersonagem classe) {
        this.nome = nome;
        this.classe = classe;
        this.vidaMax = classe.getVidaBase();
        this.vida = vidaMax;
        this.ataqueBase = classe.getAtaqueBase();
        this.defesaBase = classe.getDefesaBase();

        // Kit inicial: cada classe começa com equipamento próprio + 2 poções
        this.arma = CatalogoItens.armaInicial(classe);
        this.armadura = CatalogoItens.armaduraInicial(classe);
        inventario.adicionar(CatalogoItens.pocao(1));
        inventario.adicionar(CatalogoItens.pocao(1));
    }

    // ---------- Atributos ----------

    public String getNome() { return nome; }
    public ClassePersonagem getClasse() { return classe; }
    public Inventario getInventario() { return inventario; }
    public int getNivel() { return nivel; }
    public int getXp() { return xp; }
    public int getVida() { return vida; }
    public int getVidaMax() { return vidaMax; }
    public int getOuro() { return ouro; }
    public Arma getArma() { return arma; }
    public Armadura getArmadura() { return armadura; }
    public boolean isBossDerrotado() { return bossDerrotado; }

    public void setBossDerrotado(boolean bossDerrotado) { this.bossDerrotado = bossDerrotado; }

    public int getAtaque() {
        return ataqueBase + (arma == null ? 0 : arma.getBonus());
    }

    public int getDefesa() {
        return defesaBase + (armadura == null ? 0 : armadura.getBonus());
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    // ---------- Combate ----------

    public ResultadoAtaque atacar() {
        int dano = getAtaque() * sorteio.entre(90, 110) / 100;
        boolean critico = sorteio.chance(classe.getChanceCritico());
        if (critico) {
            dano *= 2;
        }
        return new ResultadoAtaque(Math.max(1, dano), critico);
    }

    // Defesa reduz o dano em porcentagem (defesa 50 = ~33% menos dano) e nunca zera o dano
    public int receberDano(int danoBruto) {
        int dano = danoBruto * 100 / (100 + getDefesa());
        dano = dano * (100 - classe.getReducaoDano()) / 100;
        dano = Math.max(1, dano);
        vida = Math.max(0, vida - dano);
        return dano;
    }

    // Retorna quanto de vida foi realmente recuperado
    public int curar(int quantidade) {
        int antes = vida;
        vida = Math.min(vidaMax, vida + quantidade);
        return vida - antes;
    }

    // Derrota: volta para a vila com a vida cheia, mas perde 10% do ouro. Retorna o ouro perdido.
    public int reviver() {
        int perdido = ouro / 10;
        ouro -= perdido;
        vida = vidaMax;
        return perdido;
    }

    // ---------- Evolução ----------

    public int xpParaProximoNivel() {
        return 60 + nivel * 15;
    }

    public void ganharXp(int quantidade) {
        xp += quantidade;
        System.out.println("Você ganhou " + quantidade + " de XP!");
        while (xp >= xpParaProximoNivel()) {
            xp -= xpParaProximoNivel();
            subirNivel();
        }
    }

    private void subirNivel() {
        nivel++;
        vidaMax += classe.getVidaPorNivel();
        ataqueBase += classe.getAtaquePorNivel();
        defesaBase += classe.getDefesaPorNivel();
        vida = vidaMax;

        System.out.println();
        System.out.println("******** LEVEL UP! ********");
        System.out.println(nome + " chegou ao nível " + nivel + "!");
        System.out.println("Vida máxima +" + classe.getVidaPorNivel()
                + " | Ataque +" + classe.getAtaquePorNivel()
                + " | Defesa +" + classe.getDefesaPorNivel());
        System.out.println("Sua vida foi totalmente restaurada.");
        System.out.println("***************************");
    }

    // ---------- Ouro ----------

    public void adicionarOuro(int quantidade) {
        ouro += quantidade;
    }

    public boolean gastarOuro(int quantidade) {
        if (ouro < quantidade) {
            return false;
        }
        ouro -= quantidade;
        return true;
    }

    // ---------- Equipamentos (chamados pelos itens) ----------

    public Arma trocarArma(Arma nova) {
        Arma antiga = arma;
        arma = nova;
        return antiga;
    }

    public Armadura trocarArmadura(Armadura nova) {
        Armadura antiga = armadura;
        armadura = nova;
        return antiga;
    }

    // ---------- Tela do personagem ----------

    public void mostrar() {
        System.out.println();
        System.out.println("================================");
        System.out.println("        SEU PERSONAGEM");
        System.out.println("================================");
        System.out.println("Nome: " + nome);
        System.out.println("Classe: " + classe.getNome() + " - " + classe.getDescricao());
        System.out.println("Nível: " + nivel + " (XP: " + xp + "/" + xpParaProximoNivel() + ")");
        System.out.println("Vida: " + vida + "/" + vidaMax);
        System.out.println("Ataque: " + getAtaque() + " (base " + ataqueBase + " + arma " + (getAtaque() - ataqueBase) + ")");
        System.out.println("Defesa: " + getDefesa() + " (base " + defesaBase + " + armadura " + (getDefesa() - defesaBase) + ")");
        System.out.println("Ouro: " + ouro);
        System.out.println("Arma: " + (arma == null ? "nenhuma" : arma.getNome()));
        System.out.println("Armadura: " + (armadura == null ? "nenhuma" : armadura.getNome()));
        System.out.println("================================");
    }
}
