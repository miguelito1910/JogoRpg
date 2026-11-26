package entities;

/**
 * Todas as áreas do jogo. O "tier" define o nível dos itens que aparecem ali.
 * A área final só abre quem tem a Chave Negra.
 */
public enum Cenario {

    FLORESTA("Floresta", "Você entrou em uma floresta gigantesca, quando de repente...", 1, false),
    CAVERNA("Caverna", "Você entrou em uma caverna muito escura, quando de repente...", 2, false),
    MASMORRA("Masmorra", "Você entrou em uma masmorra tenebrosa, quando de repente...", 3, false),
    CASTELO("Castelo", "Você finalmente entrou no castelo, quando de repente...", 4, false),
    COVIL_DO_DRAGAO("Covil do Dragão", "A Chave Negra gira na fechadura e as portas do covil se abrem. O chão treme...", 4, true);

    private final String nome;
    private final String introducao;
    private final int tier;
    private final boolean exigeChaveNegra;

    Cenario(String nome, String introducao, int tier, boolean exigeChaveNegra) {
        this.nome = nome;
        this.introducao = introducao;
        this.tier = tier;
        this.exigeChaveNegra = exigeChaveNegra;
    }

    public String getNome() { return nome; }
    public String getIntroducao() { return introducao; }
    public int getTier() { return tier; }
    public boolean exigeChaveNegra() { return exigeChaveNegra; }
}
