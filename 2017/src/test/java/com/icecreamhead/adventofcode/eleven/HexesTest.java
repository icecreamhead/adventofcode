package com.icecreamhead.adventofcode.eleven;

import static com.icecreamhead.adventofcode.eleven.Input.PUZZLE_INPUT;
import static com.icecreamhead.adventofcode.util.Log.log;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class HexesTest {

  private final HexRunner runner = new HexRunner();

  @Test
  public void testPart1T1() throws Exception {
    assertEquals(3, runner.distance("ne,ne,ne"));
  }

  @Test
  public void testPart1T2() throws Exception {
    assertEquals(0, runner.distance("ne,ne,sw,sw"));
  }

  @Test
  public void testPart1T2a() throws Exception {
    assertEquals(0, runner.distance("n,ne,se,s,sw,nw"));
  }

  @Test
  public void testPart1T3() throws Exception {
    assertEquals(2, runner.distance("ne,ne,s,s"));
  }

  @Test
  public void testPart1T4() throws Exception {
    assertEquals(3, runner.distance("se,sw,se,sw,sw"));
  }

  @Test
  public void testSolvePart1() throws Exception {
    log(runner.distance(PUZZLE_INPUT));
  }

  @Test
  public void testSolvePart2() throws Exception {
    log(runner.furthest(PUZZLE_INPUT));
  }

  public void testReducer() throws Exception {
    reduce(new int[]{0, 1, 1}, new int[]{1, 0, 0});
    reduce(new int[]{1, 0, -1}, new int[]{0, 1, 0});
    reduce(new int[]{-1, 1, 0}, new int[]{0, 0, -1});
    reduce(new int[]{0, -1, -1}, new int[]{-1, 0, 0});
    reduce(new int[]{-1, 0, 1}, new int[]{0, -1, 0});
    reduce(new int[]{1, -1, 0}, new int[]{0, 0, 1});
    reduce(new int[]{1, -1, -1}, new int[]{0, 0, 0});
    reduce(new int[]{-1, 1, 1}, new int[]{0, 0, 0});
  }

  private void reduce(int[] input, int[] expected) {
    assertThat(Hexes.reduce(input)).isEqualTo(expected);
  }
}