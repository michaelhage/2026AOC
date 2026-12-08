package com.hage.aoc.day2;

import com.hage.aoc.module.FileModule;

import java.util.HashMap;
import java.util.Map;

public class Day2 {

    final String filepath = getClass().getClassLoader().getResource("day2.txt").getPath();

    Map<Character, Integer> order =  new HashMap<>(){{
        put('r', 1);
        put('o', 2);
        put('y', 3);
        put('g', 4);
        put('b', 5);
        put('v', 6);
    }};

    private int solvePart1(char[] program) {
        char current = 'r';
        int totalDistance = 0;

        for(char c : program) {

            int distance = Math.floorMod(order.get(c) -  order.get(current), order.size());

            if(distance == 0) {
                distance = order.size();
            }

            totalDistance += distance;
            current = c;
        }

        return totalDistance;
    }

    private int solvePart2(char[] program) {

        Map<Character, Integer> count =  new HashMap<>();
        char current = 'r';
        int totalDistance = 0;

        for(char c : program) {
            count.put(c, count.getOrDefault(c, 0) + 1);
        }

        for( char c : count.keySet() ) {

//            this records the transition between values
//            this checks if c is current, otherwise, calculate the difference between where it was and where it is now
            totalDistance += c == current ? order.size() : Math.floorMod(order.get(c) -  order.get(current), order.size());

//            remove the transition value
            totalDistance += (count.get(c) - 1) * order.size();

            current = c;
        }

        return totalDistance;
    }

    public void day2() {

        char[] program = FileModule.readFile(filepath).getFirst().toCharArray();

        System.out.printf("Day 2 Part 1: %d\n", solvePart1(program));

        System.out.printf("Day 2 Part 2: %d\n", solvePart2(program));

    }

}
