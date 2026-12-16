package br.ufjf.dcc168.tictactoe.domain.support;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import br.ufjf.dcc168.tictactoe.domain.Game;
import br.ufjf.dcc168.tictactoe.domain.GameStatus;
import br.ufjf.dcc168.tictactoe.domain.Symbol;
import br.ufjf.dcc168.tictactoe.domain.exception.InvalidMoveException;
import br.ufjf.dcc168.tictactoe.domain.exception.InvalidMoveException.Reason;

public final class GameAssertions {

    private GameAssertions() {}

    /**
     * A jogada é rejeitada com o motivo esperado, e o tabuleiro, o turno e o estado do jogo ficam
     * como estavam.
     */
    public static void assertRejected(
            Game game, Reason expectedReason, int row, int column, String symbol) {
        int filledCellsBefore = game.getBoard().countFilledCells();
        Symbol nextPlayerBefore = game.getNextPlayer();
        GameStatus statusBefore = game.getStatus();

        InvalidMoveException error =
                assertThrows(InvalidMoveException.class, () -> game.play(row, column, symbol));

        assertEquals(expectedReason, error.getReason());
        assertEquals(filledCellsBefore, game.getBoard().countFilledCells());
        assertEquals(nextPlayerBefore, game.getNextPlayer());
        assertEquals(statusBefore, game.getStatus());
    }
}
