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
