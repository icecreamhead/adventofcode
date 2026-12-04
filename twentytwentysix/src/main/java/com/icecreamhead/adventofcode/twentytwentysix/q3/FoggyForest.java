package com.icecreamhead.adventofcode.twentytwentysix.q3;

import com.icecreamhead.adventofcode.util.InputLoader;
import com.icecreamhead.adventofcode.util.Log;

public class FoggyForest {

  int treeSquares(String map, boolean part2) {
    Log.log(map);
    char[][] grid = InputLoader.loadGrid(map.lines().toList());
    int d = grid.length;

//    Log.log(map);
    int count = 0;
    for (int y = 0; y < grid.length; y++) {
      for (int x = 0; x < grid[y].length; x++) {
        if (grid[y][x] == '#') {
//          Log.logf("(%d,%d)%n", y, x);
          int i = 1;
          while (y + i < d && x + i < d) {
//            Log.logf("Checking (%d,%d), (%d,%d) & (%d,%d)%n", y + i, x, y, x + i, y + i, x + i, y + i);
            if (grid[y + i][x] == '#' && grid[y][x + i] == '#' && grid[y + i][x + i] == '#') {
//              Log.log("Found!");
              count++;
            }
            i++;
          }

          if (part2) count += checkRotations(grid, y, x, d);
        }
      }
    }
    return count;
  }

  private static int checkRotations(char[][] grid, int y, int x, int d) {

    int yd = 1;
    Log.logf("Anchor (%d,%d)%n", y, x);
    int count = 0;
    while (y + yd < d) {
      int xd = 1;
      while (x + xd < d && y + xd + yd < d && x - yd >= 0) {
        Log.logf("Checking (%d,%d), (%d,%d), (%d,%d) & (%d,%d)%n", y, x, y + yd, x + xd, y + xd + yd, x + xd - yd, y + xd, x - yd);
        if (grid[y + yd][x + xd] == '#' && grid[y + xd + yd][x + xd - yd] == '#' && grid[y + xd][x - yd] == '#') {
          Log.log("Found!");
          count++;
        }
        xd++;
      }
      yd++;
    }

    return count;
  }

}
