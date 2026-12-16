package br.ufjf.dcc168.tictactoe.domain.specification;

import static br.ufjf.dcc168.tictactoe.domain.specification.InputCondition.BOARD;
import static br.ufjf.dcc168.tictactoe.domain.specification.InputCondition.CELL;
import static br.ufjf.dcc168.tictactoe.domain.specification.InputCondition.COLUMN;
import static br.ufjf.dcc168.tictactoe.domain.specification.InputCondition.GAME_STATE;
import static br.ufjf.dcc168.tictactoe.domain.specification.InputCondition.ROW;
import static br.ufjf.dcc168.tictactoe.domain.specification.InputCondition.SEQUENCE;
import static br.ufjf.dcc168.tictactoe.domain.specification.InputCondition.SYMBOL;
import static br.ufjf.dcc168.tictactoe.domain.specification.InputCondition.TURN_ALTERNATION;

/** Classes de equivalência da Tabela 1, com o texto literal da tabela. */
public enum EquivalenceClass {
    V1(ROW, "0 ≤ linha ≤ 2"),
    I1(ROW, "linha < 0"),
    I2(ROW, "linha > 2"),

    V2(COLUMN, "0 ≤ coluna ≤ 2"),
    I3(COLUMN, "coluna < 0"),
    I4(COLUMN, "coluna > 2"),

    V3(CELL, "célula vazia"),
    I5(CELL, "célula ocupada"),

    V4(SYMBOL, "X"),
    V5(SYMBOL, "O"),
    I6(SYMBOL, "outro símbolo"),

    V6(GAME_STATE, "ATIVO"),
    I7(GAME_STATE, "VITÓRIA"),
    I8(GAME_STATE, "EMPATE"),

    V7(TURN_ALTERNATION, "Jogada do símbolo após o símbolo oposto"),
    I9(TURN_ALTERNATION, "Duas jogadas consecutivas do mesmo símbolo"),

    V8(SEQUENCE, "3 iguais (vitória)"),
    I10(SEQUENCE, "sem sequência"),

    V9(BOARD, "vazio"),
    V10(BOARD, "parcial"),
    V11(BOARD, "cheio"),
    I11(BOARD, "estado corrompido (>9)");

    private final InputCondition condition;
    private final String description;

    EquivalenceClass(InputCondition condition, String description) {
        this.condition = condition;
        this.description = description;
    }

    public InputCondition getCondition() {
        return condition;
    }

    public boolean isValid() {
        return name().startsWith("V");
    }

    /** Como na Tabela 1: "V1: 0 ≤ linha ≤ 2". */
    public String toTableText() {
        return name() + ": " + description;
    }
}
