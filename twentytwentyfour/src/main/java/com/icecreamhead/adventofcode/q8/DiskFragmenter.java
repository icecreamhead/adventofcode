package com.icecreamhead.adventofcode.q8;

import java.util.Arrays;
import java.util.LinkedList;

public class DiskFragmenter {

  long pt1(String input) {
    int[] blocks = generateBlocks(input);
    compactBlocks(blocks);
    return checksum(blocks);
  }

  long pt2(String input) {
    int[] blocks = generateBlocks(input);
    compactFiles(blocks);
    return checksum(blocks);
  }

  static long checksum(int[] blocks) {
    long t = 0;
    int max = -1;
//    com.icecreamhead.adventofcode.util.Log.logf("length: %d\n", blocks.length);
    for (int i = 0; i < blocks.length; i++) {
      if (blocks[i] != -1) {
        max = Math.max(max, blocks[i]);
        if (blocks[i] < -1) {
          throw new IllegalStateException(blocks[i] + " is out of range");
        }
        t += blocks[i] * (long) i;
      }
    }
    return t;
  }

  static void compactBlocks(int[] blocks) {
    int l = 0, r = blocks.length - 1;
    while (l < r) {
      if (blocks[l] != -1) {
        l++;
      } else if (blocks[r] == -1) {
        r--;
      } else {
        assert blocks[l] == -1 && blocks[r] != -1;
        blocks[l] = blocks[r];
        blocks[r] = -1;
      }
    }
  }

  static void compactFiles(int[] blocks) {
//    com.icecreamhead.adventofcode.util.Log.logf("%s%n", new String(blocks));
    int r = blocks.length - 1;
    while (r >= 0) {

//      com.icecreamhead.adventofcode.util.Log.log(Arrays.toString(blocks));
      if (blocks[r] == -1) {
        r--;
      } else {
        int rstart = r;
        int val = blocks[r];
        while (r >= 0 && blocks[r] == val) {
//          com.icecreamhead.adventofcode.util.Log.logf("block[%d] is %d\n", r, blocks[r]);
          r--;
        }
        int rlen = rstart - r;

//        com.icecreamhead.adventofcode.util.Log.logf("len of %d is %d\n", val, rlen);

        int emptySpace = findEmptySpaceOfSize(blocks, rlen, r);
//        com.icecreamhead.adventofcode.util.Log.log(emptySpace != -1 ? "placing file at index: " + emptySpace : "no space found");

        if (emptySpace != -1) {
          for (int i = 0; i < rlen; i++) {
            blocks[emptySpace + i] = blocks[r + 1 + i];
            blocks[r + 1 + i] = -1;
          }
        }
//        com.icecreamhead.adventofcode.util.Log.logf("%s%n", new String(blocks));
      }
    }
  }

  private static int findEmptySpaceOfSize(int[] blocks, int reqlen, int max) {

    for (int i = 0; i < max; i++) {

      if (blocks[i] == -1) {
        int blockstart = i;
        while (i < max && blocks[i] == -1) {
//          com.icecreamhead.adventofcode.util.Log.logf("block[%d] is %d\n", i, blocks[i]);
          i++;
        }
        int foundlen = i - blockstart;
        if (foundlen >= reqlen) {
//          com.icecreamhead.adventofcode.util.Log.logf("foundlen: %d-%d=%d\n", i, blockstart, foundlen);
          return blockstart;
        }
      }

    }
    return -1;
  }

  static int[] generateBlocks(String input) {
    boolean file = true;
    int id = 0;

    LinkedList<Integer> blocks = new LinkedList<>();
    for (char c : input.toCharArray()) {
      int repetitions = c - 48;

      for (int i = 0; i < repetitions; i++) {
        blocks.add(file ? id : -1);
      }
      if (file) {
        id++;
      }
      file = !file;
    }

    return blocks.stream().mapToInt(i -> i).toArray();
  }

}
