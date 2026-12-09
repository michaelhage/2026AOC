package com.hage.aoc.day1;

import com.hage.aoc.module.FileModule;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day1 {

    final String filepath = getClass().getClassLoader().getResource("day1.txt").getPath();

    public void day1() {

        long startTime = System.currentTimeMillis();

        List<String> input = FileModule.readFile(filepath);

        LinkedHashMap<String, Integer> countMap = new LinkedHashMap<>();

        for(String line : input) {

            countMap.put(line, countMap.getOrDefault(line, 0) + 1);

        }

        List<Map.Entry<String, Integer>> sortedList = countMap.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .toList();

        int size = sortedList.size();

        System.out.printf("Day 1 Part 1 - %d\n",
                Integer.parseInt(sortedList.get(size - 1).getKey()) *
                Integer.parseInt(sortedList.get(size - 2).getKey()) *
                Integer.parseInt(sortedList.get(size - 3).getKey())

        );

        System.out.printf("Day 1 Part 2 - %d\n",
                Integer.parseInt(sortedList.get(0).getKey()) *
                Integer.parseInt(sortedList.get(1).getKey()) *
                Integer.parseInt(sortedList.get(2).getKey())

        );

        long endTime = System.currentTimeMillis();

        System.out.printf("Day 1 - Total Execution Time: %dms\n", (endTime - startTime));

    }

}
