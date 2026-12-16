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

  private static final List<String> INSTRUCTION_STR_LIST = List.of("r", "o", "y", "g", "b", "v");

  int minimumInstructions(String input, boolean part2) {
    return (part2 ? input.replace("\n", "") : input).lines()
        .mapToInt(this::cost)
        .sum();
  }

  // barcode buckets
  private int cost(String barcode) {
    Log.log("Evaluating: " + barcode);

    for (int strLen = 1; strLen <= barcode.length(); strLen++) {

      Set<Character>[] buckets = new Set[strLen];
      for (int i = 0; i < buckets.length; i++) {
        buckets[i] = new HashSet<>();
      }
      Log.log(Arrays.toString(buckets));

      for (int i = 0; i < barcode.length(); i++) {
        char c = barcode.charAt(i);
        if (c != '?') {
          Log.logf("Adding char '%s' to bucket %d%n", c, i % strLen);
//          Log.log("Before: " + Arrays.toString(buckets));
          buckets[i % strLen].add(c);
          Log.log("After" + Arrays.toString(buckets));
          if (buckets[i % strLen].size() > 1) {
            Log.log("Bucket contains more than one character, increasing length");
            break;
          }
        } /*else {
          Log.log("Skipping '?'");
        }*/
      }

      if (Arrays.stream(buckets).noneMatch(s -> s.size() > 1)) {
        Log.logf("barcode='%s' instr='%s' len=%d%n%n", barcode, Arrays.stream(buckets).map(s -> s.isEmpty() ? '!' : s.stream().findAny().orElseThrow()).map(String::valueOf).collect(Collectors.joining()), strLen);
        return strLen;
      }
    }

    throw new IllegalStateException("No solution found");
  }

  private int cost_old(String barcode) {

    if (!barcode.contains("?")) {
      return lengthOfShortestRepeatingSubstring(barcode);
    }

    ArrayList<String> tree =  new ArrayList<>();
    // Calculate seed candidate(s)
    if (barcode.startsWith("?")) {
      tree.addAll(INSTRUCTION_STR_LIST);
    } else {
      tree.add(barcode.substring(0, barcode.indexOf('?')));
    }

    long t0 = System.currentTimeMillis();

    while (!tree.isEmpty()) {
      String candidate = tree.removeFirst();

      if (isSlidingMatch(candidate, barcode)) {
        long t = System.currentTimeMillis() - t0;
        if (t > 1000) {
          Log.logf("%s [%s] (%.1fs)%n", barcode, candidate, t / 1000.0);
        }
        return candidate.length();
      }

      addNextCandidates(candidate, barcode, tree);
    }

    throw new IllegalStateException("No solution found");
  }

  private static void addNextCandidates(String candidate, String barcode, ArrayList<String> tree) {
    int idx = candidate.length();
    if (!tree.isEmpty() && tree.getLast().length() < candidate.length() + 1) {
      System.out.printf("%d => %d [%s=%d]%n", tree.getLast().length(), candidate.length() + 1, barcode, barcode.length());
    }
    int before = tree.size();

    List<String> possibleCandiates = (barcode.charAt(idx) == '?' ? INSTRUCTION_STR_LIST.stream() : Stream.of("" + barcode.charAt(idx)))
        .map(next -> candidate + next)
        .filter(isPossible(barcode))
        .toList();

    tree.addAll(possibleCandiates);

    for (int i = before; i < tree.size(); i++) {
      if (i % 1_000_000 == 0) Log.logf("Tree size is %d%n", i);
    }
  }

  private static Predicate<String> isPossible(String barcode) {
    return cand -> {
      for (int i = 0; i < cand.length(); i++) {
        if (barcode.charAt(i) != '?' && barcode.charAt(i) != cand.charAt(i)) {
          return false;
        }
      }
      return true;
    };
  }

  private int lengthOfShortestRepeatingSubstring(String barcode) {
    Log.log("Target: " + barcode);
    for (int i = 1; i <= barcode.length(); i++) {
      String candid = barcode.substring(0, i).repeat((barcode.length() / i) + 1 );
      Log.log("Candid: " + candid);
      if (candid.startsWith(barcode)) {
        Log.logf("👆 (%d)%n%n", i);
        return i;
      }
    }
    throw new  IllegalStateException("bad repetition");
  }

  static boolean isSlidingMatch(String instr, String barcode) {
    for (int i = 0; i < barcode.length(); i++) {
      if (barcode.charAt(i) == '?' || instr.charAt(i % instr.length()) == barcode.charAt(i)) {
        continue;
      }
//      Log.logf("%s [%s] ❌%n", barcode, instr);
      return false;
    }
//    Log.logf("%s [%s] ✅%n", barcode, instr);
    return true;
  }
}
