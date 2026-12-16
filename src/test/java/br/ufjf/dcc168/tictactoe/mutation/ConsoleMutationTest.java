package br.ufjf.dcc168.tictactoe.mutation;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import br.ufjf.dcc168.tictactoe.console.ConsoleGame;
import br.ufjf.dcc168.tictactoe.domain.Game;
import br.ufjf.dcc168.tictactoe.domain.report.TestCase;
import br.ufjf.dcc168.tictactoe.domain.support.Moves;
import br.ufjf.dcc168.tictactoe.domain.support.RecordingOutputPrinter;
import br.ufjf.dcc168.tictactoe.domain.support.ScriptedInputReader;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

/**
 * TestSet-Mut (Parte III-B): o TestSet-Func e o TestSet-Estr conferem o resultado das jogadas e as
 * mensagens de erro de entrada, mas nenhum caso confere o tabuleiro desenhado, o título, o pedido
 * de jogada nem a mensagem de uma jogada rejeitada pelo domínio. Por isso os mutantes de {@code
 * BoardRenderer}, de parte de {@code ConsoleGame} e da mensagem de {@code InvalidMoveException}
 * sobreviveram na Parte III-A. Os casos abaixo conferem o texto exato da saída (SPEC, seção 8.4, e
 * o formato do tabuleiro documentado em {@code BoardRenderer}).
 */
public class ConsoleMutationTest {

    private static final String TITLE = "Jogo da Velha";
    private static final String COLUMN_HEADER = "    0   1   2";
    private static final String ROW_SEPARATOR = "   ---+---+---";
    private static final String X_PROMPT = "Vez de X. Digite linha e coluna (ex.: 0 2):";
    private static final String O_PROMPT = "Vez de O. Digite linha e coluna (ex.: 0 2):";
    private static final String END_OF_INPUT = "Entrada encerrada. Partida interrompida.";

    private final Game game = new Game();
    private final RecordingOutputPrinter printer = new RecordingOutputPrinter();

    @TestCase(
            id = "CM01",
            input = "<> (entrada vazia)",
            expected =
                    "Saída exata: título, tabuleiro vazio (cabeçalho, 3 linhas e 2 separadores),"
                            + " \"Vez de X. Digite linha e coluna (ex.: 0 2):\" e \"Entrada"
                            + " encerrada. Partida interrompida.\"",
            requirement =
                    "ConsoleGame.run (título), ConsoleGame.playUntilFinished (desenho antes da"
                            + " jogada), ConsoleGame.playOneTurn (pedido de jogada) e"
                            + " BoardRenderer.render/formatRow com células vazias")
    @Test
    public void cm01_emptyInput_printsTitleEmptyBoardAndPrompt() {
        runConsoleWith();

        assertEquals(
                Arrays.asList(
                        TITLE,
                        COLUMN_HEADER,
                        "0     |   |",
                        ROW_SEPARATOR,
                        "1     |   |",
                        ROW_SEPARATOR,
                        "2     |   |",
                        X_PROMPT,
                        END_OF_INPUT),
                printer.getLines());
    }

    @TestCase(
            id = "CM02",
            input = "<X(0,0), O(1,1), X(0,2)>",
            expected =
                    "Último tabuleiro desenhado: \"0   X |   | X\", \"1     | O |\", \"2     |  "
                            + " |\"; depois \"Vez de O. Digite linha e coluna (ex.: 0 2):\"",
            requirement =
                    "BoardRenderer.formatCell (célula com símbolo) e ConsoleGame.playOneTurn"
                            + " (pedido de jogada com O)")
    @Test
    public void cm02_threeMoves_drawsSymbolsInTheirCells() {
        runConsoleWith("0 0", "1 1", "0 2");

        assertEquals(
                Arrays.asList(
                        COLUMN_HEADER,
                        "0   X |   | X",
                        ROW_SEPARATOR,
                        "1     | O |",
                        ROW_SEPARATOR,
                        "2     |   |",
                        O_PROMPT,
                        END_OF_INPUT),
                lastLines(8));
    }

    @TestCase(
            id = "CM03",
            input = "<X(0,0), O(1,0), X(0,1), O(1,1), X(0,2)>",
            expected =
                    "Tabuleiro final desenhado antes do resultado: \"0   X | X | X\", \"1   O |"
                            + " O |\", \"2     |   |\"; depois \"X venceu!\"",
            requirement = "ConsoleGame.showResult (desenho do tabuleiro final)")
    @Test
    public void cm03_xWins_drawsFinalBoardBeforeResult() {
        runConsoleWith(Moves.asTypedLines(Moves.X_WINS_ROW_0));

        assertEquals(
                Arrays.asList(
                        COLUMN_HEADER,
                        "0   X | X | X",
                        ROW_SEPARATOR,
                        "1   O | O |",
                        ROW_SEPARATOR,
                        "2     |   |",
                        "X venceu!"),
                lastLines(7));
    }

    @TestCase(
            id = "CM04",
            input = "<\"0 0\", \"0 0\">",
            expected = "Mensagem \"Jogada inválida: célula já ocupada\"; vez de O",
            requirement =
                    "InvalidMoveException (mensagem passada ao construtor) e"
                            + " InvalidMoveException.Reason.getMessage")
    @Test
    public void cm04_occupiedCellOnConsole_showsCellOccupiedMessage() {
        runConsoleWith("0 0", "0 0");

        assertTrue(printer.getLines().contains("Jogada inválida: célula já ocupada"));
        assertEquals(O_PROMPT, printer.getLines().get(printer.getLines().size() - 2));
    }

    private void runConsoleWith(String... typedLines) {
        new ConsoleGame(game, new ScriptedInputReader(typedLines), printer).run();
    }

    private List<String> lastLines(int count) {
        List<String> lines = printer.getLines();
        return lines.subList(lines.size() - count, lines.size());
    }
}
