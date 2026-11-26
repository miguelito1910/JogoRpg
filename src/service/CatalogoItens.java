package service;

import entities.ClassePersonagem;
import entities.itens.Arma;
import entities.itens.Armadura;
import entities.itens.ChaveNegra;
import entities.itens.Item;
import entities.itens.Pocao;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Único lugar que sabe quais itens existem. A loja, os baús e o equipamento inicial
 * pedem tudo daqui, e sempre recebem itens que combinam com a classe do personagem.
 */
public final class CatalogoItens {

    private static final SorteiaEvento SORTEIO = new SorteiaEvento();

    // Índice 0 = tier 1 ... índice 3 = tier 4
    private static final int[] BONUS_ARMA = {4, 9, 15, 24};
    private static final int[] PRECO_ARMA = {40, 90, 170, 300};
    private static final int[] BONUS_ARMADURA = {3, 6, 10, 15};
    private static final int[] PRECO_ARMADURA = {40, 80, 150, 260};
    private static final int[] NIVEL_MINIMO = {1, 3, 5, 7};

    // Último tier vendido na loja (o tier 4 só aparece em baús do castelo/covil)
    private static final int TIER_MAX_LOJA = 3;

    private static final Map<ClassePersonagem, String[]> NOMES_ARMAS = new EnumMap<>(ClassePersonagem.class);
    private static final Map<ClassePersonagem, String[]> NOMES_ARMADURAS = new EnumMap<>(ClassePersonagem.class);

    static {
        NOMES_ARMAS.put(ClassePersonagem.GUERREIRO,
                new String[]{"Espada de Ferro", "Espada Longa de Aço", "Machado de Guerra", "Lâmina do Rei Caído"});
        NOMES_ARMADURAS.put(ClassePersonagem.GUERREIRO,
                new String[]{"Cota de Malha Leve", "Armadura de Aço", "Armadura de Placas", "Couraça Real"});

        NOMES_ARMAS.put(ClassePersonagem.MAGO,
                new String[]{"Cajado de Carvalho", "Cajado de Cristal", "Grimório Arcano", "Cetro das Estrelas"});
        NOMES_ARMADURAS.put(ClassePersonagem.MAGO,
                new String[]{"Túnica de Aprendiz", "Manto Encantado", "Veste do Arquimago", "Manto do Vazio"});

        NOMES_ARMAS.put(ClassePersonagem.ARQUEIRO,
                new String[]{"Arco Curto", "Arco Composto", "Arco Élfico", "Arco do Caçador Sombrio"});
        NOMES_ARMADURAS.put(ClassePersonagem.ARQUEIRO,
                new String[]{"Colete de Couro", "Couro Reforçado", "Manto do Patrulheiro", "Veste de Sombras"});
    }

    private CatalogoItens() {
    }

    // ---------- Criação de itens ----------

    public static Arma arma(ClassePersonagem classe, int tier) {
        int i = tier - 1;
        return new Arma(NOMES_ARMAS.get(classe)[i], PRECO_ARMA[i], BONUS_ARMA[i], classe, NIVEL_MINIMO[i]);
    }

    public static Armadura armadura(ClassePersonagem classe, int tier) {
        int i = tier - 1;
        return new Armadura(NOMES_ARMADURAS.get(classe)[i], PRECO_ARMADURA[i], BONUS_ARMADURA[i], classe, NIVEL_MINIMO[i]);
    }

    // tamanho: 1 = pequena, 2 = média, 3 = grande
    public static Pocao pocao(int tamanho) {
        switch (tamanho) {
            case 1:
                return new Pocao("Poção de Cura Pequena", 25, 40);
            case 2:
                return new Pocao("Poção de Cura Média", 55, 90);
            default:
                return new Pocao("Poção de Cura Grande", 110, 170);
        }
    }

    public static ChaveNegra chaveNegra() {
        return new ChaveNegra();
    }

    // Equipamento com o qual cada classe começa o jogo (nível 1, sem preço)
    public static Arma armaInicial(ClassePersonagem classe) {
        switch (classe) {
            case GUERREIRO:
                return new Arma("Espada Enferrujada", 0, 2, classe, 1);
            case MAGO:
                return new Arma("Cajado Rachado", 0, 2, classe, 1);
            default:
                return new Arma("Arco Velho", 0, 2, classe, 1);
        }
    }

    public static Armadura armaduraInicial(ClassePersonagem classe) {
        switch (classe) {
            case GUERREIRO:
                return new Armadura("Gibão Surrado", 0, 1, classe, 1);
            case MAGO:
                return new Armadura("Túnica Remendada", 0, 1, classe, 1);
            default:
                return new Armadura("Colete Gasto", 0, 1, classe, 1);
        }
    }

    // ---------- Loja ----------

    public static List<Item> estoqueLoja(ClassePersonagem classe) {
        List<Item> estoque = new ArrayList<>();
        for (int tamanho = 1; tamanho <= 3; tamanho++) {
            estoque.add(pocao(tamanho));
        }
        for (int tier = 1; tier <= TIER_MAX_LOJA; tier++) {
            estoque.add(arma(classe, tier));
            estoque.add(armadura(classe, tier));
        }
        return estoque;
    }

    // ---------- Itens encontrados em baús/eventos ----------

    public static Item sortearItem(ClassePersonagem classe, int tierCenario) {
        int tipo = SORTEIO.sorteioEvento(10);
        if (tipo < 4) {
            return pocao(tamanhoPocaoPorTier(tierCenario));
        }
        // 35% de chance de vir um equipamento de um tier abaixo
        int tier = tierCenario;
        if (tier > 1 && SORTEIO.chance(35)) {
            tier--;
        }
        return tipo < 7 ? arma(classe, tier) : armadura(classe, tier);
    }

    private static int tamanhoPocaoPorTier(int tier) {
        if (tier <= 1) {
            return 1;
        }
        if (tier == 2) {
            return SORTEIO.chance(30) ? 2 : 1;
        }
        if (tier == 3) {
            return SORTEIO.chance(50) ? 3 : 2;
        }
        return 3;
    }
}
