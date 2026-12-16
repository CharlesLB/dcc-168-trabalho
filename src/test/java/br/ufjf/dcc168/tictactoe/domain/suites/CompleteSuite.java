package br.ufjf.dcc168.tictactoe.domain.suites;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

/** TestSet-Func + TestSet-Estr + TestSet-Mut: o conjunto final, usado na mutação final. */
@RunWith(Suite.class)
@SuiteClasses({FunctionalSuite.class, StructuralSuite.class, MutationSuite.class})
public class CompleteSuite {}
