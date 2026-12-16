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
