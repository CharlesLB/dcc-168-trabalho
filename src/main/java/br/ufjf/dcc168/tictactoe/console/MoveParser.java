package br.ufjf.dcc168.tictactoe.console;

import br.ufjf.dcc168.tictactoe.console.exception.InvalidInputException;
import br.ufjf.dcc168.tictactoe.domain.Game;

/** Lê a jogada digitada, no formato "linha coluna símbolo" (ex.: 0 2 X), e a aplica ao jogo. */
public final class MoveParser {

    private MoveParser() {}

    public static void playOn(Game game, String input) {
        String[] parts = input.trim().split("\\s+");
        if (parts.length != 3) {
            throw new InvalidInputException("Informe linha, coluna e símbolo (ex.: 0 2 X)");
        }
        game.play(toInt(parts[0]), toInt(parts[1]), parts[2]);
    }

    private static int toInt(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException error) {
            throw new InvalidInputException("'" + text + "' não é um número");
        }
    }
}
