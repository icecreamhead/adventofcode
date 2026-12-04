package com.icecreamhead.adventofcode.twentytwentysix.q4;

import com.icecreamhead.adventofcode.util.Log;

public class PerilousPier {

  private static final char[] INSTRUCTIONS = "roygbv".toCharArray();

  int minimumInstructions(String input) {
    return input.lines().mapToInt(PerilousPier::cost).sum();
  }

  private static int cost(String brokenBarcode) {

    String s = "";
    for (int a = 0; a < INSTRUCTIONS.length; a++) {
      if (isValidInstructionSet(s + INSTRUCTIONS[a], brokenBarcode)) {
        Log.log("Valid instruction set (1): " + INSTRUCTIONS[a]);
        return 1;
      }
      for (int b = 0; b < INSTRUCTIONS.length; b++) {
        if (isValidInstructionSet(s + INSTRUCTIONS[a] + INSTRUCTIONS[b], brokenBarcode)) {
          Log.log("Valid instruction set (2): " + INSTRUCTIONS[a] + INSTRUCTIONS[b]);
          return 2;
        }
        for (int c = 0; c < INSTRUCTIONS.length; c++) {
          if (isValidInstructionSet(s + INSTRUCTIONS[a] + INSTRUCTIONS[b] + INSTRUCTIONS[c], brokenBarcode)) {
            Log.log("Valid instruction set (3): " + INSTRUCTIONS[a] + INSTRUCTIONS[b] + INSTRUCTIONS[c]);
            return 3;
          }
          for (int d = 0; d < INSTRUCTIONS.length; d++) {
            if (isValidInstructionSet(s + INSTRUCTIONS[a] + INSTRUCTIONS[b] + INSTRUCTIONS[c] + INSTRUCTIONS[d], brokenBarcode)) {
              Log.log("Valid instruction set (4): " + INSTRUCTIONS[a] + INSTRUCTIONS[b] + INSTRUCTIONS[c] + INSTRUCTIONS[d]);
              return 4;
            }
            for (int e = 0; e < INSTRUCTIONS.length; e++) {
              if (isValidInstructionSet(s + INSTRUCTIONS[a] + INSTRUCTIONS[b] + INSTRUCTIONS[c] + INSTRUCTIONS[d] + INSTRUCTIONS[e], brokenBarcode)) {
                Log.log("Valid instruction set (5): " + INSTRUCTIONS[a] + INSTRUCTIONS[b] + INSTRUCTIONS[c] + INSTRUCTIONS[d] + INSTRUCTIONS[e]);
                return 5;
              }
              for (int f = 0; f < INSTRUCTIONS.length; f++) {
                if (isValidInstructionSet(s + INSTRUCTIONS[a] + INSTRUCTIONS[b] + INSTRUCTIONS[c] + INSTRUCTIONS[d]  + INSTRUCTIONS[e] + INSTRUCTIONS[f], brokenBarcode)) {
                  Log.log("Valid instruction set (6): " + INSTRUCTIONS[a] + INSTRUCTIONS[b] + INSTRUCTIONS[c] + INSTRUCTIONS[d]  + INSTRUCTIONS[e] + INSTRUCTIONS[f]);
                  return 6;
                }
              }
            }
          }
        }
      }
    }
    throw new IllegalArgumentException("Invalid input");
  }

  private static boolean isValidInstructionSet(String candidate, String brokenBarcode) {
//    Log.log(candidate);
    String toMatch = candidate.repeat(((brokenBarcode.length() + candidate.length()) / candidate.length()) + 1);

    return matches(toMatch, brokenBarcode);
  }

  static boolean matches(String repeatedInstructions, String possibleBarcode) {
    int off = 0;
    while (possibleBarcode.length() + off < repeatedInstructions.length()) {
      if (isSubstring(repeatedInstructions, possibleBarcode, off)) {
        return true;
      }
      off++;
    }
    return false;
  }

  private static boolean isSubstring(String repeatedInstructions, String possibleBarcode, int offset) {
    for (int i = 0; i < possibleBarcode.length(); i++) {
      if (possibleBarcode.charAt(i) != '?' && possibleBarcode.charAt(i) != repeatedInstructions.charAt(i + offset)) {
        return false;
      }
    }
    Log.logf("%s%n%s%s%n%n", repeatedInstructions, " " .repeat(offset), possibleBarcode);
    return true;
  }
}
