package br.ufjf.dcc168.tictactoe.domain.suites;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

/** TestSet-Func + TestSet-Estr: o conjunto da cobertura final e da primeira mutação. */
@RunWith(Suite.class)
@SuiteClasses({FunctionalSuite.class, StructuralSuite.class})
public class AllTestsSuite {}
