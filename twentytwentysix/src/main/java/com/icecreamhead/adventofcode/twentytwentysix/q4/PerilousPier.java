package com.icecreamhead.adventofcode.twentytwentysix.q4;

import com.icecreamhead.adventofcode.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class PerilousPier {

  private static final List<String> INSTRUCTION_STR_LIST = List.of("r", "o", "y", "g", "b", "v");

  int minimumInstructions(String input, boolean part2) {
    return (part2 ? input.replace("\n", "") : input).lines()
        .mapToInt(this::cost)
        .sum();
  }

  private int cost(String barcode) {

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
    if (barcode.charAt(idx) == '?') {
      tree.addAll(INSTRUCTION_STR_LIST.stream().map(i -> candidate + i).toList());
    } else {
      tree.add(candidate + barcode.charAt(idx));
    }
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


  private int multithreadedCost(String barcode) {

    AtomicBoolean done = new AtomicBoolean(false);
    CopyOnWriteArrayList<Future<Integer>> solutions = new CopyOnWriteArrayList<>();

    try (ExecutorService es = Executors.newFixedThreadPool(10)) {

      INSTRUCTION_STR_LIST.forEach(s -> solutions.add(es.submit(process(done, solutions, es, s, barcode))));

      while (!solutions.isEmpty()) {
        try {
          int sol = solutions.removeFirst().get();
          System.out.printf("The solution is %d!%n", sol);
          return sol;
        } catch (Exception e) {
          // do nothing
        }
      }

    }

    throw new IllegalStateException("Solution has been done!");
  }

  private Callable<Integer> process(AtomicBoolean done, CopyOnWriteArrayList<Future<Integer>> solutions, ExecutorService es, String candidate, String barcode) {
    return new Callable<Integer>() {
      @Override
      public Integer call() throws Exception {
        if (!done.get()) {
          for (String s : INSTRUCTION_STR_LIST) {
            String next = candidate + s;
            solutions.add(es.submit(process(done, solutions, es, next, barcode)));
          }
//          System.out.println("checking " + candidate);
          if (isSlidingMatch(candidate, barcode)) {
            System.out.println("Solution is " + candidate + "!");
            done.set(true);
            return candidate.length();
          }
        }
        throw new IllegalStateException("no solution found");
      }
    };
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
