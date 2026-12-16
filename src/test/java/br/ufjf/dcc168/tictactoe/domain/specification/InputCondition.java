package br.ufjf.dcc168.tictactoe.domain.specification;

/** Condições de entrada da Tabela 1, na ordem das linhas da tabela. */
public enum InputCondition {
    ROW("C1: Linha"),
    COLUMN("C2: Coluna"),
    CELL("C3: Célula (par ordenado linha e coluna)"),
    SYMBOL("C4: Símbolo"),
    GAME_STATE("C5: Estado do Jogo"),
    TURN_ALTERNATION("C6: Alternância de jogadas"),
    SEQUENCE("C7: Sequência"),
    BOARD("C8: Tabuleiro");

    private final String description;

    InputCondition(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
