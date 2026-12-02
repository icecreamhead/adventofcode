package com.icecreamhead.adventofcode.q12;

import static com.icecreamhead.adventofcode.util.Log.*;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class HotSprings {

    long part1(List<String> input) {
        log("Inputs");
        input.forEach(com.icecreamhead.adventofcode.util.Log::log);
        log();
        return input.stream()
                .mapToLong(line -> {
//                    com.icecreamhead.adventofcode.util.Log.log(line);
                    String[] parts = line.split(" ");
                    String record = parts[0];
                    int[] groups = Arrays.stream(parts[1].split(",")).mapToInt(Integer::parseInt).toArray();
                    int unknownCount = record.replaceAll("[^?]", "").length();
                    int allocatedDamageCount = record.replaceAll("[^#]", "").length();
                    int totalDamageCount = Arrays.stream(groups).sum();
                    int damageToAllocate = totalDamageCount - allocatedDamageCount;
                                        logf("unknownCount=%d allocatedDamageCount=%d totalDamageCount=%d damageToAllocate=%d%n%n",
                            unknownCount, allocatedDamageCount, totalDamageCount, damageToAllocate);
//                    Set<String> permutations = permutations(unknownCount, damageToAllocate);
//                    com.icecreamhead.adventofcode.util.Log.log(line + " => " + permutations.size() + " permutations to try...");
//                    com.icecreamhead.adventofcode.util.Log.log(permutations);
                    Set<String> validPerms = permutations(unknownCount, damageToAllocate)
                            .map(perm -> {
                                String o = record;
//                                com.icecreamhead.adventofcode.util.Log.log("== " + o);
                                for (char c : perm.toCharArray()) {
                                    o = o.replaceFirst("\\?", "%s".formatted(c));
//                                    com.icecreamhead.adventofcode.util.Log.log("=> " + o);
                                }
                                return o;
                            })
//                            .peek(com.icecreamhead.adventofcode.util.Log::log)
                            .filter(p -> isValid(p, groups))
                            .collect(Collectors.toSet());


//                    com.icecreamhead.adventofcode.util.Log.log(validPerms);
//                    com.icecreamhead.adventofcode.util.Log.logf("unknownCount=%d allocatedDamageCount=%d totalDamageCount=%d damageToAllocate=%d%n%n",
//                            unknownCount, allocatedDamageCount, totalDamageCount, damageToAllocate);
                    log(line + " => " + validPerms.size() + " valid permutations");
                    return validPerms.size();
                })
                .sum();
    }

    long part2(List<String> input) {
        return part1(
                input.stream()
                        .map(s -> {
                            String[] ss = s.split(" ");
                            return ss[0] + "?" + ss[0] + "?" + ss[0] + "?" + ss[0] + "?" + ss[0] + " " + ss[1] + "," + ss[1] + "," + ss[1] + "," + ss[1] + "," + ss[1];
                        }).toList()
        );
    }

    static boolean isValid(String arrangement, int[] groups) {
        int inGroup = -1;
        int consecutiveDamageCount = 0;
        char prev = '!';
//        com.icecreamhead.adventofcode.util.Log.logf("%s: %s%n", Arrays.toString(groups), arrangement);
        for (char c : arrangement.toCharArray()) {
//            com.icecreamhead.adventofcode.util.Log.logf("%s%n", c);
            if (arrangement.contains("?")) throw new IllegalStateException("Found ?, incomplete impl!");

            if (c == '.') {
                if (prev == '#') {
                    // we've exited a damage group, verify its length
                    if (consecutiveDamageCount != groups[inGroup]) return false;
                    consecutiveDamageCount = 0;
                }
            } else if (c == '#') {
                consecutiveDamageCount++;
                if (prev == '.' || prev == '!') {
                    inGroup++;
                }
            }
//            com.icecreamhead.adventofcode.util.Log.logf("prev %s => %s%n", prev, c);
            prev = c;
        }
        // check last group was valid
        if (prev == '#' && consecutiveDamageCount != groups[inGroup]) return false;

        return true;
    }

    static Stream<String> permutations(int totalNumberOfPlacesToFill, int numberOfDesiredCharsToFillWith) {
        if (totalNumberOfPlacesToFill == numberOfDesiredCharsToFillWith) {
            return Stream.of("#".repeat(totalNumberOfPlacesToFill));
        } else if (numberOfDesiredCharsToFillWith == 0) {
            return Stream.of(".".repeat(totalNumberOfPlacesToFill));
        } else if (totalNumberOfPlacesToFill == 1) {
            if (numberOfDesiredCharsToFillWith > 1) throw new IllegalStateException();
            return Stream.of(".");
        }

        return Stream.concat(
                permutations(totalNumberOfPlacesToFill - 1, numberOfDesiredCharsToFillWith).map(p -> "." + p),
                permutations(totalNumberOfPlacesToFill - 1, numberOfDesiredCharsToFillWith - 1).map(p -> "#" + p)
        );
    }
}
