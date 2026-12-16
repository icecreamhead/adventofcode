package com.icecreamhead.adventofcode.util;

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

    for (long iters : runs) {
      long t0 = System.nanoTime();
      for (int i = 0; i < iters; i++) {
        runnable.run();
      }
      long dur = (System.nanoTime() - t0) / iters;
      System.out.printf("%6d iters  Avg: %4s%n", iters, formatns(dur));
    }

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
