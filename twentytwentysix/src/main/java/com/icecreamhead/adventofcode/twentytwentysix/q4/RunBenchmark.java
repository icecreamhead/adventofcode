package com.icecreamhead.adventofcode.twentytwentysix.q4;

import com.icecreamhead.adventofcode.util.Benchmark;
import com.icecreamhead.adventofcode.util.InputLoader;

public class RunBenchmark {

  private static final String puzzle = InputLoader.loadString("q4/puzzle.txt");

  static void main() {
    final PerilousPier underTest = new PerilousPier();
    Benchmark benchmark = new Benchmark();


    benchmark.benchmark("Part 1 (Puzzle)", 10_000, new long[]{100, 1000, 10_000}, () -> underTest.minimumInstructions(puzzle, false));
    benchmark.benchmark("Part 2 (Puzzle)", 5, new long[]{1, 10, 100}, () -> underTest.minimumInstructions(puzzle, true));
  }

}
