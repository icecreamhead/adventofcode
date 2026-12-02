package com.icecreamhead.adventofcode.twentytwentysix.q1;


import com.icecreamhead.adventofcode.util.InputLoader;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DustyShed {

  long commonIdProduct(String filename, boolean part1) {
    return InputLoader.loadLines("q1", filename)
        .stream()
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
        .entrySet()
        .stream()
        .sorted(Map.Entry.comparingByValue(part1 ? Comparator.<Long>reverseOrder() : Comparator.<Long>naturalOrder()))
        .map(Map.Entry::getKey)
        .mapToInt(Integer::valueOf)
        .limit(3)
        .reduce(1, Math::multiplyExact);
  }

}