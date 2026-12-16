package br.ufjf.dcc168.tictactoe.domain.specification;

import static br.ufjf.dcc168.tictactoe.domain.causeeffect.CauseEffectGraph.and;
import static br.ufjf.dcc168.tictactoe.domain.causeeffect.CauseEffectGraph.not;

import br.ufjf.dcc168.tictactoe.domain.causeeffect.CauseEffectGraph;
import br.ufjf.dcc168.tictactoe.domain.causeeffect.Node;

/**
 * Grafo de causa-efeito de uma jogada, do qual saem os casos CT-GCE.
 *
 * <p>Fonte única do grafo: o ReportGenerator gera a partir daqui o .dot, a imagem PNG e a tabela de
 * decisão. Cada causa corresponde à condição de mesmo número da Tabela 1 (C1 linha, C2 coluna, C3
 * célula, C4 símbolo, C5 estado do jogo, C6 alternância, C7 sequência e C8 tabuleiro). A estrutura
 * segue a ordem das verificações: linha, coluna, símbolo, estado do jogo, turno e célula; a vitória
 * é verificada antes do empate.
 */
public final class CauseEffectSpecification {

    private CauseEffectSpecification() {}

    public static CauseEffectGraph build() {
        CauseEffectGraph graph = new CauseEffectGraph("Grafo de Causa-Efeito: jogada");

        // Causas
        Node rowValid = graph.cause("C1", "Linha entre 0 e 2");
        Node columnValid = graph.cause("C2", "Coluna entre 0 e 2");
        Node cellEmpty = graph.cause("C3", "Célula vazia");
        Node symbolValid = graph.cause("C4", "Símbolo é X ou O");
        Node gameActive = graph.cause("C5", "Jogo ATIVO");
        Node symbolsAlternate = graph.cause("C6", "Símbolo diferente\nda última jogada");
        Node formsSequence = graph.cause("C7", "Jogada forma\n3 iguais");
        Node fillsBoard = graph.cause("C8", "Jogada enche\no tabuleiro");

        // Nós intermediários
        Node validPosition = graph.intermediate("N1", and(rowValid, columnValid));
        Node moveAccepted =
                graph.intermediate(
                        "N2",
                        and(validPosition, symbolValid, gameActive, symbolsAlternate, cellEmpty));

        // Efeitos
        graph.effect("E1", "Erro: Posição inválida", not(validPosition));
        graph.effect("E2", "Erro: Símbolo inválido", and(validPosition, not(symbolValid)));
        graph.effect(
                "E3", "Erro: Jogo finalizado", and(validPosition, symbolValid, not(gameActive)));
        graph.effect(
                "E4",
                "Erro: Fora do turno",
                and(validPosition, symbolValid, gameActive, not(symbolsAlternate)));
        graph.effect(
                "E5",
                "Erro: Célula ocupada",
                and(validPosition, symbolValid, gameActive, symbolsAlternate, not(cellEmpty)));
        graph.effect("E6", "Vitória; jogo finaliza", and(moveAccepted, formsSequence));
        graph.effect(
                "E7", "Empate; jogo finaliza", and(moveAccepted, not(formsSequence), fillsBoard));
        graph.effect(
                "E8",
                "Aceita; turno alterna",
                and(moveAccepted, not(formsSequence), not(fillsBoard)));

        return graph;
    }
}
