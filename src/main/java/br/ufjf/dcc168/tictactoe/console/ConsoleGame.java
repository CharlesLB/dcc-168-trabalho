package br.ufjf.dcc168.tictactoe.console;

import br.ufjf.dcc168.tictactoe.console.exception.InvalidInputException;
import br.ufjf.dcc168.tictactoe.domain.Game;
import br.ufjf.dcc168.tictactoe.domain.GameStatus;
import br.ufjf.dcc168.tictactoe.domain.Symbol;
import br.ufjf.dcc168.tictactoe.domain.exception.InvalidMoveException;
import br.ufjf.dcc168.tictactoe.io.InputReader;
import br.ufjf.dcc168.tictactoe.io.OutputPrinter;
import br.ufjf.dcc168.tictactoe.io.exception.InputExhaustedException;

public class ConsoleGame {

    private final Game game;
    private final InputReader reader;
    private final OutputPrinter printer;
    private final BoardRenderer renderer;

    public ConsoleGame(Game game, InputReader reader, OutputPrinter printer) {
        this.game = game;
        this.reader = reader;
        this.printer = printer;
        this.renderer = new BoardRenderer(printer);
    }

    public void run() {
        printer.printLine("Jogo da Velha");
        try {
            playUntilFinished();
            showResult();
        } catch (InputExhaustedException endOfInput) {
            printer.printLine("Entrada encerrada. Partida interrompida.");
        }
    }

    private void playUntilFinished() {
        while (!game.getStatus().isFinished()) {
            renderer.render(game.getBoard());
            playOneTurn();
        }
    }

    private void showResult() {
        renderer.render(game.getBoard());
        printer.printLine(describeResult(game.getStatus()));
    }

    private void playOneTurn() {
        printer.printLine(describeTurn() + " Digite linha, coluna e símbolo (ex.: 0 2 X):");
        String input = reader.readLine();
        try {
            MoveParser.playOn(game, input);
        } catch (InvalidInputException | InvalidMoveException error) {
            printer.printLine("Erro: " + error.getMessage());
        }
    }

    private String describeTurn() {
        Symbol nextPlayer = game.getNextPlayer();
        return nextPlayer == null ? "Qualquer símbolo começa." : "Vez de " + nextPlayer + ".";
    }

    private String describeResult(GameStatus status) {
        switch (status) {
            case X_WINS:
                return "X venceu!";
            case O_WINS:
                return "O venceu!";
            default:
                return "Empate!";
        }
    }
}
