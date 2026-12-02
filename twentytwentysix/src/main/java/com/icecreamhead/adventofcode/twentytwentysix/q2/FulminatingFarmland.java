package com.icecreamhead.adventofcode.twentytwentysix.q2;

import com.icecreamhead.adventofcode.util.Log;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FulminatingFarmland {

  private static final String WAYPOINTS = "roygbvroygbv";

  public long distance(String input, boolean part1) {
    int p = 0;
    long distance = 0;
    for (char c : (part1 ? input : maximiseDistance(input)).toCharArray()) {
      int dest = WAYPOINTS.indexOf(c, p + 1);
      distance += (dest - p);
      Log.log(WAYPOINTS.charAt(p) + " to " + c + " = " + (dest - p) + " [" + distance + "]");
      p = dest % 6;
    }
    return distance;
  }

  private static final String MAX_DISTANCE_SORTING = "rvbgyo";

  private static String maximiseDistance(String input) {
    return Arrays.stream(input.split(""))
        .sorted(Comparator.comparingInt(MAX_DISTANCE_SORTING::indexOf))
        .collect(Collectors.joining(""));
  }

}
