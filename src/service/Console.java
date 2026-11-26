package service;

import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Concentra toda a entrada/saída do terminal (antes isso estava repetido em várias classes).
 * Um único Scanner para o jogo inteiro e leitura que não quebra se o jogador digitar letra.
 */
public final class Console {

    private static final Scanner SC = new Scanner(System.in);
    // Para testes automáticos: java -Drpg.rapido=true ...
    private static final boolean RAPIDO = Boolean.getBoolean("rpg.rapido");

    private Console() {
    }

    public static String lerLinha() {
        try {
            return SC.nextLine();
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada. Até a próxima!");
            System.exit(0);
            return "";
        }
    }

    public static String lerTexto(String mensagem) {
        String texto;
        do {
            System.out.print(mensagem);
            texto = lerLinha().trim();
        } while (texto.isEmpty());
        return texto;
    }

    // Lê um número entre min e max, repetindo até o jogador digitar algo válido
    public static int lerOpcao(int min, int max) {
        while (true) {
            System.out.print("Escolha: ");
            String linha = lerLinha().trim();
            try {
                int valor = Integer.parseInt(linha);
                if (valor >= min && valor <= max) {
                    return valor;
                }
            } catch (NumberFormatException ignorado) {
                // cai na mensagem abaixo
            }
            System.out.println("Opção inválida! Digite um número entre " + min + " e " + max + ".");
        }
    }

    public static void pausa(int milissegundos) {
        if (RAPIDO) {
            return;
        }
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void aguardarEnter() {
        System.out.println("Aperte enter para continuar...");
        lerLinha();
    }

    public static void titulo(String texto) {
        System.out.println();
        System.out.println("================================");
        System.out.println("  " + texto.toUpperCase());
        System.out.println("================================");
    }
}
