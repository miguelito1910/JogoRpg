package entities;

/**
 * As classes jogáveis. Toda a diferença entre elas (atributos, evolução por nível e
 * características) fica aqui, então não precisa de uma subclasse para cada uma.
 */
public enum ClassePersonagem {

    //          nome        vida ataque defesa  +vida +atq +def  crit%  -dano%  verbo do ataque               descrição
    GUERREIRO("Guerreiro", 120, 14, 6, 15, 2, 2, 5, 10, "desferiu um golpe de espada",
            "Resistente. Recebe 10% menos dano em todos os ataques."),
    MAGO("Mago", 80, 20, 2, 8, 4, 1, 12, 0, "lançou uma bola de fogo",
            "Frágil, porém com o maior ataque. 12% de chance de acerto crítico."),
    ARQUEIRO("Arqueiro", 100, 16, 4, 10, 3, 1, 25, 0, "disparou uma flecha certeira",
            "Equilibrado e preciso. 25% de chance de acerto crítico.");

    private final String nome;
    private final int vidaBase;
    private final int ataqueBase;
    private final int defesaBase;
    private final int vidaPorNivel;
    private final int ataquePorNivel;
    private final int defesaPorNivel;
    private final int chanceCritico;
    private final int reducaoDano;
    private final String verboAtaque;
    private final String descricao;

    ClassePersonagem(String nome, int vidaBase, int ataqueBase, int defesaBase,
                     int vidaPorNivel, int ataquePorNivel, int defesaPorNivel,
                     int chanceCritico, int reducaoDano, String verboAtaque, String descricao) {
        this.nome = nome;
        this.vidaBase = vidaBase;
        this.ataqueBase = ataqueBase;
        this.defesaBase = defesaBase;
        this.vidaPorNivel = vidaPorNivel;
        this.ataquePorNivel = ataquePorNivel;
        this.defesaPorNivel = defesaPorNivel;
        this.chanceCritico = chanceCritico;
        this.reducaoDano = reducaoDano;
        this.verboAtaque = verboAtaque;
        this.descricao = descricao;
    }

    public String getNome() { return nome; }
    public int getVidaBase() { return vidaBase; }
    public int getAtaqueBase() { return ataqueBase; }
    public int getDefesaBase() { return defesaBase; }
    public int getVidaPorNivel() { return vidaPorNivel; }
    public int getAtaquePorNivel() { return ataquePorNivel; }
    public int getDefesaPorNivel() { return defesaPorNivel; }
    public int getChanceCritico() { return chanceCritico; }
    public int getReducaoDano() { return reducaoDano; }
    public String getVerboAtaque() { return verboAtaque; }
    public String getDescricao() { return descricao; }
}
