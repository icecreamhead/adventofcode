package com.icecreamhead.adventofcode.util;

public class Log {
  
  private static final boolean ENABLED = Boolean.parseBoolean(System.getProperty("LOG", "true"));

  public static void logf(String message, Object... args) {
    if (ENABLED) {
      System.out.printf(message, args);
    }
  }

  public static void log(Object message) {
    if (ENABLED) {
      System.out.println(message);
    }
  }

  public static void log() {
    log("");
  }

}
