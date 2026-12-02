package com.icecreamhead.adventofcode.five;

import static com.icecreamhead.adventofcode.util.Converter.multilineStringToIntArray;

public class InstructionRunner {

  public int part1(String input) {
    InstructionSet instructionSet = new InstructionSet(multilineStringToIntArray(input));
    while (!instructionSet.done()) {
      instructionSet = instructionSet.nextP1();
    }
    ;

    return instructionSet.getCounter();
  }

  public int part2(String input) {
    InstructionSet instructionSet = new InstructionSet(multilineStringToIntArray(input));
//    com.icecreamhead.adventofcode.util.Log.log(instructionSet);
    while (!instructionSet.done()) {
      instructionSet = instructionSet.nextP2();
//      com.icecreamhead.adventofcode.util.Log.log(instructionSet);
    }
    ;

    return instructionSet.getCounter();
  }

}
