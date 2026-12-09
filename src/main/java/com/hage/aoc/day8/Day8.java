package com.hage.aoc.day8;

import com.hage.aoc.module.FileModule;

import java.util.*;
import java.util.stream.Collectors;

public class Day8 {

    final String filepath = getClass().getClassLoader().getResource("day8.txt").getPath();

    Map<Integer, Integer> map = new HashMap<>();

    long modifier = 100000000000000L;

    public String findPassword(String seed, int start, int length) {

        int index = seed.length();

        List<Character> password = new ArrayList<>(){{
            for(char c: seed.toCharArray()) {
                add(c);
            }
        }};

        for(int n = 1; password.size() < start + length; n++) {

            String subList = password.subList(n - 1, 2 * n - 1).stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining());

            StringBuilder sb = new StringBuilder();

            for(int i = subList.length() - 1; i >= 0; i--) {
                sb.append(subList.charAt(i));

                map.put(index++, n - 1 + i);

            }

            password.addAll(sb.toString().chars().mapToObj(c -> (char) c).toList());

        }

        return password.subList(start - 1, start + length - 1).stream()
                .map(String::valueOf)
                .collect(Collectors.joining());
    }

    public String getPassword(String seed, long start, long length) {

        TreeMap<Long, Integer> treeMap = createTreeMap(seed, start, length);

//        String builder to hold the password
        StringBuilder sb = new StringBuilder();

//        iterate through the length of the password
        for(int i = 0; i < length; i++) {

//            set the index to the start index + the current iteration - 1 (due to 0 indexing)
            long n = start + i - 1;

//            check if the index is greater than or equal to the length of the seed.
//            Repeat until the index is less than the seed length
            while(n >= seed.length()) {

//                get the ceiling key of the index
                long ceilKey = treeMap.ceilingKey(n);

//                get the difference between the ceiling key and the index,
//                and subtract 1 to get the index of the character in the seed
                long difference = ceilKey - n - 1;

//                set the index to the value of the ceiling key in the tree map + the difference
                n = treeMap.get(ceilKey) + difference;

            }

//            append the character at the index to the string builder
            sb.append(seed.charAt((int) n));

        }

        return sb.toString();

    }

    private static TreeMap<Long, Integer> createTreeMap(String seed, long start, long length) {
        TreeMap<Long, Integer> treeMap = new TreeMap<>();

        long passwordLength = seed.length() - 1;
        treeMap.put(passwordLength, 0);

//        create a tree map that contains the key as the length of the password at that iteration, and the value as the
//        iteration number. This will allow us to find the iteration number for any given index in the password.
        for(int n = 1; passwordLength < start + length; n++) {
            passwordLength += n;
            treeMap.put(passwordLength, n);
        }
        return treeMap;
    }

    public void day8() {

        long startTime = System.currentTimeMillis();

        List<String> lines = FileModule.readFile(filepath);

        String seed = lines.get(0).split(" ")[1];
        int start = Integer.parseInt(lines.get(1).split(" ")[2]);
        int length = Integer.parseInt(lines.get(2).split(" ")[2]);

        System.out.println("Day 8 Part 1 - " + findPassword(seed, start, length));

        System.out.println("Day 8 Part 2 -" + getPassword(seed, start + modifier, length));

        long endTime = System.currentTimeMillis();

        System.out.println("Day 8 - Total Execution time: " + (endTime - startTime) + " ms");

    }

}
