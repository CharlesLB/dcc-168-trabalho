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
