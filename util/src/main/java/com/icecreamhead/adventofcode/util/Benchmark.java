package com.icecreamhead.adventofcode.util;

import java.util.ArrayList;
import java.util.List;

public class Benchmark {

  static {
    System.setProperty("LOG", "false");
  }

  public void benchmark(String name, Runnable runnable) {
    benchmark(name, 1000, new long[]{10, 100, 1_000, 10_000}, runnable);
  }

  public void benchmark(String name, int warmups, long[] runs, Runnable runnable) {
    System.out.println(name);
    // warmup
    for (int i = 0; i < warmups; i++) {
      runnable.run();
    }

    System.out.println("|---------|---------|---------|---------|---------|");
    System.out.println("|   Iters |    Mean |     Min |     Max |     p99 |");
    System.out.println("|---------|---------|---------|---------|---------|");

    List<Long> times = new ArrayList<>();
    for (long iters : runs) {
      long tot = 0, t0 = 0, t = 0;
      for (int i = 0; i < iters; i++) {
        t0 = System.nanoTime();
        runnable.run();
        t = System.nanoTime() - t0;
        times.add(t);
        tot += t;
      }
      long avg = tot / iters;
      long max = times.stream().max(Long::compareTo).orElseThrow();
      long min = times.stream().min(Long::compareTo).orElseThrow();
      long p99 = times.stream().sorted().toList().get((times.size() * 99) / 100);
      System.out.printf("|%8s |%8s |%8s |%8s |%8s |%n", iters, formatns(avg), formatns(min), formatns(max), formatns(p99));
    }
    System.out.println("|---------|---------|---------|---------|---------|");
    System.out.println();
  }

  private static String formatns(long dur) {
    if (dur < 1_000L) return dur + "ns";
    if (dur < 1_000_000L) return (dur / 1_000L) + "µs";
//    if (dur < 10_000_000L) return (dur / 1_000) + "µs";
    if (dur < 1_000_000_000L) return "%.2fms".formatted(dur / 1_000_000.0d);
    return "%.2fs".formatted(dur / 1_000_000_000.0d);
  }

}
