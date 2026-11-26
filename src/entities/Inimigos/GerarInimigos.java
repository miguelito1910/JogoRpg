package entities.Inimigos;

import entities.Cenario;
import service.CatalogoItens;
import service.SorteiaEvento;

import java.util.EnumMap;
import java.util.Map;

public class GerarInimigos {

    // Chance (%) do Fantasma do Rei dropar a Chave Negra. -Drpg.chanceChave=100 facilita testar.
    private static final int CHANCE_CHAVE_NEGRA = Integer.getInteger("rpg.chanceChave", 5);

    private static final SorteiaEvento SORTEIO = new SorteiaEvento();

    // Modelo de inimigo: (Nome, Vida, Ataque, OuroMin, OuroMax, XP, dropaChaveNegra)
    private record Molde(String nome, int vida, int ataque, int ouroMin, int ouroMax, int xp, boolean dropaChave) {

        InimigoBase criar() {
            InimigoBase inimigo = new InimigoBase(nome, vida, ataque, ouroMin, ouroMax, xp);
            if (dropaChave) {
                inimigo.comDrop(CatalogoItens.chaveNegra(), CHANCE_CHAVE_NEGRA);
            }
            return inimigo;
        }
    }

    private static final Map<Cenario, Molde[]> MOLDES = new EnumMap<>(Cenario.class);

    static {
        MOLDES.put(Cenario.FLORESTA, new Molde[]{
                new Molde("Urso Faminto", 45, 10, 15, 30, 28, false),
                new Molde("Goblin Maluco", 30, 7, 10, 25, 18, false),
                new Molde("Javali Furioso", 35, 8, 12, 28, 22, false)
        });
        MOLDES.put(Cenario.CAVERNA, new Molde[]{
                new Molde("Morcego", 20, 5, 5, 15, 12, false),
                new Molde("Aranha Peludaça", 40, 9, 18, 35, 26, false),
                new Molde("Troll com Faquinha de Serra", 60, 12, 25, 50, 40, false)
        });
        MOLDES.put(Cenario.MASMORRA, new Molde[]{
                new Molde("Esqueleto Dançarino", 50, 11, 20, 40, 36, false),
                new Molde("Rato Gigante", 25, 6, 8, 20, 16, false),
                new Molde("Múmia Muito Louca", 65, 13, 30, 60, 48, false)
        });
        MOLDES.put(Cenario.CASTELO, new Molde[]{
                new Molde("Guarda", 70, 14, 35, 70, 55, false),
                new Molde("Mago", 60, 18, 50, 90, 62, false),
                new Molde("Fantasma do Rei", 100, 22, 80, 150, 100, true)
        });
    }

    public static InimigoBase criarInimigoPorCenario(Cenario cenario) {
        if (cenario == Cenario.COVIL_DO_DRAGAO) {
            return new DragaoGigante();
        }

        Molde[] moldes = MOLDES.get(cenario);
        if (moldes == null) {
            throw new IllegalArgumentException("Cenário inválido: " + cenario);
        }
        return moldes[SORTEIO.sorteioEvento(moldes.length)].criar();
    }
}
