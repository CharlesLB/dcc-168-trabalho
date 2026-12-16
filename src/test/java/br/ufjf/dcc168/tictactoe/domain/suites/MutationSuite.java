package br.ufjf.dcc168.tictactoe.domain.suites;

import br.ufjf.dcc168.tictactoe.mutation.ConsoleMutationTest;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

/** TestSet-Mut isolado (CM01 a CM05), os casos acrescentados para matar os mutantes vivos. */
@RunWith(Suite.class)
@SuiteClasses({ConsoleMutationTest.class})
public class MutationSuite {}
