package br.ufjf.dcc168.tictactoe.domain.support;

import br.ufjf.dcc168.tictactoe.domain.Game;
import br.ufjf.dcc168.tictactoe.domain.Symbol;

/**
 * Sequências de jogadas usadas nos casos de teste.
 *
 * <p>Cada item é {linha, coluna}. Os símbolos se alternam a partir do primeiro símbolo informado em
 * {@link #playAlternating}. Os arrays não devem ser alterados pelos testes.
 */
public final class Moves {

    /**
     * X começa; O completa a linha 2 na 6ª jogada. Depois dela seria a vez de X, e (1,1) está
     * vazia.
     */
    public static final int[][] O_WINS_ROW_2 = {{0, 0}, {2, 0}, {0, 1}, {2, 1}, {1, 2}, {2, 2}};

    /**
     * O começa e faz a 9ª jogada em (2,2): tabuleiro cheio sem 3 iguais. Depois dela seria a vez de
     * X, e todas as células estão ocupadas.
     */
    public static final int[][] DRAW_STARTED_BY_O = {
        {0, 0}, {0, 1}, {0, 2}, {1, 1}, {1, 0}, {2, 0}, {2, 1}, {1, 2}, {2, 2}
    };

    /** As 8 primeiras jogadas do mesmo empate, deixando (0,0) para a 9ª jogada de O. */
    public static final int[][] DRAW_MISSING_0_0 = {
        {0, 2}, {0, 1}, {1, 0}, {1, 1}, {2, 1}, {2, 0}, {2, 2}, {1, 2}
    };

    /** As 8 primeiras jogadas do mesmo empate, deixando (0,2) para a 9ª jogada de O. */
    public static final int[][] DRAW_MISSING_0_2 = {
        {0, 0}, {0, 1}, {1, 0}, {1, 1}, {2, 1}, {2, 0}, {2, 2}, {1, 2}
    };

    private Moves() {}

    public static void playAlternating(Game game, Symbol first, int[][] cells) {
        Symbol symbol = first;
        for (int[] cell : cells) {
            game.play(cell[0], cell[1], symbol.name());
            symbol = symbol.opponent();
        }
    }

    /** Linhas digitadas no console ("linha coluna símbolo"), alternando a partir de first. */
    public static String[] asTypedLines(Symbol first, int[][] cells) {
        String[] lines = new String[cells.length];
        Symbol symbol = first;
        for (int i = 0; i < cells.length; i++) {
            lines[i] = cells[i][0] + " " + cells[i][1] + " " + symbol;
            symbol = symbol.opponent();
        }
        return lines;
    }
}
