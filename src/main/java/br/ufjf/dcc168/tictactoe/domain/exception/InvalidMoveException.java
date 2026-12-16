package br.ufjf.dcc168.tictactoe.domain.exception;

public class InvalidMoveException extends RuntimeException {

    /**
     * Na ordem em que o Game verifica a jogada. A mensagem é o texto exibido depois de "Erro: ".
     */
    public enum Reason {
        ROW_OUT_OF_BOUNDS("Linha inválida"),
        COLUMN_OUT_OF_BOUNDS("Coluna inválida"),
        INVALID_SYMBOL("Símbolo inválido"),
        GAME_FINISHED("Jogo finalizado"),
        OUT_OF_TURN("Fora do turno"),
        CELL_OCCUPIED("Célula ocupada");

        private final String message;

        Reason(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }

    private final Reason reason;

    public InvalidMoveException(Reason reason) {
        super(reason.getMessage());
        this.reason = reason;
    }

    public Reason getReason() {
        return reason;
    }
}
