package com.icecreamhead.adventofcode.twentytwentysix.q1;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class DustyShedTest {

  private final DustyShed underTest = new DustyShed();


  @Test
  void part1() {
    assertThat(underTest.part1("sample.txt")).isEqualTo(186276);

    com.icecreamhead.adventofcode.util.Log.log(underTest.part1("puzzle.txt"));
  }
  @Test
  void part2() {
    assertThat(underTest.part2("sample.txt")).isEqualTo(193050);

    com.icecreamhead.adventofcode.util.Log.log(underTest.part2("puzzle.txt"));
  }
}