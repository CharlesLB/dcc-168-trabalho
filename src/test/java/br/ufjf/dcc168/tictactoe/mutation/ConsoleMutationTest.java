package br.ufjf.dcc168.tictactoe.mutation;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import br.ufjf.dcc168.tictactoe.console.ConsoleGame;
import br.ufjf.dcc168.tictactoe.domain.Game;
import br.ufjf.dcc168.tictactoe.domain.Position;
import br.ufjf.dcc168.tictactoe.domain.Symbol;
import br.ufjf.dcc168.tictactoe.domain.report.TestCase;
import br.ufjf.dcc168.tictactoe.domain.support.RecordingOutputPrinter;
import br.ufjf.dcc168.tictactoe.domain.support.ScriptedInputReader;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

/**
 * TestSet-Mut: casos criados para matar os mutantes que sobreviveram ao TestSet-Func e ao
 * TestSet-Estr. Quase todos estão na apresentação do console (tabuleiro, título, pedido de jogada),
 * que os outros casos executam sem conferir. As saídas esperadas vêm da especificação e do formato
 * de desenho do console, não da execução do programa.
 */
public class ConsoleMutationTest {

    private static final String TITLE = "Jogo da Velha";
    private static final String COLUMN_HEADER = "    0   1   2";
    private static final String ROW_SEPARATOR = "   ---+---+---";
    private static final String FIRST_PROMPT =
            "Qualquer símbolo começa. Digite linha, coluna e símbolo (ex.: 0 2 X):";
    private static final String O_PROMPT = "Vez de O. Digite linha, coluna e símbolo (ex.: 0 2 X):";
    private static final String END_OF_INPUT = "Entrada encerrada. Partida interrompida.";

    private final RecordingOutputPrinter printer = new RecordingOutputPrinter();

    @TestCase(
            id = "CM01",
            input = "<> (entrada vazia)",
            expected =
                    "Saída exata: título, tabuleiro vazio (cabeçalho, 3 linhas e 2 separadores),"
                            + " \"Qualquer símbolo começa. Digite linha, coluna e símbolo (ex.: 0 2"
                            + " X):\" e \"Entrada encerrada. Partida interrompida.\"",
            requirement =
                    "ConsoleGame.run (título e fim da entrada), ConsoleGame.playUntilFinished"
                            + " (desenho antes da jogada), ConsoleGame.playOneTurn e describeTurn"
                            + " (pedido da primeira jogada), BoardRenderer.render e formatRow com"
                            + " células vazias")
    @Test
    public void cm01_emptyInput_printsTitleEmptyBoardAndFirstPrompt() {
        runConsoleWith();

        List<String> expected =
                Arrays.asList(
                        TITLE,
                        COLUMN_HEADER,
                        "0     |   |",
                        ROW_SEPARATOR,
                        "1     |   |",
                        ROW_SEPARATOR,
                        "2     |   |",
                        FIRST_PROMPT,
                        END_OF_INPUT);
        assertEquals(expected, printer.getLines());
    }

    @TestCase(
            id = "CM02",
            input = "<\"0 0 X\", \"1 1 O\", \"0 2 X\">",
            expected =
                    "Último tabuleiro desenhado: \"0   X |   | X\", \"1     | O |\", \"2     |  "
                            + " |\"; depois \"Vez de O. Digite linha, coluna e símbolo (ex.: 0 2"
                            + " X):\"",
            requirement =
                    "BoardRenderer.formatCell (célula com símbolo) e ConsoleGame.describeTurn"
                            + " (pedido de jogada com o próximo símbolo)")
    @Test
    public void cm02_threeMoves_drawsSymbolsAndAsksForO() {
        runConsoleWith("0 0 X", "1 1 O", "0 2 X");

        List<String> expected =
                Arrays.asList(
                        COLUMN_HEADER,
                        "0   X |   | X",
                        ROW_SEPARATOR,
                        "1     | O |",
                        ROW_SEPARATOR,
                        "2     |   |",
                        O_PROMPT,
                        END_OF_INPUT);
        assertEquals(expected, lastLines(expected.size()));
    }

    @TestCase(
            id = "CM03",
            input = "<\"0 0 X\", \"1 0 O\", \"0 1 X\", \"1 1 O\", \"0 2 X\">",
            expected =
                    "Tabuleiro final desenhado antes do resultado: \"0   X | X | X\", \"1   O |"
                            + " O |\", \"2     |   |\"; depois \"X venceu!\"",
            requirement = "ConsoleGame.showResult (desenho do tabuleiro final)")
    @Test
    public void cm03_xWins_drawsFinalBoardBeforeResult() {
        runConsoleWith("0 0 X", "1 0 O", "0 1 X", "1 1 O", "0 2 X");

        List<String> expected =
                Arrays.asList(
                        COLUMN_HEADER,
                        "0   X | X | X",
                        ROW_SEPARATOR,
                        "1   O | O |",
                        ROW_SEPARATOR,
                        "2     |   |",
                        "X venceu!");
        assertEquals(expected, lastLines(expected.size()));
    }

    @TestCase(
            id = "CM04",
            input = "<\"0 0 X\", \"0 0 O\">",
            expected = "Mensagem \"Erro: Célula ocupada\"; vez de O",
            requirement =
                    "InvalidMoveException (mensagem passada ao construtor) e"
                            + " InvalidMoveException.Reason.getMessage")
    @Test
    public void cm04_occupiedCellOnConsole_printsCellOccupied() {
        runConsoleWith("0 0 X", "0 0 O");

        List<String> lines = printer.getLines();
        assertTrue(lines.contains("Erro: Célula ocupada"));
        assertEquals(O_PROMPT, lines.get(lines.size() - 2));
    }

    @TestCase(
            id = "CM05",
            input = "<\"  0 0 X\"> (espaços antes da jogada)",
            expected = "Jogada aceita em (0,0); vez de O",
            requirement = "MoveParser.playOn (remoção dos espaços nas pontas com trim)")
    @Test
    public void cm05_leadingSpaces_moveAccepted() {
        Game game = runConsoleWith("  0 0 X");

        assertEquals(Symbol.X, game.getBoard().getSymbolAt(new Position(0, 0)));
        assertEquals(Symbol.O, game.getNextPlayer());
    }

    private Game runConsoleWith(String... lines) {
        Game game = new Game();
        new ConsoleGame(game, new ScriptedInputReader(lines), printer).run();
        return game;
    }

    private List<String> lastLines(int count) {
        List<String> lines = printer.getLines();
        return lines.subList(lines.size() - count, lines.size());
    }
}
