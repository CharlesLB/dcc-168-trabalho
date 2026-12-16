package br.ufjf.dcc168.tictactoe.structural;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import br.ufjf.dcc168.tictactoe.console.ConsoleGame;
import br.ufjf.dcc168.tictactoe.domain.Game;
import br.ufjf.dcc168.tictactoe.domain.Symbol;
import br.ufjf.dcc168.tictactoe.domain.report.TestCase;
import br.ufjf.dcc168.tictactoe.domain.support.Moves;
import br.ufjf.dcc168.tictactoe.domain.support.RecordingOutputPrinter;
import br.ufjf.dcc168.tictactoe.domain.support.ScriptedInputReader;

import org.junit.Test;

/**
 * TestSet-Estr: os casos do TestSet-Func chamam o domínio diretamente, então o console só executa
 * no CE05 (partida vencida por X). Estes casos cobrem os ramos e os tratamentos de erro que faltam,
 * com entrada simulada e saída gravada.
 */
public class ConsoleStructuralTest {

    private final RecordingOutputPrinter printer = new RecordingOutputPrinter();

    @TestCase(
            id = "CE06",
            input =
                    "Console com as linhas \"0 0 X\", \"2 0 O\", \"0 1 X\", \"2 1 O\", \"1 2 X\", \"2 2 O\"",
            expected = "Última linha: \"O venceu!\"",
            requirement = "ConsoleGame.describeResult: caso O_WINS do switch (linhas 67 e 68)")
    @Test
    public void ce06_oWinsOnConsole_printsOWins() {
        runConsoleWith(Moves.asTypedLines(Symbol.X, Moves.O_WINS_ROW_2));

        assertEquals("O venceu!", printer.getLastLine());
    }

    @TestCase(
            id = "CE07",
            input =
                    "Console com as linhas \"0 0 O\", \"0 1 X\", \"0 2 O\", \"1 1 X\", \"1 0 O\","
                            + " \"2 0 X\", \"2 1 O\", \"1 2 X\", \"2 2 O\"",
            expected = "Última linha: \"Empate!\"",
            requirement = "ConsoleGame.describeResult: caso default do switch (linhas 69 e 70)")
    @Test
    public void ce07_drawOnConsole_printsDraw() {
        runConsoleWith(Moves.asTypedLines(Symbol.O, Moves.DRAW_STARTED_BY_O));

        assertEquals("Empate!", printer.getLastLine());
    }

    @TestCase(
            id = "CE08",
            input = "Console com a linha \"a 1 X\"",
            expected = "Mensagem \"Erro: 'a' não é um número\"; tabuleiro vazio",
            requirement =
                    "MoveParser.toInt: tratamento de NumberFormatException (linhas 22 e 23);"
                            + " ConsoleGame.playOneTurn: tratamento do erro (linha 54); construtor"
                            + " de InvalidInputException")
    @Test
    public void ce08_nonNumericRow_printsNotANumber() {
        Game game = runConsoleWith("a 1 X");

        assertTrue(printer.hasLineContaining("Erro: 'a' não é um número"));
        assertEquals(0, game.getBoard().countFilledCells());
    }

    @TestCase(
            id = "CE09",
            input = "Console com a linha \"1 1\"",
            expected =
                    "Mensagem \"Erro: Informe linha, coluna e símbolo (ex.: 0 2 X)\"; tabuleiro vazio",
            requirement =
                    "MoveParser.playOn: ramo verdadeiro de parts.length != 3 (linha 13 para a 14)")
    @Test
    public void ce09_twoValues_printsHowToTypeAMove() {
        Game game = runConsoleWith("1 1");

        assertTrue(printer.hasLineContaining("Erro: Informe linha, coluna e símbolo (ex.: 0 2 X)"));
        assertEquals(0, game.getBoard().countFilledCells());
    }

    private Game runConsoleWith(String... lines) {
        Game game = new Game();
        new ConsoleGame(game, new ScriptedInputReader(lines), printer).run();
        return game;
    }
}
