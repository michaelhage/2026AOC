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

        TreeMap<Long, Integer> treeMap = new TreeMap<>();

        long passwordLength = (long) (seed.length() - 1);
        treeMap.put(passwordLength, 0);

        for(int n = 1; passwordLength < start + length; n++) {
            passwordLength += n;
            treeMap.put(passwordLength, n);
        }


        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < length; i++) {

            long n = start + i - 1;

            while(n >= seed.length()) {

                long ceilKey = treeMap.ceilingKey(n);
                long difference = ceilKey - n - 1;

                n = treeMap.get(ceilKey) + difference;

            }

            sb.append(seed.charAt((int) n));

        }

        return sb.toString();

    }

    public void day8() {

        List<String> lines = FileModule.readFile(filepath);

        String seed = lines.get(0).split(" ")[1];
        int start = Integer.parseInt(lines.get(1).split(" ")[2]);
        int length = Integer.parseInt(lines.get(2).split(" ")[2]);

        System.out.println("Day 8 Part 1: " + findPassword(seed, start, length));

        System.out.println("Day 8 Part 2: " + getPassword(seed, start + modifier, length));

    }

}
