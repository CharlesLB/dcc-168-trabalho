package br.ufjf.dcc168.tictactoe.domain;

import br.ufjf.dcc168.tictactoe.domain.exception.InvalidMoveException;
import br.ufjf.dcc168.tictactoe.domain.exception.InvalidMoveException.Reason;

/**
 * Uma partida. Qualquer símbolo pode fazer a primeira jogada; depois os símbolos se alternam.
 *
 * <p>Ordem das verificações de uma jogada: linha, coluna, símbolo, estado do jogo, turno e célula.
 * Uma jogada rejeitada não altera o tabuleiro nem o turno.
 */
public class Game {

    private final Board board = new Board();
    private Symbol lastPlayer;
    private GameStatus status = GameStatus.IN_PROGRESS;

    public void play(int row, int column, String symbolText) {
        Position position = new Position(row, column);
        Symbol symbol = Symbol.fromText(symbolText);
        if (status.isFinished()) {
            throw new InvalidMoveException(Reason.GAME_FINISHED);
        }
        if (symbol == lastPlayer) {
            throw new InvalidMoveException(Reason.OUT_OF_TURN);
        }
        board.place(symbol, position);
        lastPlayer = symbol;

        // A vitória é verificada antes do empate, então completar uma linha na 9ª jogada é vitória.
        if (board.hasCompleteLine(symbol)) {
            status = GameStatus.victoryOf(symbol);
        } else if (board.isFull()) {
            status = GameStatus.DRAW;
        }
    }

    /** Retorna null antes da primeira jogada, quando qualquer símbolo pode começar. */
    public Symbol getNextPlayer() {
        return lastPlayer == null ? null : lastPlayer.opponent();
    }

    public GameStatus getStatus() {
        return status;
    }

    public Board getBoard() {
        return board;
    }
}
