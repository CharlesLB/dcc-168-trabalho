package br.ufjf.dcc168.tictactoe.domain;

import br.ufjf.dcc168.tictactoe.domain.exception.InvalidMoveException;
import br.ufjf.dcc168.tictactoe.domain.exception.InvalidMoveException.Reason;

/**
 * Como a validação acontece na construção, uma posição fora do tabuleiro é rejeitada antes de
 * qualquer outra verificação da jogada. A linha é verificada antes da coluna.
 */
public final class Position {

    private final int row;
    private final int column;

    public Position(int row, int column) {
        if (isOutOfBounds(row)) {
            throw new InvalidMoveException(Reason.ROW_OUT_OF_BOUNDS);
        }
        if (isOutOfBounds(column)) {
            throw new InvalidMoveException(Reason.COLUMN_OUT_OF_BOUNDS);
        }
        this.row = row;
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    @Override
    public String toString() {
        return "(" + row + ", " + column + ")";
    }

    private static boolean isOutOfBounds(int index) {
        return index < 0 || index >= Board.SIZE;
    }
}
