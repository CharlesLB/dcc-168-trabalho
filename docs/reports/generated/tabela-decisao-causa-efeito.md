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
