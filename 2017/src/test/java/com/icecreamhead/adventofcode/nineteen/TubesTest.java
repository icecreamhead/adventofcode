package com.icecreamhead.adventofcode.nineteen;



import java.util.List;

public class TubesTest {

  private static final String TEST_INPUT =
          "     |          \n" +
          "     |  +--+    \n" +
          "     A  |  C    \n" +
          " F---|----E|--+ \n" +
          "     |  |  |  D \n" +
          "     +B-+  +--+ \n";

  public void testPart1() throws Exception {
    Tubes tubes = new Tubes(TEST_INPUT);

    com.icecreamhead.adventofcode.util.Log.log(tubes.traverse());
  }

  public void testSolutionPart1() throws Exception {
    Tubes tubes = new Tubes(Input.PUZZLE_INPUT);

    List<String> output = tubes.traverse();
    com.icecreamhead.adventofcode.util.Log.log();
    output.forEach(System.out::print);
  }
}