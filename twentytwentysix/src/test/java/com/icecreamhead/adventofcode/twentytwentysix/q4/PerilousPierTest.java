package com.icecreamhead.adventofcode.twentytwentysix.q4;

import static com.icecreamhead.adventofcode.twentytwentysix.q4.PerilousPier.isSlidingMatch;
import static org.assertj.core.api.Assertions.assertThat;

import com.icecreamhead.adventofcode.util.Benchmark;
import com.icecreamhead.adventofcode.util.InputLoader;
import com.icecreamhead.adventofcode.util.Log;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class PerilousPierTest {

  private final PerilousPier underTest = new PerilousPier();


  @Test
  void minimumInstructions() {
    assertThat(underTest.minimumInstructions("""
        rgbrgbrgbr
        ?rv
        o??v???y
        ??bg?v??
        ??b?????
        ???""", false)).isEqualTo(16);
    assertThat(underTest.minimumInstructions("""
        roygbvvbgyor
        ???""", false)).isEqualTo(12);
  }

  @Test
  void part1_sample() {
    Log.log(underTest.minimumInstructions(InputLoader.loadString("q4/sample.txt"), false));
  }

  @Test
  void slidingMatchTest() {
    assertThat(isSlidingMatch("brg", "b?gbr???")).isTrue();
    assertThat(isSlidingMatch("rgb", "b?gbr???")).isFalse();
    assertThat(isSlidingMatch("brg", "b?gbr??r")).isTrue();
    assertThat(isSlidingMatch("rgb", "b?gbr??r")).isFalse();
    assertThat(isSlidingMatch("gbr", "gb?gbr??r")).isTrue();
    assertThat(isSlidingMatch("rgb", "gb?gbr??r")).isFalse();
    assertThat(isSlidingMatch("rgb", "rgb?gbr??r")).isTrue();
    assertThat(isSlidingMatch("brg", "b?gbr??g")).isFalse();
    assertThat(isSlidingMatch("brg", "b?gbr??b")).isFalse();
    assertThat(isSlidingMatch("brg", "b?gbr??o")).isFalse();
    assertThat(isSlidingMatch("bogbrb", "b?gbr??o")).isTrue();
  }

  @Test
  void part1_puzzle() {
    Log.log(underTest.minimumInstructions(InputLoader.loadString("q4/puzzle.txt"), false));
  }

  @Test
  void part2_sample() {
    assertThat(underTest.minimumInstructions("""
        rro??
        ?g
        ?g???
        ??r?????
        ??g?
        ??
        yy?v?o
        ???v
        b?g??
        ?y??v?or
        ????r?o
        ??
        ?????
        ?r??v?r""", true)).isEqualTo(16);
  }

  @Test
  void part2_puzzle() {
    System.out.println(underTest.minimumInstructions(InputLoader.loadString("q4/puzzle.txt"), true));
  }

  @Test
  @Disabled
  void benchmark() {
    Benchmark benchmark = new Benchmark();
    String puzzle = InputLoader.loadString("q4/puzzle.txt");

    benchmark.benchmark("Part 1 (Puzzle)", 1000, new long[]{100, 1000, 10_000}, () -> underTest.minimumInstructions(puzzle, false));
    benchmark.benchmark("Part 2 (Puzzle)", 5, new long[]{1, 10, 100}, () -> underTest.minimumInstructions(puzzle, true));
  }
}