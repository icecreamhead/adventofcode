package com.icecreamhead.adventofcode.twentytwentysix.q4;

import com.icecreamhead.adventofcode.util.Log;
import java.util.Arrays;

public class PerilousPier {

  int minimumInstructions(String input, boolean part2) {
    return (part2 ? input.replace("\n", "") : input).lines()
        .mapToInt(this::cost)
        .sum();
  }

  // barcode buckets
  private int cost(String barcode) {
    for (int len = 1; len <= barcode.length(); len++) {
      if (check(len, barcode)) return len;
    }
    throw new IllegalStateException("No solution found");
  }

  private static boolean check(int len, String barcode) {
    char[] buckets = "*".repeat(len).toCharArray();
    Log.log(Arrays.toString(buckets));
    char c;

    for (int i = 0; i < barcode.length(); i++) {
      if ((c = barcode.charAt(i)) != '?') {
        if (buckets[i % len] == '*') {
          Log.logf("Setting char '%s' to bucket %d%n", c, i % len);
          buckets[i % len] = c;
        } else if (buckets[i % len] != c) {
          Log.log("Bucket conflict, increasing length");
          return false;
        }
        Log.log("After" + Arrays.toString(buckets));
      }
    }
    Log.logf("barcode='%s' instr='%s' len=%d%n%n", barcode, new String(buckets), len);
    return true;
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
