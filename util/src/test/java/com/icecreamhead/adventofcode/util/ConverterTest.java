package com.icecreamhead.adventofcode.util;

import org.junit.jupiter.api.Test;

import static com.icecreamhead.adventofcode.util.Converter.multilineStringToCharacterGrid;
import static com.icecreamhead.adventofcode.util.Converter.stringToIntArray;
import static org.assertj.core.api.Assertions.assertThat;

public class ConverterTest {

  @Test
  public void testStringToArray() {
    assertThat(stringToIntArray("123")).isEqualTo(new int[]{1, 2, 3});
  }

//  public void testMultiLine() {
//    assertThat(multilineStringToIntListList(ChecksumTest.PART_1_TEST_INPUT)).isEqualTo(Lists.newArrayList(Lists.newArrayList(5, 1, 9, 5), Lists.newArrayList(7, 5, 3), Lists.newArrayList(2, 4, 6, 8)));
//  }

  @Test
  public void testTubeGrid() {
    String[][] grid = multilineStringToCharacterGrid(
        """
                 |         \s
                 |  +--+   \s
                 A  |  C   \s
             F---|----E|--+\s
                 |  |  |  D\s
                 +B-+  +--+\s
            """
    );
    assertThat(grid).hasDimensions(6, 16);
//    for (String[] strings : grid) {
//      com.icecreamhead.adventofcode.util.Log.log(Arrays.toString(strings));
//    }
  }
}