package com.icecreamhead.adventofcode.q10;

import com.icecreamhead.adventofcode.util.InputLoader;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static com.icecreamhead.adventofcode.util.Log.log;
import static org.assertj.core.api.Assertions.assertThat;


class PipeMazeTest {

  private final PipeMaze underTest = new PipeMaze();

  private static final char[][] SAMPLE = InputLoader.loadGrid("q10/sample.txt");
  private static final char[][] SAMPLE2 = InputLoader.loadGrid("q10/sample2.txt");
  private static final char[][] PUZZLE = InputLoader.loadGrid("q10/puzzle.txt");

  @Test
  void part1_sample() {
    assertThat(underTest.part1(SAMPLE)).isEqualTo(8);
  }

  @Test
  void part1_puzzle() {
    log(underTest.part1(PUZZLE));
  }

  @Test
  void part2_sample() {
    assertThat(underTest.part2(SAMPLE)).isEqualTo(1);
    assertThat(underTest.part2(SAMPLE2)).isEqualTo(8);
  }

  @Test
  @Disabled
  void part2_puzzle() {
    log(underTest.part2(PUZZLE));
  }
}