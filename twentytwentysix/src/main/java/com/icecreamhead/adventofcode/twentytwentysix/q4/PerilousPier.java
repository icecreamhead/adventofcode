package com.icecreamhead.adventofcode.twentytwentysix.q4;

import com.icecreamhead.adventofcode.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PerilousPier {

  int minimumInstructions(String input, boolean part2) {
    return (part2 ? input.replace("\n", "") : input).lines()
        .mapToInt(this::cost)
        .sum();
  }

  // barcode buckets
  private int cost(String barcode) {

    for (int strLen = 1; strLen <= barcode.length(); strLen++) {

      char[] buckets = new char[strLen];
      Arrays.fill(buckets, '!');
      Log.log(Arrays.toString(buckets));
      boolean found = true;

      for (int i = 0; i < barcode.length(); i++) {
        char c = barcode.charAt(i);
        if (c != '?') {
          if (buckets[i % strLen] == '!') {
            Log.logf("Setting char '%s' to bucket %d%n", c, i % strLen);
            buckets[i % strLen] = c;
          } else if (buckets[i % strLen] != c) {
            Log.log("Bucket conflict, increasing length");
            found = false;
            break;
          }
          Log.log("After" + Arrays.toString(buckets));
        }
      }

      if (found) {
        Log.logf("barcode='%s' instr='%s' len=%d%n%n", barcode, new String(buckets), strLen);
        return strLen;
      }
    }

    throw new IllegalStateException("No solution found");
  }

  static boolean isSlidingMatch(String instr, String barcode) {
    for (int i = 0; i < barcode.length(); i++) {
      if (barcode.charAt(i) == '?' || instr.charAt(i % instr.length()) == barcode.charAt(i)) {
        continue;
      }
      return false;
    }
    return true;
  }
}
