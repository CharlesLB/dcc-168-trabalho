# Artefatos gerados para o relatório

**Tabela 1: Classes de Equivalência**

| Condição de Entrada | Classes de Equivalência Válidas | Classes de Equivalência Inválidas |
|---|---|---|
| C1: Linha | V1: 0 ≤ linha ≤ 2 | I1: linha \< 0, I2: linha > 2 |
| C2: Coluna | V2: 0 ≤ coluna ≤ 2 | I3: coluna \< 0, I4: coluna > 2 |
| C3: Célula (par ordenado linha e coluna) | V3: célula vazia | I5: célula ocupada |
| C4: Símbolo | V4: X, V5: O | I6: outro símbolo |
| C5: Estado do Jogo | V6: ATIVO | I7: VITÓRIA, I8: EMPATE |
| C6: Alternância de jogadas | V7: Jogada do símbolo após o símbolo oposto | I9: Duas jogadas consecutivas do mesmo símbolo |
| C7: Sequência | V8: 3 iguais (vitória) | I10: sem sequência |
| C8: Tabuleiro | V9: vazio, V10: parcial, V11: cheio | I11: estado corrompido (>9) |

**Grafo de Causa-Efeito**

![Grafo de Causa-Efeito](grafo-causa-efeito.png)

**Tabela de Decisão: Grafo de Causa-Efeito**

| Causa / Efeito | R1 | R2 | R3 | R4 | R5 | R6 | R7 | R8 | R9 |
|---|---|---|---|---|---|---|---|---|---|
| C1: Linha entre 0 e 2 | – | F | V | V | V | V | V | V | V |
| C2: Coluna entre 0 e 2 | F | V | V | V | V | V | V | V | V |
| C3: Célula vazia | – | – | – | – | – | F | V | V | V |
| C4: Símbolo é X ou O | – | – | F | V | V | V | V | V | V |
| C5: Jogo ATIVO | – | – | – | F | V | V | V | V | V |
| C6: Símbolo diferente da última jogada | – | – | – | – | F | V | V | V | V |
| C7: Jogada forma 3 iguais | – | – | – | – | – | – | V | F | F |
| C8: Jogada enche o tabuleiro | – | – | – | – | – | – | – | V | F |
| E1: Erro: Posição inválida | X | X |  |  |  |  |  |  |  |
| E2: Erro: Símbolo inválido |  |  | X |  |  |  |  |  |  |
| E3: Erro: Jogo finalizado |  |  |  | X |  |  |  |  |  |
| E4: Erro: Fora do turno |  |  |  |  | X |  |  |  |  |
| E5: Erro: Célula ocupada |  |  |  |  |  | X |  |  |  |
| E6: Vitória; jogo finaliza |  |  |  |  |  |  | X |  |  |
| E7: Empate; jogo finaliza |  |  |  |  |  |  |  | X |  |
| E8: Aceita; turno alterna |  |  |  |  |  |  |  |  | X |

**Casos de Teste (TestSet-Func): CT-PCE, CT-AVL e CT-GCE**

| ID | Condições de Entrada | Saída Esp. | Classes Eq. Exercitadas | Saída Obtida |
|---|---|---|---|---|
| CT-PCE-01 | L=0, C=0, X, turno=X, célula=vazia estado=ATIVO | Jogada aceita; atualiza tabuleiro[0][0]=X | V1, V2, V4, V7, V3, V6 | Jogada aceita; atualiza tabuleiro[0][0]=X |
| CT-PCE-02 | L=2, C=2, O, turno=O, célula=vazia estado=ATIVO | Jogada aceita; atualiza tabuleiro[2][2]=O | V1, V2, V5, V7, V3, V6 | Jogada aceita; atualiza tabuleiro[2][2]=O |
| CT-PCE-03 | L=1, C=1, X, turno=X, célula=vazia estado=ATIVO | Jogada aceita; atualiza tabuleiro[1][1]=X | V1, V2, V4, V7, V3, V6 | Jogada aceita; atualiza tabuleiro[1][1]=X |
| CT-PCE-04 | L=-1, C=0, X, turno=X | Erro: Linha inválida | I1, V2 | Erro: Linha inválida |
| CT-PCE-05 | L=3, C=2, X, turno=X | Erro: Linha inválida | I2, V2 | Erro: Linha inválida |
| CT-PCE-06 | L=1, C=-1, X, turno=X | Erro: Coluna inválida | V1, I3 | Erro: Coluna inválida |
| CT-PCE-07 | L=1, C=3, X, turno=X | Erro: Coluna inválida | V1, I4 | Erro: Coluna inválida |
| CT-PCE-08 | L=0, C=0, X, turno=X, célula=X | Erro: Célula ocupada | V1, V2, V4, V7, I5 | Erro: Célula ocupada |
| CT-PCE-09 | L=0, C=0, X, turno=X, célula=O | Erro: Célula ocupada | V1, V2, V4, V7, I5 | Erro: Célula ocupada |
| CT-PCE-10 | L=1, C=1, *, turno válido, célula=vazia | Erro: Símbolo inválido | V1, V2, I6 | Erro: Símbolo inválido |
| CT-PCE-11 | L=1, C=1, O, turno=X, célula=vazia | Erro: Fora do turno | V1, V2, V5, I9 | Erro: Fora do turno |
| CT-PCE-12 | L=1, C=1, X, turno=X, estado=VITÓRIA | Erro: Jogo finalizado | V1, V2, V4, I7, V10 | Erro: Jogo finalizado |
| CT-PCE-13 | L=1, C=1, X, turno=X, estado=EMPATE | Erro: Jogo finalizado | V1, V2, V4, I8, V11 | Erro: Jogo finalizado |
| CT-PCE-14 | L=0, C=0, O, turno=O, célula=vazia, 8 jogadas anteriores | Jogada aceita; resultado: Empate (tabuleiro cheio) | V1, V2, V5, V7, V3, V10 | Jogada aceita; resultado: Empate (tabuleiro cheio) |
| CT-AVL-01 | (L=0,C=0) | Jogada aceita | V1, V2 | Jogada aceita |
| CT-AVL-02 | (L=2,C=2) | Jogada aceita | V1, V2 | Jogada aceita |
| CT-AVL-03 | (L=-1,C=-1) | Jogada inválida | I1, I3 | Jogada inválida |
| CT-AVL-04 | (L=3,C=3) | Jogada inválida | I2, I4 | Jogada inválida |
| CT-AVL-05 | (X,L=1,C=1) (estado=célula vazia) | Jogada aceita | V3 | Jogada aceita |
| CT-AVL-06 | (X,L=1,C=1) (estado=célula ocupada) | Jogada inválida | I5 | Jogada inválida |
| CT-AVL-07 | (X,L=1,C=1,O) (estado=tabuleiro vazio) | Jogada aceita | V4 | Jogada aceita |
| CT-AVL-08 | (Z,L=1,C=1,O) (estado=tabuleiro vazio) | Jogada inválida, Símbolo inválido | I6 | Jogada inválida, Símbolo inválido |
| CT-GCE-01 | L=0,C=0,X,turno=X,vazio,ATIVO | Aceita; turno alterna | V1, V2, V3, V4, V6, V7 | Aceita; turno alterna |
| CT-GCE-02 | células (n,0), (n,1), (n,2) preenchidas com o mesmo símbolo para qualquer n tal que 0\<=n\<=2 | Vitória; jogo finaliza | V8 | Vitória; jogo finaliza |
| CT-GCE-03 | células (0,n), (1,n), (2,n) preenchidas com o mesmo símbolo para qualquer n tal que 0\<=n\<=2 | Vitória; jogo finaliza | V8 | Vitória; jogo finaliza |
| CT-GCE-04 | células (0,0), (1,1), (2,2) preenchidas com o mesmo símbolo | Vitória; jogo finaliza | V8 | Vitória; jogo finaliza |
| CT-GCE-05 | células (0,2), (1,1), (2,0) preenchidas com o mesmo símbolo | Vitória; jogo finaliza | V8 | Vitória; jogo finaliza |
| CT-GCE-06 | L=0, C=2,O (sem 3 iguais) | Empate; jogo finaliza | V11 | Empate; jogo finaliza |
| CT-GCE-07 | L=-1, C=0,X | Erro: Posição inválida | I1 | Erro: Posição inválida |
| CT-GCE-08 | L=0, C=0 (já=X), X | Erro: Célula ocupada | I5 | Erro: Célula ocupada |
| CT-GCE-09 | L=0, C=0,*,válido | Erro: Símbolo inválido | I6 | Erro: Símbolo inválido |
| CT-GCE-10 | L=0, C=0,O,turno=X | Erro: Fora do turno | I9 | Erro: Fora do turno |
| CT-GCE-11 | L=1, C=1,X,estado=VITÓRIA | Erro: Jogo finalizado | I7 | Erro: Jogo finalizado |

**Casos de Teste (TestSet-Estr)**

| ID | Condições de Entrada | Saída Esp. | Requisito Estrutural Coberto | Saída Obtida |
|---|---|---|---|---|
| CE01 | Position(1, 2).toString() | "(1, 2)" | Position.toString (linha 33): nós não executados pelo TestSet-Func | "(1, 2)" |
| CE02 | ConsoleInputReader sobre o texto "0 0\n1 2\n"; readLine() duas vezes | "0 0" e depois "1 2" | ConsoleInputReader.readLine: ramo falso de !hasNextLine() (linha 22 para a 25) e pares def-uso de this.scanner: definição na linha 22, usos em (22, 25) e na linha 25 | "0 0" e depois "1 2" |
| CE03 | ConsoleInputReader sobre o texto vazio; readLine() | InputExhaustedException | ConsoleInputReader.readLine: ramo verdadeiro de !hasNextLine() (linha 22 para a 23) e par def-uso de this.scanner: definição na linha 22, uso em (22, 23) | InputExhaustedException |
| CE04 | ConsoleOutputPrinter sobre um fluxo em memória; printLine("Vez de X") | "Vez de X" seguido de quebra de linha | ConsoleOutputPrinter(PrintStream) e printLine (linhas 14 e 19): nós não executados pelo TestSet-Func | "Vez de X" seguido de quebra de linha |
| CE05 | Main.main com a entrada padrão "0 0 X\n1 0 O\n0 1 X\n1 1 O\n0 2 X\n" | Última linha da saída padrão: "X venceu!" | Main.main (linhas 13 a 15) e os construtores sem argumento de ConsoleInputReader e ConsoleOutputPrinter (linhas 13 e 10): nós não executados pelo TestSet-Func | Última linha da saída padrão: "X venceu!" |
| CE06 | Console com as linhas "0 0 X", "2 0 O", "0 1 X", "2 1 O", "1 2 X", "2 2 O" | Última linha: "O venceu!" | ConsoleGame.describeResult: caso O_WINS do switch (linhas 67 e 68) | Última linha: "O venceu!" |
| CE07 | Console com as linhas "0 0 O", "0 1 X", "0 2 O", "1 1 X", "1 0 O", "2 0 X", "2 1 O", "1 2 X", "2 2 O" | Última linha: "Empate!" | ConsoleGame.describeResult: caso default do switch (linhas 69 e 70) | Última linha: "Empate!" |
| CE08 | Console com a linha "a 1 X" | Mensagem "Erro: 'a' não é um número"; tabuleiro vazio | MoveParser.toInt: tratamento de NumberFormatException (linhas 22 e 23); ConsoleGame.playOneTurn: tratamento do erro (linha 54); construtor de InvalidInputException | Mensagem "Erro: 'a' não é um número"; tabuleiro vazio |
| CE09 | Console com a linha "1 1" | Mensagem "Erro: Informe linha, coluna e símbolo (ex.: 0 2 X)"; tabuleiro vazio | MoveParser.playOn: ramo verdadeiro de parts.length != 3 (linha 13 para a 14) | Mensagem "Erro: Informe linha, coluna e símbolo (ex.: 0 2 X)"; tabuleiro vazio |

**Casos de Teste (TestSet-Mut)**

| ID | Condições de Entrada | Saída Esp. | Mutantes Alvo | Saída Obtida |
|---|---|---|---|---|
| CM01 | \<> (entrada vazia) | Saída exata: título, tabuleiro vazio (cabeçalho, 3 linhas e 2 separadores), "Qualquer símbolo começa. Digite linha, coluna e símbolo (ex.: 0 2 X):" e "Entrada encerrada. Partida interrompida." | ConsoleGame.run (título e fim da entrada), ConsoleGame.playUntilFinished (desenho antes da jogada), ConsoleGame.playOneTurn e describeTurn (pedido da primeira jogada), BoardRenderer.render e formatRow com células vazias | Saída exata: título, tabuleiro vazio (cabeçalho, 3 linhas e 2 separadores), "Qualquer símbolo começa. Digite linha, coluna e símbolo (ex.: 0 2 X):" e "Entrada encerrada. Partida interrompida." |
| CM02 | \<"0 0 X", "1 1 O", "0 2 X"> | Último tabuleiro desenhado: "0   X \|   \| X", "1     \| O \|", "2     \|   \|"; depois "Vez de O. Digite linha, coluna e símbolo (ex.: 0 2 X):" | BoardRenderer.formatCell (célula com símbolo) e ConsoleGame.describeTurn (pedido de jogada com o próximo símbolo) | Último tabuleiro desenhado: "0   X \|   \| X", "1     \| O \|", "2     \|   \|"; depois "Vez de O. Digite linha, coluna e símbolo (ex.: 0 2 X):" |
| CM03 | \<"0 0 X", "1 0 O", "0 1 X", "1 1 O", "0 2 X"> | Tabuleiro final desenhado antes do resultado: "0   X \| X \| X", "1   O \| O \|", "2     \|   \|"; depois "X venceu!" | ConsoleGame.showResult (desenho do tabuleiro final) | Tabuleiro final desenhado antes do resultado: "0   X \| X \| X", "1   O \| O \|", "2     \|   \|"; depois "X venceu!" |
| CM04 | \<"0 0 X", "0 0 O"> | Mensagem "Erro: Célula ocupada"; vez de O | InvalidMoveException (mensagem passada ao construtor) e InvalidMoveException.Reason.getMessage | Mensagem "Erro: Célula ocupada"; vez de O |
| CM05 | \<"  0 0 X"> (espaços antes da jogada) | Jogada aceita em (0,0); vez de O | MoveParser.playOn (remoção dos espaços nas pontas com trim) | Jogada aceita em (0,0); vez de O |

