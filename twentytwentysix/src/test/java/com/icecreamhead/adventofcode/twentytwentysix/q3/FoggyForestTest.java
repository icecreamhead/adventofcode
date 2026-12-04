package com.icecreamhead.adventofcode.twentytwentysix.q3;

import static org.assertj.core.api.Assertions.assertThat;

import com.icecreamhead.adventofcode.util.Benchmark;
import com.icecreamhead.adventofcode.util.InputLoader;
import com.icecreamhead.adventofcode.util.Log;
import org.junit.jupiter.api.Test;

class FoggyForestTest {

  private final FoggyForest underTest = new FoggyForest();

  @Test
  void part1() {

    assertThat(underTest.treeSquares("""
        #...#
        .....
        .....
        .....
        #...#
        """, false)).isEqualTo(1);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        .#..#
        .....
        .....
        .#..#
        .....
        """, false)).isEqualTo(1);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        .....
        .....
        .##..
        .##..
        .....
        """, false)).isEqualTo(1);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
        """, false)).isEqualTo(1);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        #..#
        .##.
        .##.
        #..#
        """, false)).isEqualTo(2);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        #...#
        .....
        ..#.#
        .....
        #.#.#
        """, false)).isEqualTo(2);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        #...#..
        .......
        ..#...#
        .......
        #...#..
        .......
        ..#...#
        """, false)).isEqualTo(2);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        .##..
        .##.#
        .....
        #.##.
        ..##.
        """, false)).isEqualTo(2);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
        """, false)).isEqualTo(5);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        #####
        #####
        #####
        #####
        #####
        """, false)).isEqualTo(30);
    Log.logf("Pass!%n%n");

    Log.log(underTest.treeSquares(InputLoader.loadString("q3/puzzle.txt"), false));
  }

  @Test
  void part2() {
    assertThat(underTest.treeSquares("""
        #...#
        .....
        .....
        .....
        #...#""", true)).isEqualTo(1);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        .#...
        ....#
        .....
        #....
        ...#.""", true)).isEqualTo(1);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        ..#..
        .....
        #...#
        .....
        ..#..""", true)).isEqualTo(1);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        ....#..
        .......
        #......
        .......
        ......#
        .......
        ..#....""", true)).isEqualTo(1);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        #..#..#
        .......
        .......
        #..#..#
        .......
        .......
        #..#..#""", true)).isEqualTo(6);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        ..#....
        ....#..
        .#....#
        ...#...
        #....#.
        ..#....
        ....#..""", true)).isEqualTo(6);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#""", true)).isEqualTo(5);
    Log.logf("Pass!%n%n");
    assertThat(underTest.treeSquares("""
        #######
        #######
        #######
        #######
        #######
        #######
        #######""", true)).isEqualTo(196);
    Log.logf("Pass!%n%n");
  }

  @Test
  void part2_solve() {
    String input = InputLoader.loadString("q3/puzzle.txt");

    long t0 = System.nanoTime();
    int solution = underTest.treeSquares(input, true);
    long dur = System.nanoTime() - t0;

    System.out.printf("Solution: %d (Execution time: %dms)%n", solution, dur / 1_000_000L);
  }

  @Test
  void part1_solve() {
    String input = InputLoader.loadString("q3/puzzle.txt");
    int solution = -1;
    long t0 = System.nanoTime();
    for (int i = 0; i < 1000; i++) {
      solution = underTest.treeSquares(input, false);
    }
    long dur = System.nanoTime() - t0;

    System.out.printf("Solution: %d (Avg execution time: %dµs)%n", solution, dur  / 1_000_000L);
  }

  @Test
  void benchmark() {

    Benchmark benchmark = new Benchmark();

    String puzzle = InputLoader.loadString("q3/puzzle.txt");

    benchmark.benchmark("Part 1", () -> underTest.treeSquares(puzzle, false));
    benchmark.benchmark("Part 2", () -> underTest.treeSquares(puzzle, true));
  }
}