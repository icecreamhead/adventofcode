package com.icecreamhead.adventofcode.twentytwentysix.q2;

import static org.assertj.core.api.Assertions.assertThat;

import com.icecreamhead.adventofcode.util.InputLoader;
import com.icecreamhead.adventofcode.util.Log;
import org.junit.jupiter.api.Test;

class FulminatingFarmlandTest {

  private final FulminatingFarmland underTest = new FulminatingFarmland();

  @Test
  void part1() {
    assertThat(underTest.distance("obbvb", true)).isEqualTo(16);
    assertThat(underTest.distance("roygbv", true)).isEqualTo(11);
    assertThat(underTest.distance("vbgyor", true)).isEqualTo(30);
    assertThat(underTest.distance("vvvvvv", true)).isEqualTo(35);

    Log.log(underTest.distance(InputLoader.loadString("q2/puzzle.txt"), true));
  }

  @Test
  void part2() {
    assertThat(underTest.distance("rybryb", false)).isEqualTo(32);
    assertThat(underTest.distance("vrvbvg", false)).isEqualTo(33);
    assertThat(underTest.distance("groovyyoyo", false)).isEqualTo(55);
    assertThat(underTest.distance("roygbvroygbvroygbv", false)).isEqualTo(103);

    Log.log(underTest.distance(InputLoader.loadString("q2/puzzle.txt"), false));
  }
}