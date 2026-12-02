package com.icecreamhead.adventofcode.twentytwentysix.q1;

import static com.icecreamhead.adventofcode.util.Log.log;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class DustyShedTest {

  private final DustyShed underTest = new DustyShed();

  @Test
  void part1() {
    assertThat(underTest.commonIdProduct("sample.txt", true)).isEqualTo(186276);

    log(underTest.commonIdProduct("puzzle.txt", true));
  }

  @Test
  void part2() {
    assertThat(underTest.commonIdProduct("sample.txt", false)).isEqualTo(193050);

    log(underTest.commonIdProduct("puzzle.txt", false));
  }
}