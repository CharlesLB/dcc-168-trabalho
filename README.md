# Jogo da Velha: DCC168 Teste de Software (2026-3)

# Grupo
Charles Lelis Braga        Matrícula: 202035015

Michel Gomes de Andrade    Matrícula: 201876037


# Especificação do Programa: Jogo da Velha

O Jogo da Velha (Zaslavsky, 1982), também conhecido como Tic-Tac-Toe, é um jogo de estratégia simples disputado entre dois jogadores, representados pelos símbolos “X” e “O”, cujo objetivo é ser o primeiro a formar uma linha com três símbolos iguais, seja na horizontal, vertical ou diagonal em uma matriz de dimensão 3 x 3. Os jogadores se alternam para preencher as células da matriz com os símbolos “X” e “O” respectivamente. O jogo termina em empate se todas as células da matriz forem preenchidas sem um vencedor, ou seja, sem uma linha horizontal, vertical ou diagonal preenchida com símbolos iguais.

# Detalhes da Implementação

Projeto Maven que abre igual no Eclipse, IntelliJ e VS Code.

## Requisitos

- JDK 25+ (LTS) para rodar o Maven e o jogo (o código é compilado para Java 8)
- Maven 3.8+
- Graphviz, para gerar a imagem do grafo de causa-efeito (`dot` no PATH):
  Windows `winget install graphviz` · macOS `brew install graphviz` · Linux `sudo apt install graphviz`

## Abrir na IDE

| IDE      | Como abrir                                                   |
| -------- | ------------------------------------------------------------ |
| Eclipse  | File → Import → Maven → Existing Maven Projects              |
| IntelliJ | File → Open → selecionar a pasta (ou o `pom.xml`)            |
| VS Code  | Abrir a pasta (extensão _Extension Pack for Java_ instalada) |

## Comandos

```bash
mvn test                                   # compila, formata e roda os testes
mvn test -Dtest=FunctionalSuite            # só o TestSet-Func
mvn fmt:format                             # só formata o código
mvn -q exec:java                           # joga no console: "linha coluna símbolo", ex.: 0 2 X (Ctrl+D / Ctrl+Z encerra)
mvn test-compile exec:java@report          # gera tabelas e grafo do relatório
```

## Cobertura estrutural

| Conjunto                         | Fluxo de controle (JaCoCo = EclEmma)      | Fluxo de dados (BA-DUA = Baduíno)                              |
| -------------------------------- | ----------------------------------------- | -------------------------------------------------------------- |
| TestSet-Func (33 casos)          | `mvn clean verify -Dtest=FunctionalSuite` | `scripts/cobertura-fluxo-de-dados.sh FunctionalSuite <pasta>`  |
| TestSet-Func + TestSet-Estr (42) | `mvn clean verify -Dtest=AllTestsSuite`   | `scripts/cobertura-fluxo-de-dados.sh AllTestsSuite <pasta>`    |

O relatório do JaCoCo sai em `target/site/jacoco/index.html`. O script do BA-DUA baixa a
ferramenta para `target/ba-dua` e grava `ba-dua.xml` e `ba-dua.txt` na pasta indicada. Os
relatórios entregues estão em `docs/reports/cobertura-testset-func/` e `docs/reports/cobertura-final/`
(100% de nós, arestas, linhas e métodos; 218 de 227 pares def-uso, todos os factíveis).

No Eclipse: botão direito em `FunctionalSuite` ou `AllTestsSuite` → _Coverage As → JUnit Test_
(EclEmma) e, com o plugin Baduíno, o mesmo para fluxo de dados.

## Teste de mutação

PITest 1.17.0 com todos os operadores (`ALL`, Full Mutation) sobre todo o programa:

| Conjunto                                | Comando                                                                                                                                         |
| --------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| TestSet-Func + TestSet-Estr (42 casos)  | `mvn clean test-compile org.pitest:pitest-maven:mutationCoverage -DtargetTests="br.ufjf.dcc168.tictactoe.functional.*,br.ufjf.dcc168.tictactoe.structural.*"` |
| + TestSet-Mut (47 casos)                | `mvn clean test-compile org.pitest:pitest-maven:mutationCoverage`                                                                               |

O relatório sai em `target/pit-reports/index.html` (também `mutations.xml` e `mutations.csv`).
Os relatórios entregues estão em `docs/reports/mutacao-testset-func-estr/` (249 de 309 mutantes
mortos) e `docs/reports/mutacao-final/` (307 de 309; os 2 vivos são equivalentes). Rode sempre com
`clean`: classes compiladas pela IDE no `target/` mudam o número de mutantes. A configuração
(`pom.xml`) executa um mutante por processo, porque um mutante que trava o laço do console
derrubaria os outros do mesmo lote.

Os prints das páginas HTML do PIT (resumo, pacotes e classes com mutantes vivos) estão em
`docs/reports/prints-pitest/`.

No Eclipse, com o Pitclipse: botão direito no projeto → _Run As → PIT Mutation Test_.

## Relatório e entrega

O relatório final está em `docs/Relatorio-Final.docx` e `docs/Relatorio-Final.pdf`.
`scripts/empacotar-entrega.sh <nome-do-zip>` monta o .zip da entrega em `entrega/`: os dois
arquivos do relatório na raiz e o conteúdo do GitHub (`origin/main`) em `Codebase/`.

## Estrutura

```
src/main/java/br/ufjf/dcc168/tictactoe/
├── domain/    regras do jogo, sem nenhum I/O
├── io/        InputReader / OutputPrinter e implementações de console
├── console/   laço de interação, parser de jogadas e desenho do tabuleiro
│              (cada camada guarda suas exceções num subpacote exception/)
└── Main.java  único ponto que conhece System.in / System.out

src/test/java/br/ufjf/dcc168/tictactoe/
├── functional/  Teste Funcional: TestSet-Func (CT-PCE-01..14, CT-AVL-01..08, CT-GCE-01..11), métodos ctPceNN_..., ctAvlNN_..., ctGceNN_...
├── structural/  Teste Estrutural: TestSet-Estr (CE01 a CE09), métodos ceNN_...
├── mutation/    Teste de Mutação: TestSet-Mut (CM01 a CM05), métodos cmNN_...
└── domain/      base dos testes (não são casos de teste)
    ├── suites/         FunctionalSuite, StructuralSuite, MutationSuite,
    │                   AllTestsSuite (Func + Estr) e CompleteSuite (todos)
    ├── specification/  classes de equivalência e grafo de causa-efeito
    ├── causeeffect/    modelo do grafo, tabela de decisão e exportação para .dot
    ├── report/         @TestCase e ReportGenerator (gera tabelas, .dot e .png)
    └── support/        ScriptedInputReader, RecordingOutputPrinter (dublês) e Moves (jogadas)
```

## Artefatos do relatório (gerados automaticamente)

| Artefato                            | Fonte                                                 | O que o grupo escreve                 |
| ----------------------------------- | ----------------------------------------------------- | ------------------------------------- |
| Tabela 1: Classes de Equivalência   | `specification/EquivalenceClass` (+ `InputCondition`) | uma constante por classe              |
| Grafo de Causa-Efeito (.dot e .png) | `specification/CauseEffectSpecification`              | causas, efeitos e ligações            |
| Tabela de Decisão                   | derivada do grafo                                     | nada: sai sozinha                     |
| Tabelas 2 a 4: Casos de Teste       | anotação `@TestCase` em cada teste                    | ID, entrada, saída esperada e classes |

Para gerar: botão direito em `ReportGenerator` → _Run as Java Application_ (qualquer IDE)
ou `mvn test-compile exec:java@report`. Tudo sai em `docs/reports/generated/`:

- `relatorio.md`: todas as tabelas e a imagem do grafo, juntas;
- `grafo-causa-efeito.dot` e `grafo-causa-efeito.png`;
- `tabela-*.md`: uma tabela por arquivo.

O gerador avisa no console se o TestSet-Func não exercita alguma classe de equivalência, se há
ID repetido, se algum `@Test` ficou sem `@TestCase` ou se o Graphviz não está instalado.

### Grafo de causa-efeito

O grafo é escrito em código, e o desenho e a tabela de decisão saem dele:

```java
Node rowInRange = graph.cause("C1", "Linha entre 0 e 2");
Node columnInRange = graph.cause("C2", "Coluna entre 0 e 2");
Node validPosition = graph.intermediate("N1", and(rowInRange, columnInRange));
graph.effect("E1", "Erro: Posição inválida", not(validPosition));
```

No desenho, ∧ / ∨ dentro do nó indicam a porta E / OU, e a aresta tracejada com `~` indica
negação. Na tabela de decisão, cada coluna (R1, R2...) é uma regra, e cada regra deve virar pelo
menos um caso de teste CT-GCE. O traço significa que o valor da causa não importa naquela regra.

### Tabelas de casos

A coluna **Saída Obtida** é preenchida rodando os testes: se o teste passou, repete a saída
esperada; se falhou, mostra `FALHOU: <mensagem>`; se está com `@Ignore`, mostra `Não executado`.

```java
@TestCase(
        id = "CT-PCE-08",
        input = "L=0, C=0, X, turno=X, célula=X",
        expected = "Erro: Célula ocupada",
        classes = {V1, V2, V4, V7, I5})
@Test
public void ctPce08_cellTakenByX_rejectedCellOccupied() { ... }
```

## Convenções

- **Código em inglês, comentários em português.**
- **Legibilidade primeiro:** nomes descritivos, métodos curtos, nada de abreviação.
- **Formatação:** o build formata tudo (google-java-format, estilo AOSP, 4 espaços).
  Rodem `mvn fmt:format` antes de cada commit.
- **Nome de teste:** `ctPce08_cellTakenByX_rejectedCellOccupied` → ID do caso + cenário + resultado.
- **Domínio sem I/O:** `Scanner` e `System.out` só existem em `io/` e `Main`.

## Regras definidas

- Cada jogada informa linha, coluna e símbolo (ex.: `0 2 X`); linhas e colunas vão de 0 a 2.
- Qualquer símbolo pode fazer a primeira jogada; depois X e O se alternam.
- Ordem das verificações: linha, coluna, símbolo, estado do jogo, turno e célula
  (`Erro: Linha inválida`, `Erro: Coluna inválida`, `Erro: Símbolo inválido`, `Erro: Jogo finalizado`,
  `Erro: Fora do turno`, `Erro: Célula ocupada`).
- Jogada rejeitada não altera o tabuleiro nem o turno.
- Vitória é verificada antes do empate (vitória na 9ª jogada é vitória).
