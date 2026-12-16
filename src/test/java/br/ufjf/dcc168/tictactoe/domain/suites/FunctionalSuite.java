package br.ufjf.dcc168.tictactoe.domain.suites;

import br.ufjf.dcc168.tictactoe.functional.GameFunctionalTest;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

/** TestSet-Func isolado (CT-PCE-01 a 14, CT-AVL-01 a 08 e CT-GCE-01 a 11). */
@RunWith(Suite.class)
@SuiteClasses({GameFunctionalTest.class})
public class FunctionalSuite {}
