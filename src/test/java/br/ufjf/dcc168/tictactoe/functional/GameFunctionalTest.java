package br.ufjf.dcc168.tictactoe.functional;

import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.I1;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.I2;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.I3;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.I4;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.I5;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.I6;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.I7;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.I8;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.I9;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.V1;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.V10;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.V11;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.V2;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.V3;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.V4;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.V5;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.V6;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.V7;
import static br.ufjf.dcc168.tictactoe.domain.specification.EquivalenceClass.V8;
import static br.ufjf.dcc168.tictactoe.domain.support.GameAssertions.assertRejected;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import br.ufjf.dcc168.tictactoe.domain.Game;
import br.ufjf.dcc168.tictactoe.domain.GameStatus;
import br.ufjf.dcc168.tictactoe.domain.Position;
import br.ufjf.dcc168.tictactoe.domain.Symbol;
import br.ufjf.dcc168.tictactoe.domain.exception.InvalidMoveException.Reason;
import br.ufjf.dcc168.tictactoe.domain.report.TestCase;
import br.ufjf.dcc168.tictactoe.domain.support.Moves;

import org.junit.Test;

/**
 * TestSet-Func: os casos das Tabelas 2 (CT-PCE), 3 (CT-AVL) e 4 (CT-GCE), com ID, entrada, saída
 * esperada e classes copiados literalmente.
 *
 * <p>"turno=X" significa que a última jogada foi de O (ou que o tabuleiro está vazio, quando
 * qualquer símbolo pode começar).
 */
public class GameFunctionalTest {

    private final Game game = new Game();

    // ------------------------------------------------ Tabela 2: classes de equivalência (CT-PCE)

    @TestCase(
            id = "CT-PCE-01",
            input = "L=0, C=0, X, turno=X, célula=vazia estado=ATIVO",
            expected = "Jogada aceita; atualiza tabuleiro[0][0]=X",
            classes = {V1, V2, V4, V7, V3, V6})
    @Test
    public void ctPce01_xOnEmptyCell_accepted() {
        game.play(0, 0, "X");

        assertSymbolAt(Symbol.X, 0, 0);
        assertEquals(GameStatus.IN_PROGRESS, game.getStatus());
    }

    @TestCase(
            id = "CT-PCE-02",
            input = "L=2, C=2, O, turno=O, célula=vazia estado=ATIVO",
            expected = "Jogada aceita; atualiza tabuleiro[2][2]=O",
            classes = {V1, V2, V5, V7, V3, V6})
    @Test
    public void ctPce02_oOnItsTurn_accepted() {
        game.play(0, 0, "X");

        game.play(2, 2, "O");

        assertSymbolAt(Symbol.O, 2, 2);
        assertEquals(GameStatus.IN_PROGRESS, game.getStatus());
    }

    @TestCase(
            id = "CT-PCE-03",
            input = "L=1, C=1, X, turno=X, célula=vazia estado=ATIVO",
            expected = "Jogada aceita; atualiza tabuleiro[1][1]=X",
            classes = {V1, V2, V4, V7, V3, V6})
    @Test
    public void ctPce03_xOnCenterOnItsTurn_accepted() {
        game.play(0, 0, "X");
        game.play(2, 2, "O");

        game.play(1, 1, "X");

        assertSymbolAt(Symbol.X, 1, 1);
        assertEquals(GameStatus.IN_PROGRESS, game.getStatus());
    }

    @TestCase(
            id = "CT-PCE-04",
            input = "L=-1, C=0, X, turno=X",
            expected = "Erro: Linha inválida",
            classes = {I1, V2})
    @Test
    public void ctPce04_rowMinusOne_rejectedInvalidRow() {
        assertRejected(game, Reason.ROW_OUT_OF_BOUNDS, -1, 0, "X");
    }

    @TestCase(
            id = "CT-PCE-05",
            input = "L=3, C=2, X, turno=X",
            expected = "Erro: Linha inválida",
            classes = {I2, V2})
    @Test
    public void ctPce05_rowThree_rejectedInvalidRow() {
        assertRejected(game, Reason.ROW_OUT_OF_BOUNDS, 3, 2, "X");
    }

    @TestCase(
            id = "CT-PCE-06",
            input = "L=1, C=-1, X, turno=X",
            expected = "Erro: Coluna inválida",
            classes = {V1, I3})
    @Test
    public void ctPce06_columnMinusOne_rejectedInvalidColumn() {
        assertRejected(game, Reason.COLUMN_OUT_OF_BOUNDS, 1, -1, "X");
    }

    @TestCase(
            id = "CT-PCE-07",
            input = "L=1, C=3, X, turno=X",
            expected = "Erro: Coluna inválida",
            classes = {V1, I4})
    @Test
    public void ctPce07_columnThree_rejectedInvalidColumn() {
        assertRejected(game, Reason.COLUMN_OUT_OF_BOUNDS, 1, 3, "X");
    }

    @TestCase(
            id = "CT-PCE-08",
            input = "L=0, C=0, X, turno=X, célula=X",
            expected = "Erro: Célula ocupada",
            classes = {V1, V2, V4, V7, I5})
    @Test
    public void ctPce08_cellTakenByX_rejectedCellOccupied() {
        game.play(0, 0, "X");
        game.play(1, 1, "O");

        assertRejected(game, Reason.CELL_OCCUPIED, 0, 0, "X");
        assertSymbolAt(Symbol.X, 0, 0);
    }

    @TestCase(
            id = "CT-PCE-09",
            input = "L=0, C=0, X, turno=X, célula=O",
            expected = "Erro: Célula ocupada",
            classes = {V1, V2, V4, V7, I5})
    @Test
    public void ctPce09_cellTakenByO_rejectedCellOccupied() {
        game.play(1, 1, "X");
        game.play(0, 0, "O");

        assertRejected(game, Reason.CELL_OCCUPIED, 0, 0, "X");
        assertSymbolAt(Symbol.O, 0, 0);
    }

    @TestCase(
            id = "CT-PCE-10",
            input = "L=1, C=1, *, turno válido, célula=vazia",
            expected = "Erro: Símbolo inválido",
            classes = {V1, V2, I6})
    @Test
    public void ctPce10_asteriskSymbol_rejectedInvalidSymbol() {
        assertRejected(game, Reason.INVALID_SYMBOL, 1, 1, "*");
    }

    @TestCase(
            id = "CT-PCE-11",
            input = "L=1, C=1, O, turno=X, célula=vazia",
            expected = "Erro: Fora do turno",
            classes = {V1, V2, V5, I9})
    @Test
    public void ctPce11_oOnXTurn_rejectedOutOfTurn() {
        game.play(0, 0, "X");
        game.play(2, 2, "O");

        assertRejected(game, Reason.OUT_OF_TURN, 1, 1, "O");
    }

    @TestCase(
            id = "CT-PCE-12",
            input = "L=1, C=1, X, turno=X, estado=VITÓRIA",
            expected = "Erro: Jogo finalizado",
            classes = {V1, V2, V4, I7, V10})
    @Test
    public void ctPce12_moveAfterVictory_rejectedGameFinished() {
        Moves.playAlternating(game, Symbol.X, Moves.O_WINS_ROW_2);

        assertRejected(game, Reason.GAME_FINISHED, 1, 1, "X");
        assertEquals(GameStatus.O_WINS, game.getStatus());
    }

    @TestCase(
            id = "CT-PCE-13",
            input = "L=1, C=1, X, turno=X, estado=EMPATE",
            expected = "Erro: Jogo finalizado",
            classes = {V1, V2, V4, I8, V11})
    @Test
    public void ctPce13_moveAfterDraw_rejectedGameFinished() {
        Moves.playAlternating(game, Symbol.O, Moves.DRAW_STARTED_BY_O);

        assertRejected(game, Reason.GAME_FINISHED, 1, 1, "X");
        assertEquals(GameStatus.DRAW, game.getStatus());
    }

    @TestCase(
            id = "CT-PCE-14",
            input = "L=0, C=0, O, turno=O, célula=vazia, 8 jogadas anteriores",
            expected = "Jogada aceita; resultado: Empate (tabuleiro cheio)",
            classes = {V1, V2, V5, V7, V3, V10})
    @Test
    public void ctPce14_ninthMoveWithoutSequence_acceptedDraw() {
        Moves.playAlternating(game, Symbol.O, Moves.DRAW_MISSING_0_0);

        game.play(0, 0, "O");

        assertSymbolAt(Symbol.O, 0, 0);
        assertTrue(game.getBoard().isFull());
        assertEquals(GameStatus.DRAW, game.getStatus());
    }

    // ------------------------------------------------ Tabela 3: valores limite (CT-AVL)

    @TestCase(
            id = "CT-AVL-01",
            input = "(L=0,C=0)",
            expected = "Jogada aceita",
            classes = {V1, V2})
    @Test
    public void ctAvl01_lowerLimitOfRowAndColumn_accepted() {
        game.play(0, 0, "X");

        assertSymbolAt(Symbol.X, 0, 0);
    }

    @TestCase(
            id = "CT-AVL-02",
            input = "(L=2,C=2)",
            expected = "Jogada aceita",
            classes = {V1, V2})
    @Test
    public void ctAvl02_upperLimitOfRowAndColumn_accepted() {
        game.play(2, 2, "X");

        assertSymbolAt(Symbol.X, 2, 2);
    }

    @TestCase(
            id = "CT-AVL-03",
            input = "(L=-1,C=-1)",
            expected = "Jogada inválida",
            classes = {I1, I3})
    @Test
    public void ctAvl03_belowLowerLimit_rejected() {
        // A linha é verificada antes da coluna.
        assertRejected(game, Reason.ROW_OUT_OF_BOUNDS, -1, -1, "X");
    }

    @TestCase(
            id = "CT-AVL-04",
            input = "(L=3,C=3)",
            expected = "Jogada inválida",
            classes = {I2, I4})
    @Test
    public void ctAvl04_aboveUpperLimit_rejected() {
        assertRejected(game, Reason.ROW_OUT_OF_BOUNDS, 3, 3, "X");
    }

    @TestCase(
            id = "CT-AVL-05",
            input = "(X,L=1,C=1) (estado=célula vazia)",
            expected = "Jogada aceita",
            classes = {V3})
    @Test
    public void ctAvl05_emptyCell_accepted() {
        game.play(1, 1, "X");

        assertSymbolAt(Symbol.X, 1, 1);
    }

    @TestCase(
            id = "CT-AVL-06",
            input = "(X,L=1,C=1) (estado=célula ocupada)",
            expected = "Jogada inválida",
            classes = {I5})
    @Test
    public void ctAvl06_occupiedCell_rejected() {
        game.play(1, 1, "X");
        game.play(0, 0, "O");

        assertRejected(game, Reason.CELL_OCCUPIED, 1, 1, "X");
    }

    @TestCase(
            id = "CT-AVL-07",
            input = "(X,L=1,C=1,O) (estado=tabuleiro vazio)",
            expected = "Jogada aceita",
            classes = {V4})
    @Test
    public void ctAvl07_xStartsOnEmptyBoard_accepted() {
        // No tabuleiro vazio qualquer símbolo pode começar, então não há turno a respeitar.
        game.play(1, 1, "X");

        assertSymbolAt(Symbol.X, 1, 1);
        assertEquals(Symbol.O, game.getNextPlayer());
    }

    @TestCase(
            id = "CT-AVL-08",
            input = "(Z,L=1,C=1,O) (estado=tabuleiro vazio)",
            expected = "Jogada inválida, Símbolo inválido",
            classes = {I6})
    @Test
    public void ctAvl08_symbolZ_rejectedInvalidSymbol() {
        assertRejected(game, Reason.INVALID_SYMBOL, 1, 1, "Z");
    }

    // ------------------------------------------------ Tabela 4: grafo de causa-efeito (CT-GCE)

    @TestCase(
            id = "CT-GCE-01",
            input = "L=0,C=0,X,turno=X,vazio,ATIVO",
            expected = "Aceita; turno alterna",
            classes = {V1, V2, V3, V4, V6, V7})
    @Test
    public void ctGce01_validMove_acceptedAndTurnAlternates() {
        game.play(0, 0, "X");

        assertSymbolAt(Symbol.X, 0, 0);
        assertEquals(Symbol.O, game.getNextPlayer());
        assertEquals(GameStatus.IN_PROGRESS, game.getStatus());
    }

    @TestCase(
            id = "CT-GCE-02",
            input =
                    "células (n,0), (n,1), (n,2) preenchidas com o mesmo símbolo para qualquer n"
                            + " tal que 0<=n<=2",
            expected = "Vitória; jogo finaliza",
            classes = {V8})
    @Test
    public void ctGce02_anyRowWithThreeEqual_victory() {
        for (int n = 0; n <= 2; n++) {
            int otherRow = (n + 1) % 3;
            int[][] cells = {{n, 0}, {otherRow, 0}, {n, 1}, {otherRow, 1}, {n, 2}};

            assertVictoryOfX(cells);
        }
    }

    @TestCase(
            id = "CT-GCE-03",
            input =
                    "células (0,n), (1,n), (2,n) preenchidas com o mesmo símbolo para qualquer n"
                            + " tal que 0<=n<=2",
            expected = "Vitória; jogo finaliza",
            classes = {V8})
    @Test
    public void ctGce03_anyColumnWithThreeEqual_victory() {
        for (int n = 0; n <= 2; n++) {
            int otherColumn = (n + 1) % 3;
            int[][] cells = {{0, n}, {0, otherColumn}, {1, n}, {1, otherColumn}, {2, n}};

            assertVictoryOfX(cells);
        }
    }

    @TestCase(
            id = "CT-GCE-04",
            input = "células (0,0), (1,1), (2,2) preenchidas com o mesmo símbolo",
            expected = "Vitória; jogo finaliza",
            classes = {V8})
    @Test
    public void ctGce04_mainDiagonalWithThreeEqual_victory() {
        assertVictoryOfX(new int[][] {{0, 0}, {0, 1}, {1, 1}, {0, 2}, {2, 2}});
    }

    @TestCase(
            id = "CT-GCE-05",
            input = "células (0,2), (1,1), (2,0) preenchidas com o mesmo símbolo",
            expected = "Vitória; jogo finaliza",
            classes = {V8})
    @Test
    public void ctGce05_antiDiagonalWithThreeEqual_victory() {
        assertVictoryOfX(new int[][] {{0, 2}, {0, 0}, {1, 1}, {0, 1}, {2, 0}});
    }

    @TestCase(
            id = "CT-GCE-06",
            input = "L=0, C=2,O (sem 3 iguais)",
            expected = "Empate; jogo finaliza",
            classes = {V11})
    @Test
    public void ctGce06_lastCellWithoutSequence_draw() {
        Moves.playAlternating(game, Symbol.O, Moves.DRAW_MISSING_0_2);

        game.play(0, 2, "O");

        assertEquals(GameStatus.DRAW, game.getStatus());
        assertTrue(game.getStatus().isFinished());
    }

    @TestCase(
            id = "CT-GCE-07",
            input = "L=-1, C=0,X",
            expected = "Erro: Posição inválida",
            classes = {I1})
    @Test
    public void ctGce07_rowOutOfBoard_rejectedInvalidPosition() {
        // Linha fora do tabuleiro: a posição é inválida e a mensagem é "Linha inválida".
        assertRejected(game, Reason.ROW_OUT_OF_BOUNDS, -1, 0, "X");
    }

    @TestCase(
            id = "CT-GCE-08",
            input = "L=0, C=0 (já=X), X",
            expected = "Erro: Célula ocupada",
            classes = {I5})
    @Test
    public void ctGce08_cellAlreadyX_rejectedCellOccupied() {
        game.play(0, 0, "X");
        game.play(1, 1, "O");

        assertRejected(game, Reason.CELL_OCCUPIED, 0, 0, "X");
    }

    @TestCase(
            id = "CT-GCE-09",
            input = "L=0, C=0,*,válido",
            expected = "Erro: Símbolo inválido",
            classes = {I6})
    @Test
    public void ctGce09_asteriskSymbol_rejectedInvalidSymbol() {
        assertRejected(game, Reason.INVALID_SYMBOL, 0, 0, "*");
    }

    @TestCase(
            id = "CT-GCE-10",
            input = "L=0, C=0,O,turno=X",
            expected = "Erro: Fora do turno",
            classes = {I9})
    @Test
    public void ctGce10_oOnXTurn_rejectedOutOfTurn() {
        game.play(1, 1, "X");
        game.play(2, 2, "O");

        assertRejected(game, Reason.OUT_OF_TURN, 0, 0, "O");
    }

    @TestCase(
            id = "CT-GCE-11",
            input = "L=1, C=1,X,estado=VITÓRIA",
            expected = "Erro: Jogo finalizado",
            classes = {I7})
    @Test
    public void ctGce11_moveAfterVictory_rejectedGameFinished() {
        Moves.playAlternating(game, Symbol.X, Moves.O_WINS_ROW_2);

        assertRejected(game, Reason.GAME_FINISHED, 1, 1, "X");
    }

    // ------------------------------------------------ apoio

    private void assertSymbolAt(Symbol expected, int row, int column) {
        assertEquals(expected, game.getBoard().getSymbolAt(new Position(row, column)));
    }

    /** X começa e completa a sequência na 5ª jogada, numa partida nova. */
    private static void assertVictoryOfX(int[][] cells) {
        Game newGame = new Game();
        Moves.playAlternating(newGame, Symbol.X, cells);

        assertEquals(GameStatus.X_WINS, newGame.getStatus());
        assertTrue(newGame.getStatus().isFinished());
    }
}
