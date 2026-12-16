package br.ufjf.dcc168.tictactoe.domain;

import br.ufjf.dcc168.tictactoe.domain.exception.InvalidMoveException;
import br.ufjf.dcc168.tictactoe.domain.exception.InvalidMoveException.Reason;

public enum Symbol {
    X,
    O;

    public Symbol opponent() {
        return this == X ? O : X;
    }

    /** Só "X" e "O" são símbolos válidos; qualquer outro texto é rejeitado (classe I6). */
    public static Symbol fromText(String text) {
        for (Symbol symbol : values()) {
            if (symbol.name().equals(text)) {
                return symbol;
            }
        }
        throw new InvalidMoveException(Reason.INVALID_SYMBOL);
    }
}
