package br.ufjf.dcc168.tictactoe.domain.suites;

import br.ufjf.dcc168.tictactoe.structural.ConsoleIoStructuralTest;
import br.ufjf.dcc168.tictactoe.structural.ConsoleStructuralTest;
import br.ufjf.dcc168.tictactoe.structural.MainStructuralTest;
import br.ufjf.dcc168.tictactoe.structural.PositionStructuralTest;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

/** TestSet-Estr isolado (CE01 a CE09): os casos criados para completar a cobertura estrutural. */
@RunWith(Suite.class)
@SuiteClasses({
    PositionStructuralTest.class,
    ConsoleIoStructuralTest.class,
    MainStructuralTest.class,
    ConsoleStructuralTest.class
})
public class StructuralSuite {}
